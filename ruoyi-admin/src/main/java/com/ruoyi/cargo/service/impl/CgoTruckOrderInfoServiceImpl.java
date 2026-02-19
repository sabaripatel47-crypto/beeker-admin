package com.ruoyi.cargo.service.impl;

import java.util.*;
import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.cargo.domain.*;
import com.ruoyi.cargo.domain.dto.TruckQuotationRequest;
import com.ruoyi.cargo.domain.dto.TruckQuotationResponse;
import com.ruoyi.cargo.domain.vo.CgoTruckOrderInfoListVo;
import com.ruoyi.cargo.domain.vo.CgoTruckPriceDetailVo;
import com.ruoyi.cargo.mapper.*;
import com.ruoyi.cargo.service.*;
import com.ruoyi.cargo.service.ISysNotifyService;
import com.ruoyi.system.mapper.SysRoleMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.user.service.ICgoCompanyUserInfoService;
import com.ruoyi.user.service.ICgoCompanyInfoService;
import com.ruoyi.user.domain.CgoCompanyUserInfo;
import com.ruoyi.user.domain.CgoCompanyInfo;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.system.service.ISysRoleService;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.core.redis.RedisCache;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 集卡订单信息Service业务层处理
 *
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoTruckOrderInfoServiceImpl implements ICgoTruckOrderInfoService
{
    private static final Logger logger = LoggerFactory.getLogger(CgoTruckOrderInfoServiceImpl.class);
    @Autowired
    private CgoTruckOrderInfoMapper cgoTruckOrderInfoMapper;

    @Autowired
    private CgoTruckRouteDetailMapper cgoTruckRouteDetailMapper;

    @Autowired
    private CgoTruckCargoDetailMapper cgoTruckCargoDetailMapper;

    @Autowired
    private CgoTruckContainerDetailMapper cgoTruckContainerDetailMapper;

    @Autowired
    private CgoTruckPriceDetailMapper cgoTruckPriceDetailMapper;

    @Autowired
    private ITruckPriceCalculationService truckPriceCalculationService;

    @Autowired
    private IOrderNumberService orderNumberService;

    @Autowired
    private INotificationService notificationService;

    @Autowired
    private ISysNotifyService sysNotifyService;

    @Autowired
    private ICgoTruckOrderRecordService cgoTruckOrderRecordService;

    @Autowired
    private ICgoTruckCountryCoefficientService cgoTruckCountryCoefficientService;

    @Autowired
    private CgoEuropePostcodesMapper cgoEuropePostcodesMapper;

    @Autowired
    private IGoogleMapsService googleMapsService;

    @Autowired
    private ICgoCompanyUserInfoService cgoCompanyUserInfoService;

    @Autowired
    private ICgoCompanyInfoService cgoCompanyInfoService;

    @Autowired
    private ISysUserService sysUserService;

    @Autowired
    private ISysRoleService sysRoleService;

    @Autowired
    private ICgoTruckExtraPriceService cgoTruckExtraPriceService;

    @Autowired
    private ICoefficientService coefficientService;

    @Autowired
    private CgoTruckOrderRequirementMapper cgoTruckOrderRequirementMapper;

    @Autowired
    private ICgoTruckStatusFlowService cgoTruckStatusFlowService;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    /**
     * 查询集卡订单信息
     *
     * @param id 集卡订单信息主键
     * @return 集卡订单信息
     */
    @Override
    public CgoTruckOrderInfoListVo selectCgoTruckOrderInfoById(Long id)
    {
        CgoTruckOrderInfo cgoTruckOrderInfo = cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoById(id);
        CgoTruckPriceDetailVo cgoTruckPriceDetailVo = new CgoTruckPriceDetailVo();
        BeanUtil.copyProperties(cgoTruckOrderInfo.getPriceDetail(),cgoTruckPriceDetailVo);
        CgoTruckOrderInfoListVo cgoTruckOrderInfoListVo = new CgoTruckOrderInfoListVo();
        cgoTruckOrderInfoListVo.setPriceDetailVo(cgoTruckPriceDetailVo);
        BeanUtil.copyProperties(cgoTruckOrderInfo, cgoTruckOrderInfoListVo);

        return cgoTruckOrderInfoListVo;
    }

    /**
     * 查询集卡订单信息列表
     *
     * @param cgoTruckOrderInfo 集卡订单信息
     * @return 集卡订单信息
     */
    @Override
    public List<CgoTruckOrderInfo> selectCgoTruckOrderInfoList(CgoTruckOrderInfo cgoTruckOrderInfo)
    {
        // 非管理员用户按企业过滤
        SysUser currentUser = SecurityUtils.getLoginUser().getUser();
        if (!isAdmin(currentUser) && !isFinance(currentUser)) {
            CgoCompanyUserInfo companyUserInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByUserName(currentUser.getUserName());
            if (companyUserInfo != null) {
                cgoTruckOrderInfo.setCustomerCompany(
                    cgoCompanyInfoService.selectCgoCompanyInfoById(companyUserInfo.getCompanyId()).getCompanyName()
                );
            } else {
                return new ArrayList<>();
            }
        }
        return cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoList(cgoTruckOrderInfo);
    }

    /**
     * 查询集卡订单信息列表（包含额外费用）
     *
     * @param cgoTruckOrderInfo 集卡订单信息
     * @return 集卡订单信息
     */
    @Override
    public List<CgoTruckOrderInfo> selectCgoTruckOrderInfoListWithExtraFees(CgoTruckOrderInfo cgoTruckOrderInfo)
    {
        // 获取当前用户信息
        SysUser currentUser = SecurityUtils.getLoginUser().getUser();

        // 检查用户角色，如果不是管理员和财务员，只能查看自己企业的订单
        if (!isAdmin(currentUser) && !isFinance(currentUser)) {
            // 获取用户所属企业信息
            CgoCompanyUserInfo companyUserInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByUserName(currentUser.getUserName());
            if (companyUserInfo != null) {
                cgoTruckOrderInfo.setCustomerCompany(cgoCompanyInfoService.selectCgoCompanyInfoById(companyUserInfo.getCompanyId()).getCompanyName());
            } else {
                // 如果用户没有关联企业，返回空列表
                return new ArrayList<>();
            }
        }

        // 重新设置分页，确保主查询能够被分页拦截
        // 因为前面可能有其他数据库查询消耗了分页拦截
        com.ruoyi.common.utils.PageUtils.startPage();

        // 查询基础列表
        List<CgoTruckOrderInfo> list = cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoListWithExtraFees(cgoTruckOrderInfo);

        // 在转换为普通List之前，先创建PageInfo获取总记录数并保存到ThreadLocal
        // 这样即使list被转换为普通List，PageHelper的ThreadLocal中仍然保存着Page对象信息
//        PageInfo<CgoTruckOrderInfo> pageInfo = new PageInfo<>(list);
//        // PageHelper会在ThreadLocal中保存Page对象，PageInfo会自动从ThreadLocal中获取总记录数
//
//        List<CgoTruckOrderInfoListVo> listVo = list.stream()
//                .map(info -> {
//                    CgoTruckOrderInfoListVo vo = new CgoTruckOrderInfoListVo();
//                    BeanUtil.copyProperties(info, vo);
//                    return vo;
//                })
//                .collect(Collectors.toList());

        // 使用批量查询优化性能，避免N+1查询问题
        if (list != null && !list.isEmpty()) {

            // 非管理员用户不返回备注信息
            if(!isAdmin(currentUser) && !isFinance(currentUser)){
                list.forEach(orderInfo -> {
                    orderInfo.setTruckOrderRemark(null);
                });
            }

            // 收集所有订单ID
            List<String> truckOrderIds = new ArrayList<>();
            for (CgoTruckOrderInfo orderInfo : list) {
                String truckOrderId = orderInfo.getTruckOrderId();
                if (truckOrderId != null && !truckOrderId.isEmpty()) {
                    truckOrderIds.add(truckOrderId);
                }
            }

            // 批量查询所有关联数据
            List<CgoTruckPriceDetail> allPriceDetails = cgoTruckPriceDetailMapper.selectCgoTruckPriceDetailByOrderIds(truckOrderIds);

//            // 或者如果是将整个列表转换为VO列表
//            List<CgoTruckPriceDetailVo> allPriceDetailsVo = allPriceDetails.stream()
//                    .map(info -> {
//                        CgoTruckPriceDetailVo vo = new CgoTruckPriceDetailVo();
//                        BeanUtil.copyProperties(info, vo);
//                        return vo;
//                    })
//                    .collect(Collectors.toList());

            List<CgoTruckRouteDetail> allRouteDetails = cgoTruckRouteDetailMapper.selectCgoTruckRouteDetailByOrderIds(truckOrderIds);
            List<CgoTruckCargoDetail> allCargoDetails = cgoTruckCargoDetailMapper.selectCgoTruckCargoDetailByOrderIds(truckOrderIds);
            List<CgoTruckContainerDetail> allContainerDetails = cgoTruckContainerDetailMapper.selectCgoTruckContainerDetailByOrderIds(truckOrderIds);
            List<CgoTruckOrderRequirement> allRequirements = cgoTruckOrderRequirementMapper.selectCgoTruckOrderRequirementByOrderIds(truckOrderIds);
            List<CgoTruckExtraPrice> allExtraPrices = cgoTruckExtraPriceService.selectCgoTruckExtraPriceByOrderIds(truckOrderIds);

            // 将查询结果按orderId分组，使用Map提高查找效率
            Map<String, CgoTruckPriceDetail> priceDetailMap = new HashMap<>();
            if (allPriceDetails != null) {
                for (CgoTruckPriceDetail priceDetail : allPriceDetails) {
                    priceDetailMap.put(priceDetail.getTruckOrderId(), priceDetail);
                }
            }

            Map<String, List<CgoTruckRouteDetail>> routeDetailMap = new HashMap<>();
            if (allRouteDetails != null) {
                for (CgoTruckRouteDetail routeDetail : allRouteDetails) {
                    routeDetailMap.computeIfAbsent(routeDetail.getTruckOrderId(), k -> new ArrayList<>()).add(routeDetail);
                }
            }

            Map<String, List<CgoTruckCargoDetail>> cargoDetailMap = new HashMap<>();
            if (allCargoDetails != null) {
                for (CgoTruckCargoDetail cargoDetail : allCargoDetails) {
                    cargoDetailMap.computeIfAbsent(cargoDetail.getTruckOrderId(), k -> new ArrayList<>()).add(cargoDetail);
                }
            }

            Map<String, List<CgoTruckContainerDetail>> containerDetailMap = new HashMap<>();
            if (allContainerDetails != null) {
                for (CgoTruckContainerDetail containerDetail : allContainerDetails) {
                    containerDetailMap.computeIfAbsent(containerDetail.getTruckOrderId(), k -> new ArrayList<>()).add(containerDetail);
                }
            }

            Map<String, List<CgoTruckOrderRequirement>> requirementMap = new HashMap<>();
            if (allRequirements != null) {
                for (CgoTruckOrderRequirement requirement : allRequirements) {
                    requirementMap.computeIfAbsent(requirement.getTruckOrderId(), k -> new ArrayList<>()).add(requirement);
                }
            }

            Map<String, List<CgoTruckExtraPrice>> extraPriceMap = new HashMap<>();
            if (allExtraPrices != null) {
                for (CgoTruckExtraPrice extraPrice : allExtraPrices) {
                    extraPriceMap.computeIfAbsent(extraPrice.getTruckOrderId(), k -> new ArrayList<>()).add(extraPrice);
                }
            }

            // 将关联数据填充到对应的订单对象中
            for (CgoTruckOrderInfo orderInfo : list) {
                String truckOrderId = orderInfo.getTruckOrderId();
                if (truckOrderId != null && !truckOrderId.isEmpty()) {
                    orderInfo.setPriceDetail(priceDetailMap.get(truckOrderId));
                    orderInfo.setRouteDetails(routeDetailMap.getOrDefault(truckOrderId, new ArrayList<>()));
                    orderInfo.setCargoDetails(cargoDetailMap.getOrDefault(truckOrderId, new ArrayList<>()));
                    orderInfo.setContainerDetails(containerDetailMap.getOrDefault(truckOrderId, new ArrayList<>()));
                    orderInfo.setRequirements(requirementMap.getOrDefault(truckOrderId, new ArrayList<>()));
                    orderInfo.setExtraFees(extraPriceMap.getOrDefault(truckOrderId, new ArrayList<>()));
                }
            }

        }

        return list;
    }

    /**
     * 新增集卡订单信息
     *
     * @param cgoTruckOrderInfo 集卡订单信息
     * @return 结果
     */
    @Override
    public int insertCgoTruckOrderInfo(CgoTruckOrderInfo cgoTruckOrderInfo)
    {
        cgoTruckOrderInfo.setCreateTime(DateUtils.getNowDate());
        cgoTruckOrderInfo.setUpdateTime(DateUtils.getNowDate());
        return cgoTruckOrderInfoMapper.insertCgoTruckOrderInfo(cgoTruckOrderInfo);
    }

    /**
     * 修改集卡订单信息
     *
     * @param cgoTruckOrderInfo 集卡订单信息
     * @return 结果
     */
    @Override
    public int updateCgoTruckOrderInfo(CgoTruckOrderInfo cgoTruckOrderInfo)
    {
        cgoTruckOrderInfo.setUpdateTime(DateUtils.getNowDate());
        return cgoTruckOrderInfoMapper.updateCgoTruckOrderInfo(cgoTruckOrderInfo);
    }

    /**
     * 批量删除集卡订单信息
     *
     * @param ids 需要删除的集卡订单信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckOrderInfoByIds(Long[] ids)
    {
        return cgoTruckOrderInfoMapper.deleteCgoTruckOrderInfoByIds(ids);
    }

    /**
     * 删除集卡订单信息信息
     *
     * @param id 集卡订单信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckOrderInfoById(Long id)
    {
        return cgoTruckOrderInfoMapper.deleteCgoTruckOrderInfoById(id);
    }

    /**
     * 根据订单号查询集卡订单信息（包含所有关联表信息）
     *
     * @param truckOrderId 订单号
     * @return 集卡订单信息
     */
    @Override
    public CgoTruckOrderInfo selectCgoTruckOrderInfoByOrderId(String truckOrderId)
    {
        // 查询主订单信息
        CgoTruckOrderInfo orderInfo = cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoByOrderId(truckOrderId);

        if (orderInfo != null) {
            // 查询价格详情
            CgoTruckPriceDetail priceDetail = cgoTruckPriceDetailMapper.selectCgoTruckPriceDetailByOrderId(truckOrderId);
            orderInfo.setPriceDetail(priceDetail);

            // 查询路线详情
            CgoTruckRouteDetail routeDetail = cgoTruckRouteDetailMapper.selectCgoTruckRouteDetailByOrderId(truckOrderId);
            if (routeDetail != null) {
                List<CgoTruckRouteDetail> routeDetails = new ArrayList<>();
                routeDetails.add(routeDetail);
                orderInfo.setRouteDetails(routeDetails);
            }

            // 查询货物详情
            CgoTruckCargoDetail cargoDetail = cgoTruckCargoDetailMapper.selectCgoTruckCargoDetailByOrderId(truckOrderId);
            if (cargoDetail != null) {
                List<CgoTruckCargoDetail> cargoDetails = new ArrayList<>();
                cargoDetails.add(cargoDetail);
                orderInfo.setCargoDetails(cargoDetails);
            }

            // 查询集装箱详情
            CgoTruckContainerDetail containerDetail = cgoTruckContainerDetailMapper.selectCgoTruckContainerDetailByOrderId(truckOrderId);
            if (containerDetail != null) {
                List<CgoTruckContainerDetail> containerDetails = new ArrayList<>();
                containerDetails.add(containerDetail);
                orderInfo.setContainerDetails(containerDetails);
            }

            // 查询额外费用列表
            List<CgoTruckExtraPrice> extraPrices = cgoTruckExtraPriceService.selectCgoTruckExtraPriceByOrderId(truckOrderId);
            orderInfo.setExtraFees(extraPrices);

            // 查询客户额外需求列表
            List<CgoTruckOrderRequirement> requirements = cgoTruckOrderRequirementMapper.selectCgoTruckOrderRequirementByOrderId(truckOrderId);
            orderInfo.setRequirements(requirements);
        }

        return orderInfo;
    }

    /**
     * 根据客户邮箱查询集卡订单信息列表
     *
     * @param customerEmail 客户邮箱
     * @return 集卡订单信息集合
     */
    @Override
    public List<CgoTruckOrderInfo> selectCgoTruckOrderInfoByCustomerEmail(String customerEmail)
    {
        return cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoByCustomerEmail(customerEmail);
    }

    /**
     * 集卡询价
     *
     * @param request 询价请求
     * @return 询价响应
     */
    @Override
    public TruckQuotationResponse quotation(TruckQuotationRequest request)
    {
        TruckQuotationResponse response = new TruckQuotationResponse();
        response.setSuccess(false);

        try {
            // 从token中解析用户信息
            String userName = SecurityUtils.getUsername();
            if (userName == null || userName.isEmpty()) {
                response.setErrorMessage("用户未登录");
                return response;
            }

            // 生成询价ID
            String quotationId = orderNumberService.generateUniqueId("QUOTE");
            response.setQuotationId(quotationId);
            response.setOrderStatus("已询价");

            // 计算价格
            TruckQuotationResponse priceResult = calculatePrice(request);
            if (priceResult.getSuccess()) {
                response.setTotalPrice(priceResult.getTotalPrice());
                response.setRoutePrice(priceResult.getRoutePrice());
                response.setExtraPrice(priceResult.getExtraPrice());
                response.setDistance(priceResult.getDistance());
                response.setActualDistance(priceResult.getActualDistance());
                response.setCostCoefficient(priceResult.getCostCoefficient());
                response.setProfitCoefficient(priceResult.getProfitCoefficient());
                response.setKmCoefficient(priceResult.getKmCoefficient());
                response.setFixedFee(priceResult.getFixedFee());
                response.setSuccess(true);
            } else {
                response.setErrorMessage(priceResult.getErrorMessage());
            }
        } catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }catch (Exception e) {
            response.setErrorMessage("询价计算失败：" + e.getMessage());
        }

        return response;
    }

    /**
     * 集卡下单
     *
     * @param request 下单请求
     * @return 下单响应
     */
    @Override
    @Transactional
    public TruckQuotationResponse createOrder(TruckQuotationRequest request)
    {
        TruckQuotationResponse response = new TruckQuotationResponse();
        response.setSuccess(false);

        try {
            // 获取当前用户信息
            SysUser currentUser = SecurityUtils.getLoginUser().getUser();
            if (currentUser == null) {
                response.setErrorMessage("用户未登录");
                return response;
            }

            // 从token中解析用户信息
            String userName = SecurityUtils.getUsername();
            if (userName == null || userName.isEmpty()) {
                userName = currentUser.getUserName();
            }

            // 根据userName查询用户信息
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByUserName(userName);
            CgoCompanyInfo companyInfo = null;
            String companyName = "";
            String customerEmail = "";
            String customerName = "";
            Long customerId;

            if (userInfo != null) {
                // 企业用户下单
                customerEmail = userInfo.getEmail();
                customerName = userInfo.getName();
                customerId = userInfo.getId();

                // 根据companyId查询企业信息
                if (userInfo.getCompanyId() != null) {
                    companyInfo = cgoCompanyInfoService.selectCgoCompanyInfoById(userInfo.getCompanyId());
                    if (companyInfo != null) {
                        companyName = companyInfo.getCompanyName() != null ? companyInfo.getCompanyName() : "";
                    }
                }
            } else {
                // 管理员下单，从sys_user表获取信息
                SysUser sysUser = sysUserService.selectUserByUserName(userName);
                if (sysUser == null) {
                    response.setErrorMessage("用户信息不存在");
                    return response;
                }

                customerEmail = sysUser.getEmail();
                customerName = sysUser.getNickName() != null ? sysUser.getNickName() : sysUser.getUserName();
                companyName = "beeker管理员"; // 管理员下单时，企业名称设为系统管理员
                customerId = sysUser.getUserId();
            }

            // 生成订单号
            String orderId = orderNumberService.generateTruckOrderNumber();
            String orderStatus = request.getOperationType() == 1 ? "待确认" : "已询价";
            response.setOrderId(orderId);
            response.setOrderStatus(orderStatus);

            // 计算价格
            TruckQuotationResponse priceResult = calculatePrice(request);
            if (!priceResult.getSuccess()) {
                response.setErrorMessage(priceResult.getErrorMessage());
                return response;
            }

            // 保存订单信息
            CgoTruckOrderInfo orderInfo = new CgoTruckOrderInfo();
            orderInfo.setTruckOrderId(orderId);
            orderInfo.setCustomerId(customerId);
            orderInfo.setCustomerEmail(customerEmail); // 客户邮箱
            orderInfo.setCustomerName(customerName); // 客户姓名
            orderInfo.setCustomerCompany(companyName); // 客户企业
            orderInfo.setTransportType(request.getTransportType());
            orderInfo.setIsMultiple(request.getIsMultiple());
            orderInfo.setTruckOrderStatus(orderStatus);
            orderInfo.setCreator(userName); // 设置创建人为token中解析出的userName
            orderInfo.setIsDeleted(0L);

            // 保存路线信息
            CgoTruckRouteDetail routeDetail = createRouteDetail(request, orderId);
            cgoTruckRouteDetailMapper.insertCgoTruckRouteDetail(routeDetail);

            // 保存货物信息
            CgoTruckCargoDetail cargoDetail = createCargoDetail(request, orderId);
            cgoTruckCargoDetailMapper.insertCgoTruckCargoDetail(cargoDetail);

            // 保存集装箱信息
            CgoTruckContainerDetail containerDetail = createContainerDetail(request, orderId);
            cgoTruckContainerDetailMapper.insertCgoTruckContainerDetail(containerDetail);

            // 保存价格信息
            CgoTruckPriceDetail priceDetail = createPriceDetail(orderId, priceResult, request, companyInfo);
            cgoTruckPriceDetailMapper.insertCgoTruckPriceDetail(priceDetail);

            // 保存订单
            cgoTruckOrderInfoMapper.insertCgoTruckOrderInfo(orderInfo);

            // 订单保存成功后，删除Redis中的公里系数缓存
            try {
                TruckQuotationRequest.RouteInfo routeInfo = request.getRouteInfo();
                if (routeInfo != null) {
                    String pickUpLoc = routeInfo.getPickUpLocation() != null ? routeInfo.getPickUpLocation() : "";
                    String loadLoc = routeInfo.getLoadLocation() != null ? routeInfo.getLoadLocation() : "";
                    String deliveryLoc = routeInfo.getDeliveryLocation() != null ? routeInfo.getDeliveryLocation() : "";
                    String dropLoc = routeInfo.getDropLocation() != null ? routeInfo.getDropLocation() : "";
                    Long userId = currentUser.getUserId();
                    String redisKey = "truck_km_coefficient:" + pickUpLoc + ":" + loadLoc + ":" + deliveryLoc + ":" + dropLoc + ":" + userId;
                    redisCache.deleteObject(redisKey);
                    logger.info("删除集卡公里系数Redis缓存成功，redisKey: {}", redisKey);
                }
            } catch (Exception e) {
                logger.error("删除集卡公里系数Redis缓存失败", e);
                // 不影响主流程，继续执行
            }

            // 保存客户额外需求列表
            if (request.getRequirements() != null && !request.getRequirements().isEmpty()) {
                List<CgoTruckOrderRequirement> requirementList = new ArrayList<>();
                for (String requirementName : request.getRequirements()) {
                    if (requirementName != null && !requirementName.trim().isEmpty()) {
                        CgoTruckOrderRequirement requirement = new CgoTruckOrderRequirement();
                        requirement.setTruckOrderId(orderId);
                        requirement.setRequirementName(requirementName.trim());
                        requirement.setIsDeleted(0);
                        requirementList.add(requirement);
                    }
                }
                if (!requirementList.isEmpty()) {
                    cgoTruckOrderRequirementMapper.batchInsertCgoTruckOrderRequirement(requirementList);
                }
            }

            // 获取当前用户类型
            String operatorType = getOperatorType(userName);
            Long operatorId = getOperatorId(userName);

            // 记录下单操作到操作记录表
            try {
//                String operatorType = SecurityUtils.getLoginUser().getUserType();
                cgoTruckOrderRecordService.recordOrderOperation(
                    orderId,                    // 订单ID
                    operatorId,                 // 操作人ID
                    operatorType,               // 操作人类型
                    "truck_order_status",       // 操作字段
                    null,                       // 操作前状态（新订单，操作前状态为null）
                    orderStatus,                   // 操作后状态
                    "用户下单操作"              // 操作备注
                );
            } catch (Exception e) {
                logger.error("记录下单操作失败", e);
                // 不影响主流程，继续执行
            }

            // 设置响应信息
            response.setTotalPrice(priceResult.getTotalPrice());
            response.setRoutePrice(priceResult.getRoutePrice());
            response.setExtraPrice(priceResult.getExtraPrice());
            response.setDistance(priceResult.getDistance());
            response.setActualDistance(priceResult.getActualDistance());
            response.setSuccess(true);

            if(request.getOperationType() == 0){//询价
                // 发送通知给所有管理员
                try {
                    String title = "新集卡询价通知";
                    String content = String.format("有新的集卡询价需要处理：\n订单号：  \t%s\n询价时间：\t%s",
                            orderId, DateUtils.getChineseFormatNow());
                    sysNotifyService.sendNotifyToAdmins(title, content, "order");
                    logger.info("集卡订单通知发送成功，订单号：{}", orderId);
                } catch (Exception e) {
                    logger.error("发送集卡订单通知失败，订单号：{}", orderId, e);
                }
            }else if(request.getOperationType() == 1){//订单
                // 发送通知给所有管理员
                try {
                    String title = "新集卡订单通知";
                    String content = String.format("有新的集卡订单需要处理：\n订单号：  \t%s\n下单时间：\t%s",
                            orderId, DateUtils.getChineseFormatNow());
                    sysNotifyService.sendNotifyToAdmins(title, content, "order");
                    logger.info("集卡订单通知发送成功，订单号：{}", orderId);
                } catch (Exception e) {
                    logger.error("发送集卡订单通知失败，订单号：{}", orderId, e);
                }
            }

        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        } catch (Exception e) {
            response.setErrorMessage("配置缺失无法计算价格，请联系管理员");
        }

        return response;
    }

    /**
     * 更新订单状态
     *
     * @param truckOrderId 订单号
     * @param status 新状态
     * @param statusInfo 状态备注信息
     * @return 结果
     */
    @Override
    public int updateOrderStatus(String truckOrderId, String status, String statusInfo)
    {
        try {
            // 获取当前订单信息
            CgoTruckOrderInfo orderInfo = cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoByOrderId(truckOrderId);
            if (orderInfo == null) {
                return 0;
            }

            String oldStatus = orderInfo.getTruckOrderStatus();

            // 验证状态流转是否允许
            String roleKey = getCurrentUserRoleKey();
            if (!isStatusFlowAllowed(oldStatus, status, roleKey)) {
                logger.error("状态流转不允许：当前状态={}，目标状态={}，用户角色={}，订单号={}",
                    oldStatus, status, roleKey, truckOrderId);
                return -1; // 返回-1表示状态流转不允许
            }

            Long sysNotifyId = 1L;
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoById(orderInfo.getCustomerId());
            if(userInfo != null){
                sysNotifyId = sysUserMapper.selectUserByUserName(userInfo.getEmail()).getUserId();
            }else{
                sysNotifyId = orderInfo.getCustomerId();
            }

            Long currentId = 1L;

            //判断当前用户是否为企业用户，企业用户使用企业用户表id，否则使用用户表id
            if(isCompany(SecurityUtils.getLoginUser().getUser())){
                currentId = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByEmail(SecurityUtils.getUsername()).getId();
            }else{
                currentId = SecurityUtils.getUserId();
            }

            //如果订单创建者不是当前用户，则不允许修改状态为待确认
            if(!orderInfo.getCustomerId().equals(currentId) && status.equals("待确认")){
                logger.error("状态流转不允许：当前状态={}，目标状态={}，用户角色={}，订单号={}",
                        oldStatus, status, roleKey, truckOrderId);
                return -1; // 返回-1表示状态流转不允许
            }

            //如果订单创建时间超过一个月，则不允许修改状态为待确认，即不允许下单
            if(status.equals("待确认")){
                Calendar calendar = Calendar.getInstance();
                calendar.add(Calendar.MONTH, -1);
                if (orderInfo.getCreateTime().before(calendar.getTime())) {
                    logger.error("订单询价时间已超一个月");
                    return -2;
                }
            }

            // 更新订单状态
            int result = cgoTruckOrderInfoMapper.updateOrderStatus(truckOrderId, status, statusInfo);

            if (result > 0) {
                // 记录操作到订单操作记录表
                Long userId = SecurityUtils.getUserId();

                cgoTruckOrderRecordService.recordOrderOperation(
                    truckOrderId,
                    userId,
                    SecurityUtils.getLoginUser().getUserType(),
                    "更新订单状态",
                    "原状态：" + oldStatus,
                    "新状态：" + status + (statusInfo != null ? "，备注：" + statusInfo : ""),
                    statusInfo
                );

                if(status.equals("待确认")){
                    try {
                        String title = "新集卡订单通知";
                        String content = String.format("有新的集卡订单需要处理：\n订单号：  \t%s\n下单时间：\t%s",
                                truckOrderId, DateUtils.getChineseFormatNow());
                        sysNotifyService.sendNotifyToAdmins(title, content, "order");
                        logger.info("集卡订单通知发送成功，订单号：{}", truckOrderId);
                    } catch (Exception e) {
                        logger.error("发送集卡订单通知失败，订单号：{}", truckOrderId, e);
                    }
                }else{
                    // 发送系统通知给客户
                    try {
                        String title = "订单状态更新通知";
                        String content = String.format("您的集卡订单状态已更新：\n订单号：  \t%s\n新状态：  \t%s%s",
                                truckOrderId, status, statusInfo != null ? "\n备注：     \t" + statusInfo : "");
                        sysNotifyService.sendNotifyToUser(sysNotifyId, title, content, "order");
                        logger.info("集卡订单状态变更通知发送成功，订单号：{}，客户ID：{}", truckOrderId, orderInfo.getCustomerId());
                    } catch (Exception e) {
                        logger.error("发送集卡订单状态变更通知失败，订单号：{}", truckOrderId, e);
                    }
                }
            }

            return result;
        } catch (Exception e) {
            logger.error("更新订单状态失败", e);
            return 0;
        }
    }

    /**
     * 取消订单
     *
     * @param truckOrderId 订单号
     * @param reason 取消原因
     * @return 结果
     */
    @Override
    public int cancelOrder(String truckOrderId, String reason)
    {
        try {
            // 获取当前订单信息
            CgoTruckOrderInfo orderInfo = cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoByOrderId(truckOrderId);
            if (orderInfo == null) {
                logger.error("订单不存在：{}", truckOrderId);
                return 0;
            }

            // 获取当前用户信息
            String userName = SecurityUtils.getUsername();
            String operatorType = getOperatorType(userName);
//            String operatorType = SecurityUtils.getLoginUser().getUserType();
            Long operatorId = getOperatorId(userName);

            String currentStatus = orderInfo.getTruckOrderStatus();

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
                    logger.error("企业客户不能取消当前状态的订单：当前状态={}，用户角色={}，订单号={}",
                        currentStatus, roleKey, truckOrderId);
                    return -1; // 返回-1表示状态不允许取消
                }

                // 企业客户取消订单，状态改为"取消中"，需要管理员审核
                int result = cgoTruckOrderInfoMapper.updateOrderStatus(truckOrderId, "取消中", "取消原因：" + reason);

                if (result > 0) {
                    // 记录操作到订单操作记录表
                    cgoTruckOrderRecordService.recordOrderOperation(
                        truckOrderId,
                        operatorId,
                        operatorType,
                        "truck_order_status",
                        currentStatus,
                        "取消中",
                        "用户申请取消订单，原因：" + reason
                    );

                    // 发送系统通知给管理员
                    try {
                        String title = "集卡订单取消申请";
                        String content = String.format("客户申请取消集卡订单：\n订单号：  \t%s\n取消原因：\t%s\n申请时间：\t%s",
                            truckOrderId, reason, DateUtils.getChineseFormatNow());
                        sysNotifyService.sendNotifyToAdmins(title, content, "order");
                        logger.info("集卡订单取消申请通知已发送给管理员，订单号：{}", truckOrderId);
                    } catch (Exception e) {
                        logger.error("发送集卡订单取消申请通知失败，订单号：{}", truckOrderId, e);
                    }
                }

                return 1;
            } else {
                // 验证状态流转是否允许：从当前状态流转到"已取消"
                if (!isStatusFlowAllowed(currentStatus, "已取消", roleKey)) {
                    logger.error("管理员不能取消当前状态的订单：当前状态={}，用户角色={}，订单号={}",
                        currentStatus, roleKey, truckOrderId);
                    return -1; // 返回-1表示状态不允许取消
                }

                // 管理员可以直接取消订单，状态改为"已取消"
                int result = cgoTruckOrderInfoMapper.updateOrderStatus(truckOrderId, "已取消", "管理员取消，原因：" + reason);

                if (result > 0) {
                    // 记录操作到订单操作记录表
                    cgoTruckOrderRecordService.recordOrderOperation(
                        truckOrderId,
                        operatorId,
                        operatorType,
                        "truck_order_status",
                        currentStatus,
                        "已取消",
                        "管理员取消订单，原因：" + reason
                    );

                    // 发送系统通知和邮件通知给客户
                    try {
                        String title = "集卡订单已取消";
                        String content = String.format("您的集卡订单已被管理员取消：\n订单号：  \t%s\n取消原因：\t%s\n取消时间：\t%s",
                            truckOrderId, reason, DateUtils.getChineseFormatNow());
                        sysNotifyService.sendNotifyToUser(sysNotifyId, title, content, "order");
                        logger.info("集卡订单取消通知已发送给客户，订单号：{}，客户ID：{}", truckOrderId, orderInfo.getCustomerId());
                    } catch (Exception e) {
                        logger.error("发送集卡订单取消通知失败，订单号：{}", truckOrderId, e);
                    }

//                    //邮件通知
//                    try {
//                        notificationService.sendOrderStatusChangeNotification(
//                            orderInfo.getCustomerEmail(),
//                            truckOrderId,
//                            "订单已取消",
//                            "管理员取消订单，原因：" + reason
//                        );
//                    } catch (Exception e) {
//                        logger.error("发送集卡订单取消邮件通知失败，订单号：{}", truckOrderId, e);
//                    }
                }

                return 2;
            }
        } catch (Exception e) {
            logger.error("取消订单失败", e);
            return 0;
        }
    }

    /**
     * 审核取消订单
     *
     * @param truckOrderId 订单号
     * @param approved 是否通过审核
     * @param reason 审核原因
     * @return 结果
     */
    @Override
    public int reviewCancelOrder(String truckOrderId, boolean approved, String reason)
    {
        try {
            // 获取当前订单信息
            CgoTruckOrderInfo orderInfo = cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoByOrderId(truckOrderId);
            if (orderInfo == null) {
                logger.error("订单不存在：{}", truckOrderId);
                return 0;
            }

            // 检查订单状态是否为"取消中"
            if (!"取消中".equals(orderInfo.getTruckOrderStatus())) {
                logger.error("订单状态不是取消中，无法审核：{}", orderInfo.getTruckOrderStatus());
                return -1; // 返回-1表示状态不允许审核
            }

            // 获取当前用户信息
            String userName = SecurityUtils.getUsername();
            String operatorType = getOperatorType(userName);
//            String operatorType = SecurityUtils.getLoginUser().getUserType();
            Long operatorId = getOperatorId(userName);

            // 只有管理员可以审核取消订单
            if (!"admin".equals(operatorType)) {
                logger.error("只有管理员可以审核取消订单");
                return -2; // 返回-2表示权限不足
            }

            int result;
            String newStatus;
            String operationRemark;
            String emailStatus;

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
//                    logger.error("状态流转不允许：当前状态=取消中，目标状态=已取消，用户角色={}，订单号={}",
//                        roleKey, truckOrderId);
//                    return -1; // 返回-1表示状态流转不允许
//                }

                // 审核通过，订单状态改为"已取消"
                newStatus = "已取消";
                emailStatus = "订单已取消";
                operationRemark = "管理员审核通过取消申请，原因：" + reason;
                result = cgoTruckOrderInfoMapper.updateOrderStatus(truckOrderId, newStatus, operationRemark);

                if (result > 0) {
                    // 发送系统通知和邮件通知给客户
                    try {
                        String title = "集卡订单取消申请已通过";
                        String content = String.format("您的集卡订单取消申请已通过审核：\n订单号：  \t%s\n审核结果：\t已取消\n审核原因：\t%s\n审核时间：\t%s",
                            truckOrderId, reason, DateUtils.getChineseFormatNow());
                        sysNotifyService.sendNotifyToUser(sysNotifyId, title, content, "order");
                        logger.info("集卡订单取消审核通过通知已发送给客户，订单号：{}，客户ID：{}", truckOrderId, orderInfo.getCustomerId());
                    } catch (Exception e) {
                        logger.error("发送集卡订单取消审核通过通知失败，订单号：{}", truckOrderId, e);
                    }

                    //邮件通知
//                    try {
//                        notificationService.sendOrderStatusChangeNotification(
//                            orderInfo.getCustomerEmail(),
//                            truckOrderId,
//                            emailStatus,
//                            operationRemark
//                        );
//                    } catch (Exception e) {
//                        logger.error("发送集卡订单取消审核通过邮件通知失败，订单号：{}", truckOrderId, e);
//                    }
                }
            } else {
                // 审核不通过，订单状态恢复到之前的状态
                CgoTruckOrderRecord cgoTruckOrderRecord = cgoTruckOrderRecordService.selectLatestByOrderIdAndAfterOperate(truckOrderId, "取消中");
                newStatus = cgoTruckOrderRecord.getBeforeOperate();
                emailStatus = "订单取消失败";
                operationRemark = "管理员审核不通过取消申请，原因：" + reason;
                result = cgoTruckOrderInfoMapper.updateOrderStatus(truckOrderId, newStatus, operationRemark);

                if (result > 0) {
                    // 发送系统通知和邮件通知给客户
                    try {
                        String title = "集卡订单取消申请未通过";
                        String content = String.format("您的集卡订单取消申请未通过审核：\n订单号：  \t%s\n审核结果：\t未通过\n审核原因：\t%s\n审核时间：\t%s",
                            truckOrderId, reason, DateUtils.getChineseFormatNow());
                        sysNotifyService.sendNotifyToUser(sysNotifyId, title, content, "order");
                        logger.info("集卡订单取消审核不通过通知已发送给客户，订单号：{}，客户ID：{}", truckOrderId, orderInfo.getCustomerId());
                    } catch (Exception e) {
                        logger.error("发送集卡订单取消审核不通过通知失败，订单号：{}", truckOrderId, e);
                    }

                    //邮件通知
//                    try {
//                        notificationService.sendOrderStatusChangeNotification(
//                            orderInfo.getCustomerEmail(),
//                            truckOrderId,
//                            emailStatus,
//                            operationRemark
//                        );
//                    } catch (Exception e) {
//                        logger.error("发送集卡订单取消审核不通过邮件通知失败，订单号：{}", truckOrderId, e);
//                    }
                }
            }

            if (result > 0) {
                // 记录操作到订单操作记录表
                cgoTruckOrderRecordService.recordOrderOperation(
                    truckOrderId,
                    operatorId,
                    operatorType,
                    "truck_order_status",
                    "取消中",
                    newStatus,
                    operationRemark
                );
            }

            return result;
        } catch (Exception e) {
            logger.error("审核取消订单失败", e);
            return 0;
        }
    }

    /**
     * 计算价格
     */
    private TruckQuotationResponse calculatePrice(TruckQuotationRequest request)
    {
        TruckQuotationResponse response = new TruckQuotationResponse();
        response.setSuccess(false);

        try {
            // 1. 获取地址的经纬度信息
            TruckQuotationRequest.RouteInfo routeInfo = request.getRouteInfo();

            if (routeInfo == null) {
                logger.error("配置缺失无法计算价格，请联系管理员");
                throw new IllegalArgumentException("路线信息为空");
            }

//            if(routeInfo.getPickUpLocation().equals(routeInfo.getDeliveryLocation())){
//                logger.error("提箱地点和送货地点相同");
//                throw new IllegalArgumentException("提箱地点和送货地点不能相同");
//            }

            // 获取提箱地址经纬度
            CgoEuropePostcodes pickUpLocation = getLocationCoordinates(routeInfo.getPickUpLocation(), routeInfo.getPickUpPostalCode());
            if (pickUpLocation == null) {
                logger.error("地址经纬度缺失" + routeInfo.getPickUpLocation());
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 获取送货地址经纬度
            CgoEuropePostcodes deliveryLocation = getLocationCoordinates(routeInfo.getDeliveryLocation(), routeInfo.getDeliveryPostalCode());
            if (deliveryLocation == null) {
                logger.error("地址经纬度缺失" + routeInfo.getDeliveryLocation());
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 获取还箱地址经纬度
            CgoEuropePostcodes dropLocation = getLocationCoordinates(routeInfo.getDropLocation(), routeInfo.getDropPostalCode());
            if (dropLocation == null) {
                logger.error("地址经纬度缺失" + routeInfo.getDropLocation());
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 2. 计算距离
            Double totalDistance = calculateTotalDistance(pickUpLocation, deliveryLocation, dropLocation, routeInfo);
            if (totalDistance == null) {
                logger.error("距离计算失败");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 3. 生成Redis Key：PickUpLocation + LoadLocation + DeliveryLocation + DropLocation + userId
            String pickUpLoc = routeInfo.getPickUpLocation() != null ? routeInfo.getPickUpLocation() : "";
            String loadLoc = routeInfo.getLoadLocation() != null ? routeInfo.getLoadLocation() : "";
            String deliveryLoc = routeInfo.getDeliveryLocation() != null ? routeInfo.getDeliveryLocation() : "";
            String dropLoc = routeInfo.getDropLocation() != null ? routeInfo.getDropLocation() : "";
            Long userId = SecurityUtils.getUserId();
            String redisKey = "truck_km_coefficient:" + pickUpLoc + ":" + loadLoc + ":" + deliveryLoc + ":" + dropLoc + ":" + userId;

            // 3. 计算实际行驶距离（使用Redis缓存的公里系数）
            BigDecimal kmCoefficient = coefficientService.getKmCoefficient(redisKey);
            Double actualDistance = totalDistance * kmCoefficient.doubleValue();

            // 4. 获取成本系数（基于提箱地址的国家代码）
            String pickUpCountryCode = getCountryCodeByLocation(pickUpLocation);
            BigDecimal costCoefficient = truckPriceCalculationService.getCostCoefficient(pickUpCountryCode);
            if(costCoefficient == null){
                logger.error("成本系数缺失" + pickUpCountryCode);
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 5. 获取利润系数（基于当前用户的企业等级）
            BigDecimal profitCoefficient = truckPriceCalculationService.getCustomerLevelCoefficient();
            if(profitCoefficient == null){
                logger.error("利润系数缺失");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 获取提柜国家的固定费用
            BigDecimal pickUpFixedFee = truckPriceCalculationService.getFixedFee(pickUpCountryCode);
            if(pickUpFixedFee == null){
                logger.error("提柜国家固定费用缺失" + pickUpCountryCode);
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 获取还柜国家的固定费用
            String dropCountryCode = getCountryCodeByLocation(dropLocation);
            BigDecimal dropFixedFee = truckPriceCalculationService.getFixedFee(dropCountryCode);
            if(dropFixedFee == null){
                logger.error("还柜国家固定费用缺失" + dropCountryCode);
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 6. 计算固定费用（根据提柜和还柜的国家分别计算场站费用）
            BigDecimal fixedFee = pickUpFixedFee.add(dropFixedFee);

            // 7. 经停点费用由管理员人工审核，不再自动计算
            BigDecimal extraPrice = BigDecimal.ZERO;

            // 8. 计算路程费用 = 实际行驶距离 * 成本系数 + 固定费用
            BigDecimal routePrice = new BigDecimal(actualDistance.toString())
                    .multiply(costCoefficient)
                    .add(fixedFee != null ? fixedFee : BigDecimal.ZERO);

            // 9. 计算总价格 = 路程费用 + 额外路程费用
            BigDecimal totalPrice = routePrice.add(extraPrice != null ? extraPrice : BigDecimal.ZERO);

            // 10. 检查起步价逻辑：如果总价小于起步价，则按起步价计算
            BigDecimal startPrice = truckPriceCalculationService.getStartPrice(pickUpCountryCode);
            if (startPrice != null && startPrice.compareTo(BigDecimal.ZERO) > 0 && totalPrice.compareTo(startPrice) < 0) {
                totalPrice = startPrice;
            }

            //11. 计算客户权级利润系数
            totalPrice = totalPrice.multiply(profitCoefficient);

            // 设置响应信息
            response.setTotalPrice(totalPrice);
            response.setRoutePrice(routePrice);
            response.setExtraPrice(extraPrice);
            response.setDistance(totalDistance);
            response.setActualDistance(actualDistance);
            response.setCostCoefficient(costCoefficient);
            response.setStartPrice(startPrice);
            response.setProfitCoefficient(profitCoefficient);
            response.setKmCoefficient(kmCoefficient);
            response.setPickPrice(pickUpFixedFee);
            response.setDropPrice(dropFixedFee);
            response.setFixedFee(fixedFee);
            response.setSuccess(true);

        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        } catch (Exception e) {
            response.setErrorMessage("价格计算失败：" + e.getMessage());
        }

        return response;
    }

    /**
     * 获取地址的经纬度信息
     * 支持格式：邮编 城市名 国家简写，例如：47953 Duisburg DE
     */
    private CgoEuropePostcodes getLocationCoordinates(String location, String postalCode)
    {
        // 如果location包含完整的地址信息（邮编 城市名 国家简写格式）
        if (location != null && !location.isEmpty()) {
            AddressInfo addressInfo = parseAddressFormat(location);
            if (addressInfo != null) {
                // 使用解析出的邮编、城市和国家代码进行精确查询
                CgoEuropePostcodes result = cgoEuropePostcodesMapper.selectCgoEuropePostcodesByPostalCodeAndCityAndCountry(
                    addressInfo.getPostalCode(), addressInfo.getCity(), addressInfo.getCountryCode());
                if (result != null) {
                    return result;
                }
            }
        }

        // 如果location解析失败，尝试使用传入的postalCode参数
        if (postalCode != null && !postalCode.isEmpty()) {
            // 从地址中提取城市名称（简单实现，实际可能需要更复杂的解析）
            String city = extractCityFromLocation(location);
            CgoEuropePostcodes result = cgoEuropePostcodesMapper.selectCgoEuropePostcodesByPostalCodeAndCity(postalCode, city);
            if (result != null) {
                return result;
            }
        }

        // 如果通过邮编查询失败，尝试通过地址模糊查询
        return cgoEuropePostcodesMapper.selectCgoEuropePostcodesByAddress(location);
    }

    /**
     * 解析地址格式：邮编 城市名 国家简写
     * 例如：47953 Duisburg DE
     */
    private AddressInfo parseAddressFormat(String location)
    {
        if (location == null || location.isEmpty()) {
            return null;
        }

        try {
            // 按空格分割地址
            String[] parts = location.trim().split("\\s+");
            if (parts.length >= 3) {
                // 最后一部分是国家代码（通常是2-3个字符）
                String countryCode = parts[parts.length - 1];
                // 第一部分是邮编
                String postalCode = parts[0];
                // 中间部分是城市名
                StringBuilder cityBuilder = new StringBuilder();
                for (int i = 1; i < parts.length - 1; i++) {
                    if (cityBuilder.length() > 0) {
                        cityBuilder.append(" ");
                    }
                    cityBuilder.append(parts[i]);
                }
                String city = cityBuilder.toString();

                return new AddressInfo(postalCode, city, countryCode);
            }
        } catch (Exception e) {
            // 解析失败，返回null
        }

        return null;
    }

    /**
     * 从地址中提取城市名称
     */
    private String extractCityFromLocation(String location)
    {
        if (location == null || location.isEmpty()) {
            return "";
        }

        // 简单的城市名称提取逻辑，实际可能需要更复杂的解析
        // 假设地址格式为 "城市名, 国家名" 或 "城市名 Port, 国家名"
        String[] parts = location.split(",");
        if (parts.length > 0) {
            String cityPart = parts[0].trim();
            // 移除 "Port" 等后缀
            if (cityPart.contains(" Port")) {
                cityPart = cityPart.replace(" Port", "");
            }
            return cityPart;
        }

        return location;
    }

    /**
     * 地址信息内部类
     */
    private static class AddressInfo {
        private String postalCode;
        private String city;
        private String countryCode;

        public AddressInfo(String postalCode, String city, String countryCode) {
            this.postalCode = postalCode;
            this.city = city;
            this.countryCode = countryCode;
        }

        public String getPostalCode() { return postalCode; }
        public String getCity() { return city; }
        public String getCountryCode() { return countryCode; }
    }

    /**
     * 计算总距离
     * 使用Directions API计算路线距离
     * 3.1 如果没有经停点：提箱-送货-还箱的总距离
     * 3.2 如果有经停点：提箱-经停点-送货-还箱的总距离
     */
    private Double calculateTotalDistance(CgoEuropePostcodes pickUpLocation,
                                        CgoEuropePostcodes deliveryLocation,
                                        CgoEuropePostcodes dropLocation,
                                        TruckQuotationRequest.RouteInfo routeInfo)
    {
        try {
            // 构建路线点列表
            List<IGoogleMapsService.RoutePoint> waypoints = new ArrayList<>();

            // 添加起点（提箱地址）
            waypoints.add(new IGoogleMapsService.RoutePoint(
                pickUpLocation.getLatitude(),
                pickUpLocation.getLongitude(),
                pickUpLocation.getCity()
            ));

            // 检查是否有经停点
            boolean hasLoadLocation = routeInfo.getLoadLocation() != null && !routeInfo.getLoadLocation().isEmpty();

            if (hasLoadLocation) {
                // 3.2 有经停点的情况：提箱-经停点-送货-还箱
                CgoEuropePostcodes loadLocation = getLocationCoordinates(routeInfo.getLoadLocation(), routeInfo.getLoadPostalCode());
                if (loadLocation == null) {
                    // 如果经停点地址无法解析，按无经停点处理
                    return calculateDistanceWithoutLoadLocation(pickUpLocation, deliveryLocation, dropLocation);
                }

                // 添加经停点
                waypoints.add(new IGoogleMapsService.RoutePoint(
                    loadLocation.getLatitude(),
                    loadLocation.getLongitude(),
                    loadLocation.getCity()
                ));
            }

            // 添加送货地址
            waypoints.add(new IGoogleMapsService.RoutePoint(
                deliveryLocation.getLatitude(),
                deliveryLocation.getLongitude(),
                deliveryLocation.getCity()
            ));

            // 添加终点（还箱地址）
            waypoints.add(new IGoogleMapsService.RoutePoint(
                dropLocation.getLatitude(),
                dropLocation.getLongitude(),
                dropLocation.getCity()
            ));

            // 使用Directions API计算路线总距离
            return googleMapsService.calculateRouteDistance(waypoints);

        } catch (Exception e) {
            // 如果Directions API调用失败，回退到分段计算
            return calculateDistanceFallback(pickUpLocation, deliveryLocation, dropLocation, routeInfo);
        }
    }

    /**
     * 计算无经停点的距离：提箱-送货-还箱
     */
    private Double calculateDistanceWithoutLoadLocation(CgoEuropePostcodes pickUpLocation,
                                                      CgoEuropePostcodes deliveryLocation,
                                                      CgoEuropePostcodes dropLocation)
    {
        Double totalDistance = 0.0;

        // 提箱到送货的距离
        Double pickUpToDelivery = truckPriceCalculationService.calculateDistance(
            pickUpLocation.getLatitude(), pickUpLocation.getLongitude(),
            deliveryLocation.getLatitude(), deliveryLocation.getLongitude()
        );
        if (pickUpToDelivery == null) {
            return null;
        }
        totalDistance += pickUpToDelivery;

        // 送货到还箱的距离
        Double deliveryToDrop = truckPriceCalculationService.calculateDistance(
            deliveryLocation.getLatitude(), deliveryLocation.getLongitude(),
            dropLocation.getLatitude(), dropLocation.getLongitude()
        );
        if (deliveryToDrop == null) {
            return null;
        }
        totalDistance += deliveryToDrop;

        return totalDistance;
    }

    /**
     * 回退距离计算方法（当Directions API失败时使用）
     */
    private Double calculateDistanceFallback(CgoEuropePostcodes pickUpLocation,
                                           CgoEuropePostcodes deliveryLocation,
                                           CgoEuropePostcodes dropLocation,
                                           TruckQuotationRequest.RouteInfo routeInfo)
    {
        try {
            Double totalDistance = 0.0;

            // 检查是否有经停点
            boolean hasLoadLocation = routeInfo.getLoadLocation() != null && !routeInfo.getLoadLocation().isEmpty();

            if (hasLoadLocation) {
                // 有经停点的情况：提箱-经停点-送货-还箱
                CgoEuropePostcodes loadLocation = getLocationCoordinates(routeInfo.getLoadLocation(), routeInfo.getLoadPostalCode());
                if (loadLocation == null) {
                    // 如果经停点地址无法解析，按无经停点处理
                    return calculateDistanceWithoutLoadLocation(pickUpLocation, deliveryLocation, dropLocation);
                }

                // 提箱到经停点的距离
                Double pickUpToLoad = truckPriceCalculationService.calculateDistance(
                    pickUpLocation.getLatitude(), pickUpLocation.getLongitude(),
                    loadLocation.getLatitude(), loadLocation.getLongitude()
                );
                if (pickUpToLoad == null) {
                    return null;
                }
                totalDistance += pickUpToLoad;

                // 经停点到送货的距离
                Double loadToDelivery = truckPriceCalculationService.calculateDistance(
                    loadLocation.getLatitude(), loadLocation.getLongitude(),
                    deliveryLocation.getLatitude(), deliveryLocation.getLongitude()
                );
                if (loadToDelivery == null) {
                    return null;
                }
                totalDistance += loadToDelivery;

                // 送货到还箱的距离
                Double deliveryToDrop = truckPriceCalculationService.calculateDistance(
                    deliveryLocation.getLatitude(), deliveryLocation.getLongitude(),
                    dropLocation.getLatitude(), dropLocation.getLongitude()
                );
                if (deliveryToDrop == null) {
                    return null;
                }
                totalDistance += deliveryToDrop;

            } else {
                // 没有经停点的情况：提箱-送货-还箱
                totalDistance = calculateDistanceWithoutLoadLocation(pickUpLocation, deliveryLocation, dropLocation);
            }

            return totalDistance;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 根据地址获取国家代码
     */
    private String getCountryCodeByLocation(CgoEuropePostcodes location)
    {
        if (location != null && location.getCountryCode() != null) {
            return location.getCountryCode();
        }
        return null;
    }

    /**
     * 创建路线详情
     */
    private CgoTruckRouteDetail createRouteDetail(TruckQuotationRequest request, String truckOrderId)
    {
        CgoTruckRouteDetail routeDetail = new CgoTruckRouteDetail();
        routeDetail.setTruckOrderId(truckOrderId);

        if (request.getRouteInfo() != null) {
            TruckQuotationRequest.RouteInfo routeInfo = request.getRouteInfo();
            routeDetail.setPickUpLocation(routeInfo.getPickUpLocation());
            routeDetail.setPickUpFrom(routeInfo.getPickUpFrom());
            routeDetail.setPickUpUntil(routeInfo.getPickUpUntil());
            routeDetail.setPickUpReference(routeInfo.getPickUpReference());
            routeDetail.setPickUpRemarks(routeInfo.getPickUpRemarks());
            routeDetail.setDeliveryCustomerName(routeInfo.getDeliveryCustomerName());
            routeDetail.setLoadLocation(routeInfo.getLoadLocation());
            routeDetail.setLoadCustomerName(routeInfo.getLoadCustomerName());
            routeDetail.setLoadFrom(routeInfo.getLoadFrom());
            routeDetail.setLoadUntil(routeInfo.getLoadUntil());
            routeDetail.setLoadReference(routeInfo.getLoadReference());
            routeDetail.setLoadRemarks(routeInfo.getLoadRemarks());
            routeDetail.setDeliveryLocation(routeInfo.getDeliveryLocation());
            routeDetail.setDeliveryFrom(routeInfo.getDeliveryFrom());
            routeDetail.setDeliveryUntil(routeInfo.getDeliveryUntil());
            routeDetail.setDeliveryReference(routeInfo.getDeliveryReference());
            routeDetail.setDeliveryRemarks(routeInfo.getDeliveryRemarks());
            routeDetail.setDropLocation(routeInfo.getDropLocation());
            routeDetail.setDropFrom(routeInfo.getDropFrom());
            routeDetail.setDropUntil(routeInfo.getDropUntil());
            routeDetail.setDropReference(routeInfo.getDropReference());
            routeDetail.setDropRemarks(routeInfo.getDropRemarks());
        }

        routeDetail.setIsDeleted(0L);
        routeDetail.setCreateTime(DateUtils.getNowDate());
        routeDetail.setUpdateTime(DateUtils.getNowDate());

        return routeDetail;
    }

    /**
     * 创建货物详情
     */
    private CgoTruckCargoDetail createCargoDetail(TruckQuotationRequest request, String truckOrderId)
    {
        CgoTruckCargoDetail cargoDetail = new CgoTruckCargoDetail();
        cargoDetail.setTruckOrderId(truckOrderId);

        if (request.getCargoInfo() != null) {
            TruckQuotationRequest.CargoInfo cargoInfo = request.getCargoInfo();
            cargoDetail.setCargoGrossWeight(cargoInfo.getCargoGrossWeight().doubleValue());
            cargoDetail.setIsAdr(cargoInfo.getIsAdr());
            cargoDetail.setUnCode(cargoInfo.getUnCode());
            cargoDetail.setDescription(cargoInfo.getDescription());
            cargoDetail.setAddtionalInformation(cargoInfo.getAdditionalInformation());
        }

        cargoDetail.setIsDeleted(0L);
        cargoDetail.setCreateTime(DateUtils.getNowDate());
        cargoDetail.setUpdateTime(DateUtils.getNowDate());

        return cargoDetail;
    }

    /**
     * 创建集装箱详情
     */
    private CgoTruckContainerDetail createContainerDetail(TruckQuotationRequest request, String truckOrderId)
    {
        CgoTruckContainerDetail containerDetail = new CgoTruckContainerDetail();
        containerDetail.setTruckOrderId(truckOrderId);

        if (request.getContainerInfo() != null) {
            TruckQuotationRequest.ContainerInfo containerInfo = request.getContainerInfo();
            containerDetail.setGroupName(containerInfo.getGroupName());
            containerDetail.setContainerCount(containerInfo.getContainerCount());
            containerDetail.setContainerType(containerInfo.getContainerType());
            containerDetail.setIsoType(containerInfo.getIsoType());
            containerDetail.setShippingLine(containerInfo.getShippingLine());
            containerDetail.setContainerNumber(containerInfo.getContainerNumber());
            containerDetail.setSeal(containerInfo.getSeal());
        }

        containerDetail.setIsDeleted(0L);
        containerDetail.setCreateTime(DateUtils.getNowDate());
        containerDetail.setUpdateTime(DateUtils.getNowDate());

        return containerDetail;
    }

    /**
     * 创建价格详情
     */
    private CgoTruckPriceDetail createPriceDetail(String truckOrderId, TruckQuotationResponse priceResult,
                                                  TruckQuotationRequest request, CgoCompanyInfo companyInfo)
    {
        CgoTruckPriceDetail priceDetail = new CgoTruckPriceDetail();
        priceDetail.setTruckOrderId(truckOrderId);
        priceDetail.setRoutePrice(priceResult.getRoutePrice());
        priceDetail.setTotalPrice(priceResult.getTotalPrice());

        // 设置距离相关信息
        priceDetail.setGoogleDistance(priceResult.getDistance());
        priceDetail.setActualDistance(priceResult.getActualDistance());
        priceDetail.setKmCoefficient(priceResult.getKmCoefficient());

        // 设置是否有经停点
        if (request.getRouteInfo() != null && request.getRouteInfo().getLoadLocation() != null &&
            !request.getRouteInfo().getLoadLocation().trim().isEmpty()) {
            priceDetail.setIsLoading(1L);
        } else {
            priceDetail.setIsLoading(0L);
        }

        //设置提柜国家场站固定费用
        priceDetail.setPickPrice(priceResult.getPickPrice());

        //设置还柜国家场站固定费用
        priceDetail.setDropPrice(priceResult.getDropPrice());

        //设置起步价和成本系数
        priceDetail.setStartPrice(priceResult.getStartPrice());
        priceDetail.setCostCoefficient(priceResult.getCostCoefficient());

        // 设置客户企业等级和利润系数
        String customerLevel = truckPriceCalculationService.getCustomerLevel();
        priceDetail.setCustomerLevel(customerLevel);
        priceDetail.setLevelCoefficient(priceResult.getProfitCoefficient());

        priceDetail.setIsDeleted(0L);
        priceDetail.setCreateTime(DateUtils.getNowDate());
        priceDetail.setUpdateTime(DateUtils.getNowDate());

        return priceDetail;
    }

    /**
     * 添加额外费用
     *
     * @param truckOrderId 订单号
     * @param feeType 费用类型
     * @param feeAmount 费用金额
     * @param feeRemark 费用备注
     * @return 结果
     */
    @Override
    @Transactional
    public int addExtraFee(String truckOrderId, String feeType, BigDecimal feeAmount, String feeRemark)
    {
        SysUser user = SecurityUtils.getLoginUser().getUser();

        // 判断用户是否是财务员或者管理员
        if(!isFinance(user) && !isAdmin(user)){
            logger.error("用户无权限");
            return 0;
        }

        try {
            CgoTruckOrderInfo orderInfo = cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoByOrderId(truckOrderId);
            if(orderInfo == null){
                logger.error("订单不存在");
                return 0;
            }

            Long sysNotifyId = 1L;
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoById(orderInfo.getCustomerId());
            if(userInfo != null){
                sysNotifyId = sysUserMapper.selectUserByUserName(userInfo.getEmail()).getUserId();
            }else{
                sysNotifyId = orderInfo.getCustomerId();
            }

            // 1. 保存额外费用到cgo_truck_extra_price表
            CgoTruckExtraPrice extraPrice = new CgoTruckExtraPrice();
            extraPrice.setTruckOrderId(truckOrderId);
            extraPrice.setExtraFeeName(feeType);
            extraPrice.setExtraFee(new BigDecimal(feeAmount.toString()));
            extraPrice.setCreateTime(DateUtils.getNowDate());
            extraPrice.setIsDeleted(0L);

            int result = cgoTruckExtraPriceService.insertCgoTruckExtraPrice(extraPrice);
            if (result <= 0) {
                logger.error("保存额外费用到数据库失败");
                return 0;
            }

            // 2. 记录操作到订单操作记录表
            cgoTruckOrderRecordService.recordOrderOperation(
                truckOrderId,
                user.getUserId(),
                "财务员",
                "添加额外费用",
                "无",
                "添加费用类型：" + feeType + "，金额：" + feeAmount + "欧元",
                "管理员添加额外费用"
            );

            // 3. 重新计算总价格
            recalculateTotalPrice(truckOrderId,feeAmount);

            // 4. 发送通知给客户
            try {
                String title = "集卡订单额外费用通知";
                String content = String.format("您的集卡订单已添加额外费用：\n订单号：  \t%s\n费用类型：\t%s\n费用金额：\t%s欧元\n添加时间：\t%s",
                    truckOrderId, feeType, feeAmount, DateUtils.getChineseFormatNow());
                sysNotifyService.sendNotifyToUser(sysNotifyId, title, content, "order");
                logger.info("集卡订单额外费用通知已发送给客户，订单号：{}，客户ID：{}", truckOrderId, orderInfo.getCustomerId());
            } catch (Exception e) {
                logger.error("发送集卡订单额外费用通知失败，订单号：{}", truckOrderId, e);
            }

            // 5. 发送邮件通知给客户
            CompletableFuture.runAsync(() -> {try {
                notificationService.sendExtraFeeEmail(
                    orderInfo.getCustomerEmail(),
                    "集卡",
                    "添加",
                    truckOrderId,
                    feeType,
                    feeAmount != null ? feeAmount.toPlainString() : "0"
                );
                logger.info("集卡订单额外费用邮件通知已发送给客户，订单号：{}", truckOrderId);
            } catch (Exception e) {
                logger.error("发送集卡订单额外费用邮件通知失败，订单号：{}", truckOrderId, e);
            }
            });
            return result;
        } catch (Exception e) {
            logger.error("添加额外费用失败", e);
            return 0;
        }
    }

    /**
     * 重新计算总价格
     * 在重新计算总价格的时候要判断下这笔订单的价格详情表中路程价格route_price是否小于这个订单对应提柜国家的起步价，
     * 如果小于的话，总价格重新计算要使用这个起步价来加上所有的额外费用
     *
     * @param truckOrderId 订单号
     */
    private void recalculateTotalPrice(String truckOrderId, BigDecimal feeAmount)
    {
        try {
            // 1. 通过truck_order_id找到集卡订单表cgo_truck_order_info中对应的订单
            CgoTruckOrderInfo orderInfo = cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoByOrderId(truckOrderId);
            if (orderInfo == null) {
                logger.error("订单不存在：" + truckOrderId);
                return;
            }

            // 2. 通过订单ID直接查询价格详情
            CgoTruckPriceDetail priceDetail = cgoTruckPriceDetailMapper.selectCgoTruckPriceDetailByOrderId(truckOrderId);
            if (priceDetail == null) {
                logger.error("价格详情不存在：" + truckOrderId);
                return;
            }

            // 7. 重新计算总价格逻辑
            BigDecimal newTotalPrice = priceDetail.getTotalPrice().add(feeAmount);

            // 8. 更新价格详情
            priceDetail.setTotalPrice(newTotalPrice);
            priceDetail.setUpdateTime(DateUtils.getNowDate());
            cgoTruckPriceDetailMapper.updateCgoTruckPriceDetail(priceDetail);

            logger.info("订单 {} 总价格已重新计算为：{} 欧元", truckOrderId, newTotalPrice);
            logger.info("重新计算订单总价格完成，订单号：{}，原总价：{}，新增额外费用：{}，新总价：{}",
                    truckOrderId, priceDetail.getTotalPrice(), feeAmount, newTotalPrice);

        } catch (Exception e) {
            logger.error("重新计算总价格失败：" + truckOrderId, e);
        }
    }

    /**
     * 获取订单额外费用列表
     *
     * @param truckOrderId 订单号
     * @return 额外费用列表
     */
    @Override
    public List<Map<String, Object>> getOrderExtraFees(String truckOrderId)
    {
        List<Map<String, Object>> extraFees = new ArrayList<>();

        try {
            // 从cgo_truck_extra_price表中获取额外费用数据
            List<CgoTruckExtraPrice> extraPrices = cgoTruckExtraPriceService.selectCgoTruckExtraPriceByOrderId(truckOrderId);

            for (CgoTruckExtraPrice extraPrice : extraPrices) {
                Map<String, Object> feeInfo = new HashMap<>();
                feeInfo.put("id", extraPrice.getId());
                feeInfo.put("feeType", extraPrice.getExtraFeeName());
                feeInfo.put("feeAmount", extraPrice.getExtraFee());
                feeInfo.put("createTime", extraPrice.getCreateTime());
                feeInfo.put("updateTime", extraPrice.getUpdateTime());
                extraFees.add(feeInfo);
            }
        } catch (Exception e) {
            logger.error("获取订单额外费用列表失败", e);
        }

        return extraFees;
    }


    /**
     * 从地址中提取国家代码
     * 地址格式：邮编 城市名 国家简写，例如：47953 Duisburg DE
     */
    private String getCountryCodeFromLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            return null;
        }

        // 按空格分割地址
        String[] parts = location.trim().split("\\s+");
        if (parts.length >= 3) {
            // 最后一部分应该是国家代码
            return parts[parts.length - 1];
        }

        return null;
    }

    /**
     * 获取操作员类型
     * 通过解析token获取用户信息，然后通过sys_user表和sys_user_role表判断操作员类型
     * 如果是role_id为100，那么为企业客户，如果是1或者2为管理员
     *
     * @param userName 用户名
     * @return 操作员类型：admin-管理员，company-企业客户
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
            // 先尝试从企业用户表获取
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByUserName(userName);
            if (userInfo != null && userInfo.getId() != null) {
                return userInfo.getId();
            }

            // 如果企业用户表中不存在，从sys_user表获取
            SysUser sysUser = sysUserService.selectUserByUserName(userName);
            if (sysUser != null && sysUser.getUserId() != null) {
                return sysUser.getUserId();
            }

            return null;
        } catch (Exception e) {
            logger.error("获取操作员ID失败", e);
            return null;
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
            logger.error("获取用户角色key失败", e);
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
        CgoTruckStatusFlow statusFlow = cgoTruckStatusFlowService.selectStatusFlow(currentStatus, nextStatus, roleKey);
        return statusFlow != null;
    }

    /**
     * 删除额外费用
     *
     * @param truckOrderId 订单号
     * @param feeType 费用类型
     * @param feeAmount 费用金额
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteExtraFee(String truckOrderId, String feeType, BigDecimal feeAmount, String feeRemark)
    {
        SysUser user = SecurityUtils.getLoginUser().getUser();

        // 检查用户权限，只有财务员和管理员可以删除额外费用
        if(!isFinance(user) && !isAdmin(user)){
            logger.error("用户没有权限");
            return 0;
        }

        try {
            // 1. 根据订单号、费用类型和费用金额查询额外费用记录
            CgoTruckExtraPrice queryParam = new CgoTruckExtraPrice();
            queryParam.setTruckOrderId(truckOrderId);
            queryParam.setExtraFeeName(feeType);
            queryParam.setExtraFee(feeAmount);
            queryParam.setIsDeleted(0L); // 只查询未删除的记录

            List<CgoTruckExtraPrice> extraPrices = cgoTruckExtraPriceService.selectCgoTruckExtraPriceList(queryParam);
            if (extraPrices == null || extraPrices.isEmpty()) {
                logger.error("未找到匹配的额外费用记录，订单号：{}，费用类型：{}，费用金额：{}", truckOrderId, feeType, feeAmount);
                return 0;
            }

            // 取第一条匹配的记录进行删除
            CgoTruckExtraPrice extraPrice = extraPrices.get(0);

            // 2. 获取订单信息
            CgoTruckOrderInfo orderInfo = cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoByOrderId(truckOrderId);
            if (orderInfo == null) {
                logger.error("订单不存在，订单号：{}", truckOrderId);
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
            int result = cgoTruckExtraPriceService.updateCgoTruckExtraPrice(extraPrice);
            if (result <= 0) {
                logger.error("删除额外费用失败，订单号：{}，费用类型：{}，费用金额：{}", truckOrderId, feeType, feeAmount);
                return 0;
            }

            // 4. 记录操作到订单操作记录表
            cgoTruckOrderRecordService.recordOrderOperation(
                truckOrderId,
                user.getUserId(),
                "财务员",
                "删除额外费用",
                "无",
                "删除费用类型：" + feeType + "，金额：" + feeAmount + "欧元",
                "管理员删除额外费用"
            );

            // 5. 重新计算总价格（从总价格中减去删除的费用）
            recalculateTotalPriceAfterDelete(truckOrderId, feeAmount);

            // 6. 发送通知给客户
            try {
                String title = "集卡订单额外费用删除通知";
                String content = String.format("您的集卡订单已删除额外费用：\n订单号：  \t%s\n费用类型：\t%s\n费用金额：\t%s欧元\n添加时间：\t%s",
                    truckOrderId, feeType, feeAmount, DateUtils.getChineseFormatNow());
                sysNotifyService.sendNotifyToUser(sysNotifyId, title, content, "order");
                logger.info("集卡订单额外费用删除通知已发送给客户，订单号：{}，客户ID：{}", truckOrderId, orderInfo.getCustomerId());
            } catch (Exception e) {
                logger.error("发送集卡订单额外费用删除通知失败，订单号：{}", truckOrderId, e);
            }

            // 7. 发送邮件通知给客户
            CompletableFuture.runAsync(() -> {
                try {
                    notificationService.sendExtraFeeEmail(
                            orderInfo.getCustomerEmail(),
                            "集卡",
                            "删除",
                            truckOrderId,
                            feeType,
                            feeAmount != null ? feeAmount.toPlainString() : "0"
                    );
                    logger.info("集卡订单额外费用删除邮件通知已发送给客户，订单号：{}", truckOrderId);
                } catch (Exception e) {
                    logger.error("发送集卡订单额外费用删除邮件通知失败，订单号：{}", truckOrderId, e);
                }
            });
            return result;
        } catch (Exception e) {
            logger.error("删除额外费用失败", e);
            return 0;
        }
    }

    /**
     * 重新计算总价格（删除额外费用后）
     * 从总价格中减去删除的额外费用
     *
     * @param truckOrderId 订单号
     * @param feeAmount 删除的费用金额
     */
    private void recalculateTotalPriceAfterDelete(String truckOrderId, BigDecimal feeAmount)
    {
        try {
            // 1. 通过truck_order_id找到集卡订单表cgo_truck_order_info中对应的订单
            CgoTruckOrderInfo orderInfo = cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoByOrderId(truckOrderId);
            if (orderInfo == null) {
                logger.error("订单不存在：" + truckOrderId);
                return;
            }

            // 2. 通过订单ID直接查询价格详情
            CgoTruckPriceDetail priceDetail = cgoTruckPriceDetailMapper.selectCgoTruckPriceDetailByOrderId(truckOrderId);
            if (priceDetail == null) {
                logger.error("价格详情不存在：" + truckOrderId);
                return;
            }

            // 3. 获取原总价格
            BigDecimal originalTotalPrice = priceDetail.getTotalPrice();

            // 4. 新总价格 = 原总价格 - 删除的额外费用
            BigDecimal newTotalPrice = originalTotalPrice.subtract(feeAmount);

            // 5. 更新价格详情
            priceDetail.setTotalPrice(newTotalPrice);
            priceDetail.setUpdateTime(DateUtils.getNowDate());
            cgoTruckPriceDetailMapper.updateCgoTruckPriceDetail(priceDetail);

            logger.info("重新计算订单总价格完成，订单号：{}，原总价：{}，删除额外费用：{}，新总价：{}",
                    truckOrderId, originalTotalPrice, feeAmount, newTotalPrice);

        } catch (Exception e) {
            logger.error("重新计算总价格失败：" + truckOrderId, e);
        }
    }

    /**
     * 更新订单备注
     *
     * @param truckOrderId 订单号
     * @param remark 订单备注
     * @return 结果
     */
    @Override
    @Transactional
    public int updateOrderRemark(String truckOrderId, String remark)
    {
        try {
            // 1. 权限检查：只有管理员或财务员可以更新订单备注
            SysUser currentUser = SecurityUtils.getLoginUser().getUser();
            if (!isAdmin(currentUser) && !isFinance(currentUser)) {
                logger.error("用户没有权限更新订单备注，用户ID：{}", currentUser.getUserId());
                return 0;
            }

            // 2. 获取订单信息
            CgoTruckOrderInfo orderInfo = cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoByOrderId(truckOrderId);
            if (orderInfo == null) {
                logger.error("订单不存在，订单号：{}", truckOrderId);
                return 0;
            }

            // 3. 更新订单备注
            int result = cgoTruckOrderInfoMapper.updateOrderRemark(truckOrderId, remark);
            if (result <= 0) {
                logger.error("更新订单备注失败，订单号：{}", truckOrderId);
                return 0;
            }

            // 4. 记录操作到订单操作记录表
            String operatorType = isAdmin(currentUser) ? "管理员" : "财务员";
            cgoTruckOrderRecordService.recordOrderOperation(
                truckOrderId,
                currentUser.getUserId(),
                operatorType,
                "更新订单备注",
                orderInfo.getTruckOrderRemark() != null ? orderInfo.getTruckOrderRemark() : "无",
                remark != null ? remark : "无",
                "订单备注已更新"
            );

//            // 5. 发送系统通知给客户
//            try {
//                String title = "订单备注更新通知";
//                String content = String.format("您的集卡订单备注已更新：\n订单号：%s\n备注：%s",
//                    truckOrderId, remark != null ? remark : "无");
//                sysNotifyService.sendNotifyToUser(orderInfo.getCustomerId(), title, content, "order");
//                logger.info("集卡订单备注更新通知已发送给客户，订单号：{}，客户ID：{}", truckOrderId, orderInfo.getCustomerId());
//            } catch (Exception e) {
//                logger.error("发送集卡订单备注更新通知失败，订单号：{}", truckOrderId, e);
//            }

            return result;
        } catch (Exception e) {
            logger.error("更新订单备注失败", e);
            return 0;
        }
    }

    /**
     * 模糊匹配订单号查询订单列表
     *
     * @param orderIdKeyword 订单号关键词（模糊匹配）
     * @return 集卡订单信息集合
     */
    @Override
    public List<CgoTruckOrderInfo> selectCgoTruckOrderInfoByOrderIdLike(String orderIdKeyword)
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
            logger.error("获取企业用户信息失败", e);
        }
        // 如果是管理员，companyName为null，查询所有订单

        return cgoTruckOrderInfoMapper.selectCgoTruckOrderInfoByOrderIdLike(orderIdKeyword, companyName);
    }
}
