package com.ruoyi.cargo.service.impl;

import java.util.*;
import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.cargo.domain.*;
import com.ruoyi.cargo.domain.dto.BulkQuotationRequest;
import com.ruoyi.cargo.domain.dto.BulkQuotationResponse;
import com.ruoyi.cargo.domain.vo.CgoBulkOrderInfoVo;
import com.ruoyi.cargo.mapper.CgoBulkOrderInfoMapper;
import com.ruoyi.cargo.mapper.CgoBulkCargoDetailMapper;
import com.ruoyi.cargo.mapper.CgoBulkPriceDetailMapper;
import com.ruoyi.cargo.mapper.CgoBulkTransportInfoMapper;
import com.ruoyi.cargo.mapper.CgoBulkAdrDetailMapper;
import com.ruoyi.cargo.service.*;
import com.ruoyi.cargo.service.ISysNotifyService;
import com.ruoyi.system.mapper.SysRoleMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.user.service.ICgoCompanyUserInfoService;
import com.ruoyi.user.domain.CgoCompanyUserInfo;
import com.ruoyi.user.service.ICgoCompanyInfoService;
import com.ruoyi.user.domain.CgoCompanyInfo;
import com.ruoyi.system.service.ISysRoleService;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.core.redis.RedisCache;
import com.github.pagehelper.PageInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 散货订单信息Service业务层处理
 *
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoBulkOrderInfoServiceImpl implements ICgoBulkOrderInfoService
{
    private static final Logger log = LoggerFactory.getLogger(CgoBulkOrderInfoServiceImpl.class);

    @Autowired
    private CgoBulkOrderInfoMapper cgoBulkOrderInfoMapper;

    @Autowired
    private CgoBulkCargoDetailMapper cgoBulkCargoDetailMapper;

    @Autowired
    private CgoBulkPriceDetailMapper cgoBulkPriceDetailMapper;

    @Autowired
    private CgoBulkTransportInfoMapper cgoBulkTransportInfoMapper;

    @Autowired
    private CgoBulkAdrDetailMapper cgoBulkAdrDetailMapper;

    @Autowired
    private IBulkPriceCalculationService bulkPriceCalculationService;

    @Autowired
    private INotificationService notificationService;

    @Autowired
    private ISysNotifyService sysNotifyService;

    @Autowired
    private ICgoBulkOrderRecordService cgoBulkOrderRecordService;

    @Autowired
    private ICgoBulkExtraPriceService cgoBulkExtraPriceService;

    @Autowired
    private ICgoCompanyUserInfoService cgoCompanyUserInfoService;

    @Autowired
    private ICgoCompanyInfoService cgoCompanyInfoService;

    @Autowired
    private ISysRoleService sysRoleService;

    @Autowired
    private IOrderNumberService orderNumberService;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private ICgoBulkStatusFlowService cgoBulkStatusFlowService;

    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    /**
     * 查询散货订单信息
     *
     * @param id 散货订单信息主键
     * @return 散货订单信息
     */
    @Override
    public CgoBulkOrderInfo selectCgoBulkOrderInfoById(Long id)
    {
        return cgoBulkOrderInfoMapper.selectCgoBulkOrderInfoById(id);
    }

    /**
     * 查询散货订单信息列表
     *
     * @param cgoBulkOrderInfo 散货订单信息
     * @return 散货订单信息
     */
    @Override
    public List<CgoBulkOrderInfo> selectCgoBulkOrderInfoList(CgoBulkOrderInfo cgoBulkOrderInfo)
    {
        // 获取当前用户信息
        SysUser currentUser = SecurityUtils.getLoginUser().getUser();

        // 检查用户角色，如果不是管理员，只能查看自己企业的订单
        if (!isAdmin(currentUser) && !isFinance(currentUser)) {
            // 获取用户所属企业信息
            CgoCompanyUserInfo companyUserInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByUserName(currentUser.getUserName());
            if (companyUserInfo != null) {
                cgoBulkOrderInfo.setCustomerCompany(cgoCompanyInfoService.selectCgoCompanyInfoById(companyUserInfo.getCompanyId()).getCompanyName());
            } else {
                // 如果用户没有关联企业，返回空列表
                return new ArrayList<>();
            }
        }

        return cgoBulkOrderInfoMapper.selectCgoBulkOrderInfoList(cgoBulkOrderInfo);
    }

    /**
     * 查询散货订单信息列表（包含额外费用）
     *
     * @param cgoBulkOrderInfo 散货订单信息
     * @return 散货订单信息
     */
    @Override
    public List<CgoBulkOrderInfo> selectCgoBulkOrderInfoListWithExtraFees(CgoBulkOrderInfo cgoBulkOrderInfo)
    {
        // 获取当前用户信息
        SysUser currentUser = SecurityUtils.getLoginUser().getUser();

        // 检查用户角色，如果不是管理员和财务员，只能查看自己企业的订单
        if (!isAdmin(currentUser) && !isFinance(currentUser)) {
            // 获取用户所属企业信息
            CgoCompanyUserInfo companyUserInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByUserName(currentUser.getUserName());
            if (companyUserInfo != null) {
                cgoBulkOrderInfo.setCustomerCompany(cgoCompanyInfoService.selectCgoCompanyInfoById(companyUserInfo.getCompanyId()).getCompanyName());
            } else {
                // 如果用户没有关联企业，返回空列表
                return new ArrayList<>();
            }
        }

        // 设置分页，确保主查询能够被分页拦截
        // 因为前面可能有其他数据库查询，需要重新设置分页
        com.ruoyi.common.utils.PageUtils.startPage();

        // 查询基础列表
        List<CgoBulkOrderInfo> list = cgoBulkOrderInfoMapper.selectCgoBulkOrderInfoListWithExtraFees(cgoBulkOrderInfo);

        // 在转换为普通List之前，先创建PageInfo获取总记录数并保存到ThreadLocal
        // 这样即使list被转换为普通List，PageHelper的ThreadLocal中仍然保存着Page对象信息
        PageInfo<CgoBulkOrderInfo> pageInfo = new PageInfo<>(list);
        // PageHelper会在ThreadLocal中保存Page对象，PageInfo会自动从ThreadLocal中获取总记录数

        // 整个列表转换为VO列表
//        List<CgoBulkOrderInfoListVo> voList = list.stream()
//                .map(info -> {
//                    CgoBulkOrderInfoListVo vo = new CgoBulkOrderInfoListVo();
//                    BeanUtil.copyProperties(info, vo);
//                    return vo;
//                })
//                .collect(Collectors.toList());

        // 使用批量查询优化性能，避免N+1查询问题
        if (list != null && !list.isEmpty()) {

            //非管理员用户不返回订单备注
            if(!isAdmin(currentUser) && !isFinance(currentUser)){
                list.forEach(orderInfo -> {
                    orderInfo.setBulkOrderRemark(null);
                });
            }

            // 收集所有订单ID
            List<String> bulkOrderIds = new ArrayList<>();
            for (CgoBulkOrderInfo orderInfo : list) {
                String bulkOrderId = orderInfo.getBulkOrderId();
                if (bulkOrderId != null && !bulkOrderId.isEmpty()) {
                    bulkOrderIds.add(bulkOrderId);
                }
            }

            // 批量查询所有关联数据
            List<CgoBulkPriceDetail> allPriceDetails = cgoBulkPriceDetailMapper.selectCgoBulkPriceDetailByOrderIds(bulkOrderIds);
            List<CgoBulkCargoDetail> allCargoDetails = cgoBulkCargoDetailMapper.selectCgoBulkCargoDetailByOrderIds(bulkOrderIds);
            List<CgoBulkAdrDetail> allAdrDetails = cgoBulkAdrDetailMapper.selectCgoBulkAdrDetailListByOrderIds(bulkOrderIds);
            List<CgoBulkTransportInfo> allTransportInfos = cgoBulkTransportInfoMapper.selectCgoBulkTransportInfoByOrderIds(bulkOrderIds);
            List<CgoBulkExtraPrice> allExtraPrices = cgoBulkExtraPriceService.selectCgoBulkExtraPriceByOrderIds(bulkOrderIds);

            // 将查询结果按orderId分组，使用Map提高查找效率
            Map<String, CgoBulkPriceDetail> priceDetailMap = new HashMap<>();
            if (allPriceDetails != null) {
                for (CgoBulkPriceDetail priceDetail : allPriceDetails) {
                    priceDetailMap.put(priceDetail.getBulkOrderId(), priceDetail);
                }
            }

            Map<String, List<CgoBulkCargoDetail>> cargoDetailMap = new HashMap<>();
            if (allCargoDetails != null) {
                for (CgoBulkCargoDetail cargoDetail : allCargoDetails) {
                    cargoDetailMap.computeIfAbsent(cargoDetail.getBulkOrderId(), k -> new ArrayList<>()).add(cargoDetail);
                }
            }

            Map<String, List<CgoBulkAdrDetail>> adrDetailMap = new HashMap<>();
            if (allAdrDetails != null) {
                for (CgoBulkAdrDetail adrDetail : allAdrDetails) {
                    adrDetailMap.computeIfAbsent(adrDetail.getBulkOrderId(), k -> new ArrayList<>()).add(adrDetail);
                }
            }

            Map<String, CgoBulkTransportInfo> transportInfoMap = new HashMap<>();
            if (allTransportInfos != null) {
                for (CgoBulkTransportInfo transportInfo : allTransportInfos) {
                    transportInfoMap.put(transportInfo.getBulkOrderId(), transportInfo);
                }
            }

            Map<String, List<CgoBulkExtraPrice>> extraPriceMap = new HashMap<>();
            if (allExtraPrices != null) {
                for (CgoBulkExtraPrice extraPrice : allExtraPrices) {
                    extraPriceMap.computeIfAbsent(extraPrice.getBulkOrderId(), k -> new ArrayList<>()).add(extraPrice);
                }
            }

            // 将关联数据填充到对应的订单对象中
            for (CgoBulkOrderInfo orderInfo : list) {
                String bulkOrderId = orderInfo.getBulkOrderId();
                if (bulkOrderId != null && !bulkOrderId.isEmpty()) {
                    orderInfo.setPriceDetail(priceDetailMap.get(bulkOrderId));
                    orderInfo.setCargoDetails(cargoDetailMap.getOrDefault(bulkOrderId, new ArrayList<>()));
                    orderInfo.setAdrDetails(adrDetailMap.getOrDefault(bulkOrderId, new ArrayList<>()));
                    orderInfo.setTransportInfo(transportInfoMap.get(bulkOrderId));
                    orderInfo.setExtraFees(extraPriceMap.getOrDefault(bulkOrderId, new ArrayList<>()));
                }
            }
        }
        return list;
    }

    /**
     * 新增散货订单信息
     *
     * @param cgoBulkOrderInfo 散货订单信息
     * @return 结果
     */
    @Override
    public int insertCgoBulkOrderInfo(CgoBulkOrderInfo cgoBulkOrderInfo)
    {
        cgoBulkOrderInfo.setCreateTime(DateUtils.getNowDate());
        return cgoBulkOrderInfoMapper.insertCgoBulkOrderInfo(cgoBulkOrderInfo);
    }

    /**
     * 修改散货订单信息
     *
     * @param cgoBulkOrderInfo 散货订单信息
     * @return 结果
     */
    @Override
    public int updateCgoBulkOrderInfo(CgoBulkOrderInfo cgoBulkOrderInfo)
    {
        return cgoBulkOrderInfoMapper.updateCgoBulkOrderInfo(cgoBulkOrderInfo);
    }

    /**
     * 批量删除散货订单信息
     *
     * @param ids 需要删除的散货订单信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkOrderInfoByIds(Long[] ids)
    {
        return cgoBulkOrderInfoMapper.deleteCgoBulkOrderInfoByIds(ids);
    }

    /**
     * 删除散货订单信息信息
     *
     * @param id 散货订单信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkOrderInfoById(Long id)
    {
        return cgoBulkOrderInfoMapper.deleteCgoBulkOrderInfoById(id);
    }

    /**
     * 根据订单号查询散货订单信息（包含所有关联表信息）
     *
     * @param bulkOrderId 订单号
     * @return 散货订单信息
     */
    @Override
    public CgoBulkOrderInfoVo selectCgoBulkOrderInfoByOrderId(String bulkOrderId)
    {
        // 查询主订单信息
        CgoBulkOrderInfo orderInfo = cgoBulkOrderInfoMapper.selectCgoBulkOrderInfoByOrderId(bulkOrderId);

        if (orderInfo != null) {
            // 查询价格详情
            CgoBulkPriceDetail priceDetail = cgoBulkPriceDetailMapper.selectCgoBulkPriceDetailByOrderId(bulkOrderId);
            orderInfo.setPriceDetail(priceDetail);

            // 查询货物详情列表
            List<CgoBulkCargoDetail> cargoDetails = cgoBulkCargoDetailMapper.selectCgoBulkCargoDetailByOrderId(bulkOrderId);
            orderInfo.setCargoDetails(cargoDetails);

            // 查询ADR危险品详情列表
            List<CgoBulkAdrDetail> adrDetails = cgoBulkAdrDetailMapper.selectCgoBulkAdrDetailListByOrderId(bulkOrderId);
            orderInfo.setAdrDetails(adrDetails);

            // 查询运输详情
            CgoBulkTransportInfo transportInfo = cgoBulkTransportInfoMapper.selectCgoBulkTransportInfoByOrderId(bulkOrderId);
            orderInfo.setTransportInfo(transportInfo);

            // 查询额外费用列表
            List<CgoBulkExtraPrice> extraPrices = cgoBulkExtraPriceService.selectCgoBulkExtraPriceByOrderId(bulkOrderId);
            orderInfo.setExtraFees(extraPrices);
        }
        CgoBulkOrderInfoVo cgoBulkOrderInfoListVo = new CgoBulkOrderInfoVo();
        BeanUtil.copyProperties(orderInfo, cgoBulkOrderInfoListVo);
        return cgoBulkOrderInfoListVo;
    }

    /**
     * 根据客户ID查询散货订单信息列表
     *
     * @param customerId 客户ID
     * @return 散货订单信息集合
     */
    @Override
    public List<CgoBulkOrderInfo> selectCgoBulkOrderInfoByCustomerId(Long customerId)
    {
        return cgoBulkOrderInfoMapper.selectCgoBulkOrderInfoByCustomerId(customerId);
    }

    /**
     * 更新订单状态
     *
     * @param bulkOrderId 订单号
     * @param status 新状态
     * @param statusInfo 状态备注信息
     * @return 结果
     */
    @Override
    @Transactional
    public int updateOrderStatus(String bulkOrderId, String status, String statusInfo)
    {
        try {
            // 获取当前订单信息
            CgoBulkOrderInfo orderInfo = cgoBulkOrderInfoMapper.selectCgoBulkOrderInfoByOrderId(bulkOrderId);
            if (orderInfo == null) {
                return 0;
            }

            String oldStatus = orderInfo.getBulkOrderStatus();

            // 验证状态流转是否允许
            String roleKey = getCurrentUserRoleKey();
            if (!isStatusFlowAllowed(oldStatus, status, roleKey)) {
                log.error("状态流转不允许：当前状态={}，目标状态={}，用户角色={}，订单号={}",
                    oldStatus, status, roleKey, bulkOrderId);
                return -1; // 返回-1表示状态流转不允许
            }

            Long currentId = 1L;

            Long sysNotifyId = 1L;
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoById(orderInfo.getCustomerId());
            if(userInfo != null){
                sysNotifyId = sysUserMapper.selectUserByUserName(userInfo.getEmail()).getUserId();
            }else{
                sysNotifyId = orderInfo.getCustomerId();
            }

            //判断当前用户是否为企业用户，企业用户使用企业用户表id，否则使用用户表id
            if(isCompany(SecurityUtils.getLoginUser().getUser())){
                currentId = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByEmail(SecurityUtils.getUsername()).getId();
            }else{
                currentId = SecurityUtils.getUserId();
            }

            //如果订单创建者不是当前用户，则不允许修改状态为待确认
            if(!orderInfo.getCustomerId().equals(currentId) && status.equals("待确认")){
                log.error("状态流转不允许：当前状态={}，目标状态={}，用户角色={}，订单号={}",
                        oldStatus, status, roleKey, bulkOrderId);
                return -1; // 返回-1表示状态流转不允许
            }
            //如果订单创建时间超过一个月，则不允许修改状态为待确认，即不允许下单
            if(status.equals("待确认")){
                Calendar calendar = Calendar.getInstance();
                calendar.add(Calendar.MONTH, -1);
                if (orderInfo.getCreateTime().before(calendar.getTime())) {
                    log.error("订单询价时间已超一个月");
                    return -2;
                }
            }

            // 更新订单状态
            int result = cgoBulkOrderInfoMapper.updateOrderStatus(bulkOrderId, status, statusInfo);

            String userName = SecurityUtils.getUsername();
            String operatorType = getOperatorType(userName);
            Long operatorId = getOperatorId(userName);

            if (result > 0) {
                // 记录操作到订单操作记录表
                try {
                    cgoBulkOrderRecordService.recordOrderOperation(
                        bulkOrderId,
                        operatorId,
                        operatorType,
                        "bulk_order_status",
                        oldStatus,
                        status,
                        statusInfo != null ? statusInfo : "更新订单状态"
                    );
                } catch (Exception e) {
                    log.error("记录订单操作失败", e);
                }

                //已下单要发送通知给管理员
                if(status.equals("待确认")){
                    // 发送系统通知给所有管理员
                    try {
                        String title = "新散货订单通知";
                        String content = String.format("有新的散货订单需要处理：\n订单号：  \t%s\n下单时间：\t%s",
                                bulkOrderId, DateUtils.getChineseFormatNow());
                        sysNotifyService.sendNotifyToAdmins(title, content, "order");
                        log.info("散货订单通知发送成功，订单号：{}", bulkOrderId);
                    } catch (Exception e) {
                        log.error("发送散货订单通知失败，订单号：{}", bulkOrderId, e);
                    }
                }else{
                    // 发送系统通知给客户
                    try {
                        String title = "订单状态更新通知";
                        String content = String.format("您的散货订单状态已更新：\n订单号：  \t%s\n新状态：  \t%s%s",
                                bulkOrderId, status, statusInfo != null ? " \n备注：     \t" + statusInfo : "");
                        sysNotifyService.sendNotifyToUser(sysNotifyId, title, content, "order");
                        log.info("散货订单状态变更通知发送成功，订单号：{}，客户ID：{}", bulkOrderId, orderInfo.getCustomerId());
                    } catch (Exception e) {
                        log.error("发送散货订单状态变更通知失败，订单号：{}", bulkOrderId, e);
                    }
                }
            }

            return result;
        } catch (Exception e) {
            log.error("更新订单状态失败", e);
            return 0;
        }
    }

    /**
     * 根据客户ID和订单状态查询订单列表
     *
     * @param customerId 客户ID
     * @param orderStatus 订单状态
     * @return 散货订单信息集合
     */
    @Override
    public List<CgoBulkOrderInfo> selectCgoBulkOrderInfoByCustomerIdAndStatus(Long customerId, String orderStatus)
    {
        return cgoBulkOrderInfoMapper.selectCgoBulkOrderInfoByCustomerIdAndStatus(customerId, orderStatus);
    }

    /**
     * 散货询价下单
     *
     * @param request 询价请求
     * @return 询价响应
     */
    @Override
    @Transactional
    public BulkQuotationResponse processBulkQuotation(BulkQuotationRequest request)
    {
        try {
            if(request.getExtraRequirements().getInsuranceValue().compareTo(new BigDecimal("250000")) > 0){
                throw new IllegalArgumentException("保险价值不能超过250000");
            }

            // 计算价格
            BulkQuotationResponse response = calculateBulkPrice(request);

            if (!response.getSuccess()) {
                return response;
            }

            // 生成订单号
            String bulkOrderId = orderNumberService.generateBulkOrderNumber();
            response.setBulkOrderId(bulkOrderId);

            if (request.getOperationType() != null) {
                String orderStatus = null;
                if(request.getOperationType() == 1){
                    orderStatus = "待确认";
                    saveBulkOrder(request, response, orderStatus);
                    response.setOrderStatus(orderStatus);
                }
                else if(request.getOperationType() == 0){
                    orderStatus = "已询价";
                    saveBulkOrder(request, response, orderStatus);
                    response.setOrderStatus(orderStatus);
                }

                // 订单保存成功后，删除Redis中的公里系数缓存（仅针对直送运输方式）
                if (request.getTransportType() != null && request.getTransportType() == 2) {
                    try {
                        String pickUpLoc = request.getPickUpLocation() != null ? request.getPickUpLocation() : "";
                        String deliveryLoc = request.getDeliveryLocation() != null ? request.getDeliveryLocation() : "";
                        Long userId = SecurityUtils.getUserId();
                        String redisKey = "bulk_km_coefficient:" + pickUpLoc + ":" + deliveryLoc + ":" + userId;
                        redisCache.deleteObject(redisKey);
                        log.info("删除散货直送公里系数Redis缓存成功，redisKey: {}", redisKey);
                    } catch (Exception e) {
                        log.error("删除散货直送公里系数Redis缓存失败", e);
                        // 不影响主流程，继续执行
                    }
                }

                // 获取当前用户类型
                String userName = SecurityUtils.getUsername();
                Long operatorId = getOperatorId(userName);
                String operatorType = getOperatorType(userName);
//                String operatorType = SecurityUtils.getLoginUser().getUserType();

                // 记录操作到订单操作记录表
                if (orderStatus != null) {
                    try {
                        cgoBulkOrderRecordService.recordOrderOperation(
                            bulkOrderId,
                            operatorId,
                            operatorType,
                            "bulk_order_status",
                            null, // 操作前状态为null（新订单）
                            orderStatus,
                            "用户下单操作"
                        );
                    } catch (Exception e) {
                        log.error("记录订单操作失败:", e);
                    }
                }

                if(request.getOperationType() == 0){
                    // 发送系统通知给所有管理员
                    try {
                        String title = "新散货询价通知";
                        String content = String.format("有新的散货询价需要处理：  \n订单号：  \t%s\n询价时间：\t%s",
                                bulkOrderId, DateUtils.getChineseFormatNow());
                        sysNotifyService.sendNotifyToAdmins(title, content, "order");
                        log.info("散货订单通知发送成功，订单号：{}", bulkOrderId);
                    } catch (Exception e) {
                        log.error("发送散货订单通知失败，订单号：{}", bulkOrderId, e);
                    }
                }else if(request.getOperationType() == 1){
                    // 发送系统通知给所有管理员
                    try {
                        String title = "新散货订单通知";
                        String content = String.format("有新的散货订单需要处理：  \n订单号：  \t%s\n下单时间：\t%s",
                                bulkOrderId, DateUtils.getChineseFormatNow());
                        sysNotifyService.sendNotifyToAdmins(title, content, "order");
                        log.info("散货订单通知发送成功，订单号：{}", bulkOrderId);
                    } catch (Exception e) {
                        log.error("发送散货订单通知失败，订单号：{}", bulkOrderId, e);
                    }
                }
            }
            return response;

        } catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }catch (Exception e) {
            log.error("处理散货询价下单失败: ", e);
            return new BulkQuotationResponse(false, "处理询价请求失败: " + e.getMessage());
        }
    }

    /**
     * 计算散货价格
     *
     * @param request 询价请求
     * @return 价格详情
     */
    @Override
    public BulkQuotationResponse calculateBulkPrice(BulkQuotationRequest request)
    {
        try {
            // 根据运输类型选择不同的价格计算方式
            if (request.getTransportType() == 2) {
                // 直送运输方式（使用新逻辑）
                return bulkPriceCalculationService.calculateNewDirectPrice(request);
            } else if(request.getTransportType() == 0 || request.getTransportType() == 1){
                // 标准或加快运输方式
                return bulkPriceCalculationService.calculateStandardPrice(request);
            }
            return new BulkQuotationResponse(false, "不支持的运输方式");
        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        } catch (Exception e) {
            log.error("计算散货价格失败: {}", e.getMessage(), e);
            return new BulkQuotationResponse(false, e.getMessage());
        }
    }

    /**
     * 保存散货订单信息
     *
     * @param request 询价请求
     * @param response 价格响应
     */
    private void saveBulkOrder(BulkQuotationRequest request, BulkQuotationResponse response,String orderStatus)
    {
        // 获取当前用户信息
        SysUser currentUser = SecurityUtils.getLoginUser().getUser();

        // 创建订单信息
        CgoBulkOrderInfo orderInfo = new CgoBulkOrderInfo();
        orderInfo.setBulkOrderId(response.getBulkOrderId());
        orderInfo.setTransportType(request.getTransportType());
        orderInfo.setBulkOrderStatus(orderStatus);
        orderInfo.setBulkOrderStatusInfo(orderStatus); // 设置状态信息
        orderInfo.setIsPickUpToday(request.getIsPickUpToday()); // 设置是否今天取件
        orderInfo.setIsNeutralShipping(request.getIsNeutralShipping()); // 设置是否中性收货人
        orderInfo.setCreator(currentUser.getUserName());
        orderInfo.setCreateTime(DateUtils.getNowDate());
        orderInfo.setIsDeleted(0);
        orderInfo.setCustomerLevel(response.getCustomerLevel());
        orderInfo.setLevelCoefficient(response.getLevelCoefficient()); // 设置利润系数
        orderInfo.setGoogleDistance(response.getGoogleDistance());
        orderInfo.setTotalLoadingMeter(response.getTotalLoadingMeter());
        orderInfo.setTotalCargoWeight(response.getTotalWeight());
        // 保存Loading Meter和Weight的额外价格系数
        orderInfo.setLoadingMeterExtraPriceRatio(response.getLoadingMeterExtraPriceRatio());
        orderInfo.setWeightExtraPriceRatio(response.getWeightExtraPriceRatio());

        // 设置客户信息
        setCustomerInfo(orderInfo, currentUser);

        // 设置额外需求信息
        if (request.getExtraRequirements() != null) {
            BulkQuotationRequest.ExtraRequirements extra = request.getExtraRequirements();
            orderInfo.setIsAppointmentCollection(extra.getIsAppointmentCollection());
            orderInfo.setIsPrivateConsignee(extra.getIsPrivateConsignee());
            orderInfo.setIsAppointmentDelivery(extra.getIsAppointmentDelivery());
            orderInfo.setIsCallBeforeDelivery(extra.getIsCallBeforeDelivery());
            orderInfo.setIsIssuePermission(extra.getIsIssuePermission());
            orderInfo.setIsInsurance(extra.getIsInsurance());
            orderInfo.setInsuranceValue(extra.getInsuranceValue()); // 设置保险价值
            orderInfo.setIsClimateProtectionContribution(extra.getIsClimateProtectionContribution());
            orderInfo.setIsAdr(extra.getIsAdr());
            orderInfo.setIsPalletExchange(extra.getIsPalletExchange());
            orderInfo.setPalletExchangeCount(extra.getPalletExchangeCount());
        }

        // 根据运输类型保存相应的价格计算系数字段
        try {
            if (request.getTransportType() == 0 || request.getTransportType() == 1) {
                // 标准或加快运输，从response中获取基础系数
                orderInfo.setBaseExtraPrice(response.getBaseExtraPrice());
                orderInfo.setLowestPriceThreshold(response.getLowestPriceThreshold());
                orderInfo.setPremiumExtraPrice(response.getPremiumExtraPrice());
                orderInfo.setExtraPricePerKm(response.getExtraPricePerKm());
                orderInfo.setPricePerKm(response.getPricePerKm());
                orderInfo.setPriceBase(response.getPriceBase());
                orderInfo.setBaseMileage(response.getBaseMileage());
            } else if (request.getTransportType() == 2) {
                // 直送运输（新逻辑），从response中获取直送相关系数
                orderInfo.setCarType(response.getCarType());
                orderInfo.setBasePrice(response.getBasePrice());
                orderInfo.setWeightThreshold(response.getWeightThreshold());
                orderInfo.setLoadingmeterThreshold(response.getLoadingmeterThreshold());
                orderInfo.setFirstDistanceRange(response.getFirstDistanceRange());
                orderInfo.setSecondDistanceRange(response.getSecondDistanceRange());
                orderInfo.setThirdDistanceRange(response.getThirdDistanceRange());
                orderInfo.setProfitCoefficient(response.getProfitCoefficient());
            }
        } catch (Exception e) {
            log.error("保存价格计算系数失败: {}", e.getMessage(), e);
        }

        // 保存订单信息
        cgoBulkOrderInfoMapper.insertCgoBulkOrderInfo(orderInfo);

        // 保存价格详情
        savePriceDetail(response);

        // 保存货物详情
        saveCargoDetails(request, response.getBulkOrderId());

        // 保存运输信息
        saveTransportInfo(request, response.getBulkOrderId());

//        // 保存危险品信息
//        saveAdrDetails(request, response.getBulkOrderId());
    }

    /**
     * 保存价格详情
     *
     * @param response 价格响应
     */
    private void savePriceDetail(BulkQuotationResponse response)
    {
        CgoBulkPriceDetail priceDetail = new CgoBulkPriceDetail();
        priceDetail.setBulkOrderId(response.getBulkOrderId());
        //如果路程价格不为null直接保存，否则保存0
        priceDetail.setTransportPrice(response.getTransportPrice() != null ? response.getTransportPrice() : BigDecimal.ZERO);
        priceDetail.setAppointmentCollection(response.getAppointmentCollection());
        priceDetail.setAppointmentDelivery(response.getAppointmentDelivery());
        priceDetail.setInsuranceCoefficient(response.getInsuranceCoefficient());
        priceDetail.setInsurancePrice(response.getInsurancePrice());
        priceDetail.setClimateProtectionContributionPrice(response.getClimateProtectionContributionPrice());
        priceDetail.setPalletExchangePrice(response.getPalletExchangePrice());
        priceDetail.setAdrPrice(response.getAdrPrice());
        priceDetail.setCallBeforeDeliveryPrice(response.getCallBeforeDeliveryPrice());
        priceDetail.setPerPalletExchangePrice(response.getPerPalletExchangePrice());
        priceDetail.setPickUpTodayPrice(response.getPickUpTodayPrice());
        priceDetail.setPrivateConsigneePrice(response.getPrivateConsigneePrice());
        priceDetail.setTotalPrice(response.getTotalPrice());
        priceDetail.setIsDeleted(0);

        cgoBulkPriceDetailMapper.insertCgoBulkPriceDetail(priceDetail);
    }

    /**
     * 保存货物详情
     *
     * @param request 询价请求
     * @param bulkOrderId 订单ID
     */
    private void saveCargoDetails(BulkQuotationRequest request, String bulkOrderId)
    {
        if (request.getCargoList() != null && !request.getCargoList().isEmpty()) {
            List<CgoBulkCargoDetail> cargoDetails = new ArrayList<>();

            for (BulkQuotationRequest.CargoInfo cargoInfo : request.getCargoList()) {
                CgoBulkCargoDetail cargoDetail = new CgoBulkCargoDetail();
                cargoDetail.setBulkOrderId(bulkOrderId);
                cargoDetail.setCargoCount(cargoInfo.getCargoCount());
                cargoDetail.setPackageType(cargoInfo.getPackageType());
                cargoDetail.setCargoLength(cargoInfo.getCargoLength());
                cargoDetail.setCargoWidth(cargoInfo.getCargoWidth());
                cargoDetail.setCargoHeight(cargoInfo.getCargoHeight());
                cargoDetail.setCargoUnitWeight(cargoInfo.getCargoUnitWeight());
                cargoDetail.setIsStack(cargoInfo.getIsStack());
                cargoDetail.setIsDeleted(0);

                cgoBulkCargoDetailMapper.insertCgoBulkCargoDetail(cargoDetail);

                saveAdrDetails(cargoInfo,bulkOrderId,cargoDetail.getId());

                cargoDetails.add(cargoDetail);
            }

//            cgoBulkCargoDetailMapper.batchInsertCgoBulkCargoDetail(cargoDetails);
        }
    }

    /**
     * 保存运输信息
     *
     * @param request 询价请求
     * @param bulkOrderId 订单ID
     */
    private void saveTransportInfo(BulkQuotationRequest request, String bulkOrderId)
    {
        CgoBulkTransportInfo transportInfo = new CgoBulkTransportInfo();
        transportInfo.setBulkOrderId(bulkOrderId);
        transportInfo.setIsDeleted(0);

        // 设置日期信息
        if (request.getPickUpDate() != null) {
            try {
                transportInfo.setPickUpDate(java.sql.Timestamp.valueOf(request.getPickUpDate()));
            } catch (Exception e) {
                log.warn("解析取货日期失败: {}", request.getPickUpDate());
            }
        }
        if (request.getDeliveryDate() != null) {
            try {
                transportInfo.setDeliveryDate(java.sql.Timestamp.valueOf(request.getDeliveryDate()));
            } catch (Exception e) {
                log.warn("解析送货日期失败: {}", request.getDeliveryDate());
            }
        }

        // 设置选项信息（已删除isCollectionToday和isNeutralShipping字段）

        // 设置提货地址信息
        if (request.getPickupAddress() != null) {
            BulkQuotationRequest.AddressInfo pickup = request.getPickupAddress();
            transportInfo.setPickUpLocation(request.getPickUpLocation());
            transportInfo.setPickUpCompanyName(pickup.getCompanyName());
            transportInfo.setPickUpCompanyStreetNumber(pickup.getCompanyStreetNumber());
            transportInfo.setPickUpCompanyPostalCode(pickup.getCompanyPostalCode());
            transportInfo.setPickUpCompanyCity(pickup.getCompanyCity());
            transportInfo.setPickUpCompanyCountry(pickup.getCompanyCountry());
            transportInfo.setPickUpCustomerName(pickup.getCustomerName());
            transportInfo.setPickUpCustomerEmail(pickup.getCustomerEmail());
            transportInfo.setPickUpCustomerPhonePrefix(pickup.getCustomerPhonePrefix());
            transportInfo.setPickUpCustomerPhone(pickup.getCustomerPhone());
            transportInfo.setPickUpCustomerInformation(pickup.getCustomerInformation());
            transportInfo.setPickUpReference(pickup.getReference());
        }

        // 设置送货地址信息
        if (request.getDeliveryAddress() != null) {
            BulkQuotationRequest.AddressInfo delivery = request.getDeliveryAddress();
            transportInfo.setDeliveryLocation(request.getDeliveryLocation());
            transportInfo.setDeliveryCompanyName(delivery.getCompanyName());
            transportInfo.setDeliveryCompanyStreetNumber(delivery.getCompanyStreetNumber());
            transportInfo.setDeliveryCompanyPostalCode(delivery.getCompanyPostalCode());
            transportInfo.setDeliveryCompanyCity(delivery.getCompanyCity());
            transportInfo.setDeliveryCompanyCountry(delivery.getCompanyCountry());
            transportInfo.setDeliveryCustomerName(delivery.getCustomerName());
            transportInfo.setDeliveryCustomerEmail(delivery.getCustomerEmail());
            transportInfo.setDeliveryCustomerPhonePrefix(delivery.getCustomerPhonePrefix());
            transportInfo.setDeliveryCustomerPhone(delivery.getCustomerPhone());
            transportInfo.setDeliveryCustomerInformation(delivery.getCustomerInformation());
            transportInfo.setDeliveryReference(delivery.getReference());
        }

        cgoBulkTransportInfoMapper.insertCgoBulkTransportInfo(transportInfo);
    }

    /**
     * 保存危险品信息
     *
     * @param cargoInfo 货物信息
     * @param bulkOrderId 订单ID
     */
    private void saveAdrDetails(BulkQuotationRequest.CargoInfo cargoInfo, String bulkOrderId, Long cargoId)
    {
        if (cargoInfo.getAdrList() != null && !cargoInfo.getAdrList().isEmpty()) {
            for (BulkQuotationRequest.AdrInfo adrInfo : cargoInfo.getAdrList()) {
                CgoBulkAdrDetail adrDetail = new CgoBulkAdrDetail();
                adrDetail.setBulkOrderId(bulkOrderId);
                adrDetail.setBulkCargoId(cargoId);
                adrDetail.setUnNumber(adrInfo.getUnNumber());
                adrDetail.setQuantity(adrInfo.getQuantity());
                adrDetail.setNetWeightPerPiece(adrInfo.getNetWeightPerPiece());
                adrDetail.setGrossWeightPerPiece(adrInfo.getGrossWeightPerPiece());
                adrDetail.setTypeOfPackaging(adrInfo.getTypeOfPackaging());
                adrDetail.setExemptedQuantity(adrInfo.getExemptedQuantity());
                adrDetail.setLimitedQuantity(adrInfo.getLimitedQuantity());
                adrDetail.setEnvironmentallyHazardous(adrInfo.getEnvironmentallyHazardous());
                adrDetail.setIsDeleted(0);

                cgoBulkAdrDetailMapper.insertCgoBulkAdrDetail(adrDetail);
            }
        }
    }

    /**
     * 检查用户是否为管理员
     *
     * @param user 用户信息
     * @return 是否为管理员
     */
    private boolean isAdmin(SysUser user)
    {
        List<SysRole> userRoles = roleMapper.selectRolePermissionByUserId(user.getUserId());
        return userRoles.stream().anyMatch(role -> "admin".equals(role.getRoleKey()));
    }

    /**
     * 检查用户是否为财务员
     *
     * @param user 用户信息
     * @return 是否为财务员
     */
    private boolean isFinance(SysUser user)
    {
        List<SysRole> userRoles = roleMapper.selectRolePermissionByUserId(user.getUserId());
        return userRoles.stream().anyMatch(role -> "finance".equals(role.getRoleKey()));
    }


    /**
     * 检查用户是否为企业用户
     *
     * @param user 用户信息
     * @return 是否为企业用户
     */
    private boolean isCompany(SysUser user)
    {
        List<SysRole> userRoles = roleMapper.selectRolePermissionByUserId(user.getUserId());
        return userRoles.stream().anyMatch(role -> "company".equals(role.getRoleKey()));
    }


    /**
     * 获取当前用户的角色key
     *
     * @return 角色key：admin/finance/company
     */
    private String getCurrentUserRoleKey()
    {
        try {
            SysUser currentUser = SecurityUtils.getLoginUser().getUser();
            List<SysRole> roles = roleMapper.selectRolePermissionByUserId(currentUser.getUserId());
            for (SysRole role : roles) {
                String roleKey = role.getRoleKey();
                if ("admin".equals(roleKey) || "finance".equals(roleKey) || "company".equals(roleKey)) {
                    return roleKey;
                }
            }
            // 默认返回admin
            return "admin";
        } catch (Exception e) {
            log.error("获取用户角色key失败", e);
            return "admin";
        }
    }

    /**
     * 验证状态流转是否允许
     *
     * @param currentStatus 当前状态
     * @param nextStatus 下一个状态
     * @param roleKey 用户角色key
     * @return 是否允许
     */
    private boolean isStatusFlowAllowed(String currentStatus, String nextStatus, String roleKey)
    {
        if (currentStatus == null || nextStatus == null || roleKey == null) {
            return false;
        }
        CgoBulkStatusFlow statusFlow = cgoBulkStatusFlowService.selectStatusFlow(currentStatus, nextStatus, roleKey);
        return statusFlow != null;
    }

    /**
     * 设置客户信息
     * 参照集卡订单中的判断逻辑，通过token获取userName，然后与cgo_company_user_info表中的email字段匹配
     * 如果能够找到数据，那么证明是企业用户，如果没有找到就是管理员
     *
     * @param orderInfo 订单信息
     * @param currentUser 当前用户
     */
    private void setCustomerInfo(CgoBulkOrderInfo orderInfo, SysUser currentUser)
    {
        try {
            // 从token中获取用户名
            String userName = SecurityUtils.getUsername();
            if (userName == null || userName.isEmpty()) {
                userName = currentUser.getUserName();
            }

            // 根据userName查询企业用户信息
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByUserName(userName);

            if (userInfo != null) {
                // 企业用户下单
                orderInfo.setCustomerEmail(userInfo.getEmail());
                orderInfo.setCustomerName(userInfo.getName());
                orderInfo.setCustomerId(userInfo.getId());

                // 根据companyId查询企业信息
                if (userInfo.getCompanyId() != null) {
                    CgoCompanyInfo companyInfo = cgoCompanyInfoService.selectCgoCompanyInfoById(userInfo.getCompanyId());
                    if (companyInfo != null) {
                        orderInfo.setCustomerCompany(companyInfo.getCompanyName() != null ? companyInfo.getCompanyName() : "");
                    } else {
                        orderInfo.setCustomerCompany("未知企业");
                    }
                } else {
                    orderInfo.setCustomerCompany("未知企业");
                }
            } else {
                // 管理员下单，从sys_user表获取信息
                orderInfo.setCustomerEmail(currentUser.getEmail());
                orderInfo.setCustomerName(currentUser.getNickName() != null ? currentUser.getNickName() : currentUser.getUserName());
                orderInfo.setCustomerCompany("beeker管理员"); // 管理员下单时，企业名称设为系统管理员
                orderInfo.setCustomerId(currentUser.getUserId());
            }
        } catch (Exception e) {
            log.error("设置客户信息失败: {}", e.getMessage(), e);
            // 发生异常时使用系统用户信息作为默认值
            orderInfo.setCustomerName(currentUser.getUserName());
            orderInfo.setCustomerEmail(currentUser.getEmail());
            orderInfo.setCustomerCompany("未知企业");
        }
    }

    /**
     * 获取操作员类型
     *
     * @param userName 用户名
     * @return 操作员类型
     */
    private String getOperatorType(String userName) {
        Long roleId = SecurityUtils.getLoginUser().getUser().getRoles().get(0).getRoleId();
        if(roleId == 1L || roleId == 2L){
            return "admin";
        }else if(roleId == 100L){
            return "company";
        }
        //查不到信息默认按照管理员处理
        return "admin";
    }

    /**
     * 获取操作员ID
     *
     * @param userName 用户名
     * @return 操作员ID
     */
    private Long getOperatorId(String userName) {
        try {
            SysUser currentUser = SecurityUtils.getLoginUser().getUser();
            return currentUser.getUserId();
        } catch (Exception e) {
            log.error("获取操作员ID失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 取消订单
     *
     * @param bulkOrderId 订单号
     * @param reason 取消原因
     * @return 结果
     */
    @Override
    public int cancelOrder(String bulkOrderId, String reason)
    {
        try {
            // 获取当前订单信息
            CgoBulkOrderInfo orderInfo = cgoBulkOrderInfoMapper.selectCgoBulkOrderInfoByOrderId(bulkOrderId);
            if (orderInfo == null) {
                log.error("订单不存在：{}", bulkOrderId);
                return 0;
            }

            // 获取当前用户信息
            String userName = SecurityUtils.getUsername();
            String operatorType = getOperatorType(userName);
//            String operatorType = SecurityUtils.getLoginUser().getUserType();
            Long operatorId = getOperatorId(userName);

            String currentStatus = orderInfo.getBulkOrderStatus();

            // 获取当前用户的角色key
            String roleKey = getCurrentUserRoleKey();

            Long sysNotifyId = 1L;
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoById(orderInfo.getCustomerId());
            if(userInfo != null){
                sysNotifyId = sysUserMapper.selectUserByUserName(userInfo.getEmail()).getUserId();
            }else{
                sysNotifyId = orderInfo.getCustomerId();
            }

            // 判断是否可以取消
            if ("company".equals(operatorType)) {
                // 验证状态流转是否允许：从当前状态流转到"取消中"
                if (!isStatusFlowAllowed(currentStatus, "取消中", roleKey)) {
                    log.error("企业客户不能取消当前状态的订单：当前状态={}，用户角色={}，订单号={}",
                        currentStatus, roleKey, bulkOrderId);
                    return -1; // 返回-1表示状态不允许取消
                }

                // 企业客户取消订单，状态改为"取消中"，需要管理员审核
                int result = cgoBulkOrderInfoMapper.updateOrderStatus(bulkOrderId, "取消中", "取消原因：" + reason);

                if (result > 0) {
                    // 记录操作到订单操作记录表
                    cgoBulkOrderRecordService.recordOrderOperation(
                        bulkOrderId,
                        operatorId,
                        "company_customer",
                        "bulk_order_status",
                        currentStatus,
                        "取消中",
                        "用户申请取消订单，原因：" + reason
                    );

                    // 发送系统通知给管理员
                    try {
                        String title = "散货订单取消申请";
                        String content = String.format("客户申请取消散货订单：\n订单号：  \t%s\n取消原因：\t%s\n申请时间：\t%s",
                            bulkOrderId, reason, DateUtils.getChineseFormatNow());
                        sysNotifyService.sendNotifyToAdmins(title, content, "order");
                        log.info("散货订单取消申请通知已发送给管理员，订单号：{}", bulkOrderId);
                    } catch (Exception e) {
                        log.error("发送散货订单取消申请通知失败，订单号：{}", bulkOrderId, e);
                    }
                }

                return 1;
            } else {
                // 验证状态流转是否允许：从当前状态流转到"已取消"
                if (!isStatusFlowAllowed(currentStatus, "已取消", roleKey)) {
                    log.error("管理员不能取消当前状态的订单：当前状态={}，用户角色={}，订单号={}",
                        currentStatus, roleKey, bulkOrderId);
                    return -1; // 返回-1表示状态不允许取消
                }

                // 管理员可以直接取消订单，状态改为"已取消"
                int result = cgoBulkOrderInfoMapper.updateOrderStatus(bulkOrderId, "已取消", "管理员取消，原因：" + reason);

                if (result > 0) {
                    // 记录操作到订单操作记录表
                    cgoBulkOrderRecordService.recordOrderOperation(
                        bulkOrderId,
                        operatorId,
                        "admin",
                        "bulk_order_status",
                        currentStatus,
                        "已取消",
                        "管理员取消订单，原因：" + reason
                    );

                    // 发送系统通知和邮件通知给客户
                    try {
                        String title = "散货订单已取消";
                        String content = String.format("您的散货订单已被管理员取消：\n订单号：  \t%s\n取消原因：\t%s\n取消时间：\t%s",
                            bulkOrderId, reason, DateUtils.getChineseFormatNow());
                        sysNotifyService.sendNotifyToUser(sysNotifyId, title, content, "order");
                        log.info("散货订单取消通知已发送给客户，订单号：{}，客户ID：{}", bulkOrderId, orderInfo.getCustomerId());
                    } catch (Exception e) {
                        log.error("发送散货订单取消通知失败，订单号：{}", bulkOrderId, e);
                    }

//                    // 保留邮件通知
//                    try {
//                        notificationService.sendBulkOrderStatusChangeEmail(orderInfo, "订单已取消", "管理员取消订单，原因：" + reason);
//                    } catch (Exception e) {
//                        log.error("发送散货订单取消邮件通知失败，订单号：{}", bulkOrderId, e);
//                    }
                }

                return 2;
            }
        } catch (Exception e) {
            log.error("取消订单失败", e);
            return 0;
        }
    }

    /**
     * 审核取消订单
     *
     * @param bulkOrderId 订单号
     * @param approved 是否通过审核
     * @param reason 审核原因
     * @return 结果
     */
    @Override
    public int reviewCancelOrder(String bulkOrderId, boolean approved, String reason)
    {
        try {
            // 获取当前订单信息
            CgoBulkOrderInfo orderInfo = cgoBulkOrderInfoMapper.selectCgoBulkOrderInfoByOrderId(bulkOrderId);
            if (orderInfo == null) {
                log.error("订单不存在：{}", bulkOrderId);
                return 0;
            }

            // 检查订单状态是否为"取消中"
            if (!"取消中".equals(orderInfo.getBulkOrderStatus())) {
                log.error("订单状态不是取消中，无法审核：{}", orderInfo.getBulkOrderStatus());
                return -1; // 返回-1表示状态不允许审核
            }

            // 获取当前用户信息
            String userName = SecurityUtils.getUsername();
            String operatorType = getOperatorType(userName);
            Long operatorId = getOperatorId(userName);

            // 只有管理员可以审核取消订单
            if (!"admin".equals(operatorType)) {
                log.error("只有管理员可以审核取消订单");
                return -2; // 返回-2表示权限不足
            }

            int result;
            String newStatus;
            String operationRemark;

            Long sysNotifyId = 1L;
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoById(orderInfo.getCustomerId());
            if(userInfo != null){
                sysNotifyId = sysUserMapper.selectUserByUserName(userInfo.getEmail()).getUserId();
            }else{
                sysNotifyId = orderInfo.getCustomerId();
            }

            if (approved) {
                // 验证状态流转是否允许：从"取消中"流转到"已取消"
//                String roleKey = getCurrentUserRoleKey();
//                if (!isStatusFlowAllowed("取消中", "已取消", roleKey)) {
//                    log.error("状态流转不允许：当前状态=取消中，目标状态=已取消，用户角色={}，订单号={}",
//                        roleKey, bulkOrderId);
//                    return -1; // 返回-1表示状态流转不允许
//                }

                // 审核通过，订单状态改为"已取消"
                newStatus = "已取消";
                operationRemark = "管理员审核通过取消申请，原因：" + reason;
                result = cgoBulkOrderInfoMapper.updateOrderStatus(bulkOrderId, newStatus, operationRemark);

                if (result > 0) {
                    // 记录操作到订单操作记录表
                    cgoBulkOrderRecordService.recordOrderOperation(
                        bulkOrderId,
                        operatorId,
                            operatorType,
                        "bulk_order_status",
                        "取消中",
                        newStatus,
                        operationRemark
                    );

                    // 发送系统通知和邮件通知给客户
                    try {
                        String title = "散货订单取消申请已通过";
                        String content = String.format("您的散货订单取消申请已通过审核：\n订单号：  \t%s\n审核结果：\t已取消\n审核原因：\t%s\n审核时间：\t%s",
                            bulkOrderId, reason, DateUtils.getChineseFormatNow());
                        sysNotifyService.sendNotifyToUser(sysNotifyId, title, content, "order");
                        log.info("散货订单取消审核通过通知已发送给客户，订单号：{}，客户ID：{}", bulkOrderId, orderInfo.getCustomerId());
                    } catch (Exception e) {
                        log.error("发送散货订单取消审核通过通知失败，订单号：{}", bulkOrderId, e);
                    }

//                    //邮件通知
//                    try {
//                        notificationService.sendBulkOrderStatusChangeEmail(orderInfo, emailStatus, operationRemark);
//                    } catch (Exception e) {
//                        log.error("发送散货订单取消审核通过邮件通知失败，订单号：{}", bulkOrderId, e);
//                    }
                }
            } else {
                // 审核不通过，订单状态恢复到之前的状态
                CgoBulkOrderRecord cgoBulkOrderRecord = cgoBulkOrderRecordService.selectLatestByOrderIdAndAfterOperate(bulkOrderId, "取消中");
                newStatus = cgoBulkOrderRecord.getBeforeOperate();
                operationRemark = "管理员审核不通过取消申请，原因：" + reason;
                result = cgoBulkOrderInfoMapper.updateOrderStatus(bulkOrderId, newStatus, operationRemark);

                if (result > 0) {
                    // 记录操作到订单操作记录表
                    cgoBulkOrderRecordService.recordOrderOperation(
                        bulkOrderId,
                        operatorId,
                        operatorType,
                        "bulk_order_status",
                        "取消中",
                        newStatus,
                        operationRemark
                    );

                    // 发送系统通知和邮件通知给客户
                    try {
                        String title = "散货订单取消申请未通过";
                        String content = String.format("您的散货订单取消申请未通过审核：\n订单号：  \t%s\n审核结果：\t未通过\n审核原因：\t%s\n审核时间：\t%s",
                            bulkOrderId, reason, DateUtils.getChineseFormatNow());
                        sysNotifyService.sendNotifyToUser(sysNotifyId, title, content, "order");
                        log.info("散货订单取消审核不通过通知已发送给客户，订单号：{}，客户ID：{}", bulkOrderId, orderInfo.getCustomerId());
                    } catch (Exception e) {
                        log.error("发送散货订单取消审核不通过通知失败，订单号：{}", bulkOrderId, e);
                    }

//                    //邮件通知
//                    try {
//                        notificationService.sendBulkOrderStatusChangeEmail(orderInfo, emailStatus, operationRemark);
//                    } catch (Exception e) {
//                        log.error("发送散货订单取消审核不通过邮件通知失败，订单号：{}", bulkOrderId, e);
//                    }
                }
            }

            return result;
        } catch (Exception e) {
            log.error("审核取消订单失败", e);
            return 0;
        }
    }

    /**
     * 添加额外费用
     *
     * @param bulkOrderId 订单号
     * @param feeType 费用类型
     * @param feeAmount 费用金额
     * @param feeRemark 费用备注
     * @return 结果
     */
    @Override
    @Transactional
    public int addExtraFee(String bulkOrderId, String feeType, BigDecimal feeAmount, String feeRemark)
    {
        // 判断用户是否有权限,只有管理员财务员才能添加额外费用
        SysUser user = SecurityUtils.getLoginUser().getUser();
        if(!isFinance(user) && !isAdmin(user)){
            log.error("用户没有权限");
            return 0;
        }


        try {
            // 获取订单信息
            CgoBulkOrderInfo orderInfo = cgoBulkOrderInfoMapper.selectCgoBulkOrderInfoByOrderId(bulkOrderId);
            if(orderInfo == null){
                log.error("订单不存在");
                return 0;
            }

            Long sysNotifyId = 1L;
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoById(orderInfo.getCustomerId());
            if(userInfo != null){
                sysNotifyId = sysUserMapper.selectUserByUserName(userInfo.getEmail()).getUserId();
            }else{
                sysNotifyId = orderInfo.getCustomerId();
            }

            // 1. 保存额外费用到cgo_bulk_extra_price表
            CgoBulkExtraPrice extraPrice = new CgoBulkExtraPrice();
            extraPrice.setBulkOrderId(bulkOrderId);
            extraPrice.setExtraFeeName(feeType);
            extraPrice.setExtraFee(feeAmount);
            extraPrice.setCreateTime(DateUtils.getNowDate());
            extraPrice.setIsDeleted(0L);

            int result = cgoBulkExtraPriceService.insertCgoBulkExtraPrice(extraPrice);
            if (result <= 0) {
                log.error("保存额外费用到数据库失败");
                return 0;
            }

            // 2. 记录操作到订单操作记录表
            cgoBulkOrderRecordService.recordOrderOperation(
                bulkOrderId,
                user.getUserId(),
                "财务员",
                "添加额外费用",
                "无",
                "添加费用类型：" + feeType + "，金额：" + feeAmount + "欧元",
                "管理员添加额外费用"
            );

            // 3. 重新计算总价格
            recalculateTotalPrice(bulkOrderId,feeAmount);

            // 4. 发送通知给客户
            try {
                String title = "散货订单额外费用通知";
                String content = String.format("您的散货订单已添加额外费用：\n订单号：  \t%s\n费用类型：\t%s\n费用金额：\t%s欧元\n添加时间：\t%s",
                    bulkOrderId, feeType, feeAmount, DateUtils.getChineseFormatNow());
                sysNotifyService.sendNotifyToUser(sysNotifyId, title, content, "order");
                log.info("散货订单额外费用通知已发送给客户，订单号：{}，客户ID：{}", bulkOrderId, orderInfo.getCustomerId());
            } catch (Exception e) {
                log.error("发送散货订单额外费用通知失败，订单号：{}", bulkOrderId, e);
            }

            // 5. 发送邮件通知给客户
            CompletableFuture.runAsync(() -> {try {
                notificationService.sendExtraFeeEmail(
                    orderInfo.getCustomerEmail(),
                    "散货",
                    "添加",
                    bulkOrderId,
                    feeType,
                    feeAmount != null ? feeAmount.toPlainString() : "0"
                );
                log.info("散货订单额外费用邮件通知已发送给客户，订单号：{}", bulkOrderId);
            } catch (Exception e) {
                log.error("发送散货订单额外费用邮件通知失败，订单号：{}", bulkOrderId, e);
            }
            });
            return result;
        } catch (Exception e) {
            log.error("添加额外费用失败", e);
            return 0;
        }

    }

    /**
     * 获取订单额外费用列表
     *
     * @param bulkOrderId 订单号
     * @return 额外费用列表
     */
    @Override
    public List<Map<String, Object>> getOrderExtraFees(String bulkOrderId)
    {
        List<Map<String, Object>> extraFees = new ArrayList<>();

        try {
            // 从cgo_bulk_extra_price表中获取额外费用数据
            List<CgoBulkExtraPrice> extraPrices = cgoBulkExtraPriceService.selectCgoBulkExtraPriceByOrderId(bulkOrderId);

            for (CgoBulkExtraPrice extraPrice : extraPrices) {
                Map<String, Object> feeInfo = new HashMap<>();
                feeInfo.put("id", extraPrice.getId());
                feeInfo.put("feeType", extraPrice.getExtraFeeName());
                feeInfo.put("feeAmount", extraPrice.getExtraFee());
                feeInfo.put("createTime", extraPrice.getCreateTime());
                feeInfo.put("updateTime", extraPrice.getUpdateTime());
                extraFees.add(feeInfo);
            }
        } catch (Exception e) {
            log.error("获取订单额外费用列表失败", e);
        }

        return extraFees;
    }

    /**
     * 重新计算总价格
     * 直接从cgo_bulk_price_detail表中获取总价格，加上所有额外费用
     *
     * @param bulkOrderId 订单号
     */
    private void recalculateTotalPrice(String bulkOrderId,BigDecimal feeAmount)
    {
        try {
            // 1. 获取订单价格详情
            CgoBulkPriceDetail priceDetail = cgoBulkPriceDetailMapper.selectCgoBulkPriceDetailByOrderId(bulkOrderId);
            if (priceDetail == null) {
                log.error("未找到订单价格详情，订单号：{}", bulkOrderId);
                return;
            }

            // 2. 获取原总价格
            BigDecimal originalTotalPrice = BigDecimal.ZERO;
            if (priceDetail.getTotalPrice() != null) {
                originalTotalPrice = priceDetail.getTotalPrice();
            }

            // 3. 新总价格 = 原总价格 + 新添加额外费用
            BigDecimal newTotalPrice = originalTotalPrice.add(feeAmount);

            // 4. 更新价格详情
            priceDetail.setTotalPrice(newTotalPrice);
            priceDetail.setUpdateTime(DateUtils.getNowDate());
            cgoBulkPriceDetailMapper.updateCgoBulkPriceDetail(priceDetail);

            log.info("重新计算订单总价格完成，订单号：{}，原总价：{}，新增额外费用：{}，新总价：{}",
                bulkOrderId, originalTotalPrice, feeAmount, newTotalPrice);

        } catch (Exception e) {
            log.error("重新计算总价格失败，订单号：{}", bulkOrderId, e);
        }
    }

    /**
     * 删除额外费用
     *
     * @param bulkOrderId 订单号
     * @param feeType 费用类型
     * @param feeAmount 费用金额
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteExtraFee(String bulkOrderId, String feeType, BigDecimal feeAmount, String feeRemark)
    {
        // 检查用户权限，只有管理员财务员可以删除额外费用
        SysUser user = SecurityUtils.getLoginUser().getUser();
        if(!isFinance(user) && !isAdmin(user)){
            log.error("用户没有权限");
            return 0;
        }

        try {
            // 1. 根据订单号、费用类型和费用金额查询额外费用记录
            CgoBulkExtraPrice queryParam = new CgoBulkExtraPrice();
            queryParam.setBulkOrderId(bulkOrderId);
            queryParam.setExtraFeeName(feeType);
            queryParam.setExtraFee(feeAmount);
            queryParam.setIsDeleted(0L); // 只查询未删除的记录

            List<CgoBulkExtraPrice> extraPrices = cgoBulkExtraPriceService.selectCgoBulkExtraPriceList(queryParam);
            if (extraPrices == null || extraPrices.isEmpty()) {
                log.error("未找到匹配的额外费用记录，订单号：{}，费用类型：{}，费用金额：{}", bulkOrderId, feeType, feeAmount);
                return 0;
            }

            // 取第一条匹配的记录进行删除
            CgoBulkExtraPrice extraPrice = extraPrices.get(0);

            // 2. 获取订单信息
            CgoBulkOrderInfo orderInfo = cgoBulkOrderInfoMapper.selectCgoBulkOrderInfoByOrderId(bulkOrderId);
            if (orderInfo == null) {
                log.error("订单不存在，订单号：{}", bulkOrderId);
                return 0;
            }

            Long sysNotifyId = 1L;
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoById(orderInfo.getCustomerId());
            if(userInfo != null){
                sysNotifyId = sysUserMapper.selectUserByUserName(userInfo.getEmail()).getUserId();
            }else{
                sysNotifyId = orderInfo.getCustomerId();
            }

            // 3. 逻辑删除额外费用（设置is_deleted=1）
            extraPrice.setIsDeleted(1L);
            extraPrice.setUpdateTime(DateUtils.getNowDate());
            int result = cgoBulkExtraPriceService.updateCgoBulkExtraPrice(extraPrice);
            if (result <= 0) {
                log.error("删除额外费用失败，订单号：{}，费用类型：{}，费用金额：{}", bulkOrderId, feeType, feeAmount);
                return 0;
            }

            // 4. 记录操作到订单操作记录表
            cgoBulkOrderRecordService.recordOrderOperation(
                bulkOrderId,
                user.getUserId(),
                "财务员",
                "删除额外费用",
                "无",
                "删除费用类型：" + feeType + "，金额：" + feeAmount + "欧元",
                "财务员删除额外费用"
            );

            // 5. 重新计算总价格（从总价格中减去删除的费用）
            recalculateTotalPriceAfterDelete(bulkOrderId, feeAmount);

            // 6. 发送通知给客户
            try {
                String title = "散货订单额外费用删除通知";
                String content = String.format("您的集卡订单已删除额外费用：\n订单号：  \t%s\n费用类型：\t%s\n费用金额：\t%s欧元\n添加时间：\t%s",
                    bulkOrderId, feeType, feeAmount, DateUtils.getChineseFormatNow());
                sysNotifyService.sendNotifyToUser(sysNotifyId, title, content, "order");
                log.info("散货订单额外费用删除通知已发送给客户，订单号：{}，客户ID：{}", bulkOrderId, orderInfo.getCustomerId());
            } catch (Exception e) {
                log.error("发送散货订单额外费用删除通知失败，订单号：{}", bulkOrderId, e);
            }

            // 7. 发送邮件通知给客户
            CompletableFuture.runAsync(() -> {
                try {
                    notificationService.sendExtraFeeEmail(
                            orderInfo.getCustomerEmail(),
                            "散货",
                            "删除",
                            bulkOrderId,
                            feeType,
                            feeAmount != null ? feeAmount.toPlainString() : "0"
                    );
                    log.info("散货订单额外费用删除邮件通知已发送给客户，订单号：{}", bulkOrderId);
                } catch (Exception e) {
                    log.error("发送散货订单额外费用删除邮件通知失败，订单号：{}", bulkOrderId, e);
                }
            });
            return result;
        } catch (Exception e) {
            log.error("删除额外费用失败", e);
            return 0;
        }
    }

    /**
     * 重新计算总价格（删除额外费用后）
     * 从总价格中减去删除的额外费用
     *
     * @param bulkOrderId 订单号
     * @param feeAmount 删除的费用金额
     */
    private void recalculateTotalPriceAfterDelete(String bulkOrderId, BigDecimal feeAmount)
    {
        try {
            // 1. 获取订单价格详情
            CgoBulkPriceDetail priceDetail = cgoBulkPriceDetailMapper.selectCgoBulkPriceDetailByOrderId(bulkOrderId);
            if (priceDetail == null) {
                log.error("未找到订单价格详情，订单号：{}", bulkOrderId);
                return;
            }

            // 2. 获取原总价格
            BigDecimal originalTotalPrice = BigDecimal.ZERO;
            if (priceDetail.getTotalPrice() != null) {
                originalTotalPrice = priceDetail.getTotalPrice();
            }

            // 3. 新总价格 = 原总价格 - 删除的额外费用
            BigDecimal newTotalPrice = originalTotalPrice.subtract(feeAmount);

            // 4. 更新价格详情
            priceDetail.setTotalPrice(newTotalPrice);
            priceDetail.setUpdateTime(DateUtils.getNowDate());
            cgoBulkPriceDetailMapper.updateCgoBulkPriceDetail(priceDetail);

            log.info("重新计算订单总价格完成，订单号：{}，原总价：{}，删除额外费用：{}，新总价：{}",
                bulkOrderId, originalTotalPrice, feeAmount, newTotalPrice);

        } catch (Exception e) {
            log.error("重新计算总价格失败，订单号：{}", bulkOrderId, e);
        }
    }

    /**
     * 更新订单备注
     *
     * @param bulkOrderId 订单号
     * @param remark 订单备注
     * @return 结果
     */
    @Override
    @Transactional
    public int updateOrderRemark(String bulkOrderId, String remark)
    {
        try {
            // 1. 权限检查：只有管理员或财务员可以更新订单备注
            SysUser currentUser = SecurityUtils.getLoginUser().getUser();
            if (!isAdmin(currentUser) && !isFinance(currentUser)) {
                log.error("用户没有权限更新订单备注，用户ID：{}", currentUser.getUserId());
                return 0;
            }

            // 2. 获取订单信息
            CgoBulkOrderInfo orderInfo = cgoBulkOrderInfoMapper.selectCgoBulkOrderInfoByOrderId(bulkOrderId);
            if (orderInfo == null) {
                log.error("订单不存在，订单号：{}", bulkOrderId);
                return 0;
            }

            // 3. 更新订单备注
            int result = cgoBulkOrderInfoMapper.updateOrderRemark(bulkOrderId, remark);
            if (result <= 0) {
                log.error("更新订单备注失败，订单号：{}", bulkOrderId);
                return 0;
            }

//            // 4. 发送系统通知给客户
//            try {
//                String title = "订单备注更新通知";
//                String content = String.format("您的散货订单备注已更新：\n订单号：\\t%s\n备注：\\t%s",
//                    bulkOrderId, remark != null ? remark : "无");
//                sysNotifyService.sendNotifyToUser(orderInfo.getCustomerId(), title, content, "order");
//                log.info("散货订单备注更新通知已发送给客户，订单号：{}，客户ID：{}", bulkOrderId, orderInfo.getCustomerId());
//            } catch (Exception e) {
//                log.error("发送散货订单备注更新通知失败，订单号：{}", bulkOrderId, e);
//            }

            return result;
        } catch (Exception e) {
            log.error("更新订单备注失败", e);
            return 0;
        }
    }

    /**
     * 模糊匹配订单号查询订单列表
     *
     * @param orderIdKeyword 订单号关键词（模糊匹配）
     * @return 散货订单信息集合
     */
    @Override
    public List<CgoBulkOrderInfo> selectCgoBulkOrderInfoByOrderIdLike(String orderIdKeyword)
    {
        // 获取当前用户的企业名称，如果是企业用户则返回企业名称，如果是管理员则返回null
        String companyName = null;
        try {
            String userName = SecurityUtils.getUsername();
            CgoCompanyUserInfo companyUserInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByUserName(userName);
            if (companyUserInfo != null && companyUserInfo.getCompanyId() != null) {
                // 企业用户：获取企业名称
                CgoCompanyInfo companyInfo = cgoCompanyInfoService.selectCgoCompanyInfoById(companyUserInfo.getCompanyId());
                if (companyInfo != null) {
                    companyName = companyInfo.getCompanyName();
                }
            }
        } catch (Exception e) {
            log.error("获取企业用户信息失败", e);
        }
        // 如果是管理员，companyName为null，查询所有订单

        return cgoBulkOrderInfoMapper.selectCgoBulkOrderInfoByOrderIdLike(orderIdKeyword, companyName);
    }

}
