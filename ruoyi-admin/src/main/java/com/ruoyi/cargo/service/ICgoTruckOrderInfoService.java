package com.ruoyi.cargo.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import com.ruoyi.cargo.domain.CgoTruckOrderInfo;
import com.ruoyi.cargo.domain.dto.TruckQuotationRequest;
import com.ruoyi.cargo.domain.dto.TruckQuotationResponse;
import com.ruoyi.cargo.domain.vo.CgoTruckOrderInfoListVo;

/**
 * 集卡订单信息Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoTruckOrderInfoService 
{
    /**
     * 查询集卡订单信息
     * 
     * @param id 集卡订单信息主键
     * @return 集卡订单信息
     */
    public CgoTruckOrderInfoListVo selectCgoTruckOrderInfoById(Long id);

    /**
     * 查询集卡订单信息列表
     * 
     * @param cgoTruckOrderInfo 集卡订单信息
     * @return 集卡订单信息集合
     */
    public List<CgoTruckOrderInfo> selectCgoTruckOrderInfoList(CgoTruckOrderInfo cgoTruckOrderInfo);

    /**
     * 查询集卡订单信息列表（包含额外费用）
     * 
     * @param cgoTruckOrderInfo 集卡订单信息
     * @return 集卡订单信息集合
     */
    public List<CgoTruckOrderInfo> selectCgoTruckOrderInfoListWithExtraFees(CgoTruckOrderInfo cgoTruckOrderInfo);

    /**
     * 新增集卡订单信息
     * 
     * @param cgoTruckOrderInfo 集卡订单信息
     * @return 结果
     */
    public int insertCgoTruckOrderInfo(CgoTruckOrderInfo cgoTruckOrderInfo);

    /**
     * 修改集卡订单信息
     * 
     * @param cgoTruckOrderInfo 集卡订单信息
     * @return 结果
     */
    public int updateCgoTruckOrderInfo(CgoTruckOrderInfo cgoTruckOrderInfo);

    /**
     * 批量删除集卡订单信息
     * 
     * @param ids 需要删除的集卡订单信息主键集合
     * @return 结果
     */
    public int deleteCgoTruckOrderInfoByIds(Long[] ids);

    /**
     * 删除集卡订单信息信息
     * 
     * @param id 集卡订单信息主键
     * @return 结果
     */
    public int deleteCgoTruckOrderInfoById(Long id);

    /**
     * 根据订单号查询集卡订单信息
     * 
     * @param truckOrderId 订单号
     * @return 集卡订单信息
     */
    public CgoTruckOrderInfo selectCgoTruckOrderInfoByOrderId(String truckOrderId);

    /**
     * 根据客户邮箱查询集卡订单信息列表
     * 
     * @param customerEmail 客户邮箱
     * @return 集卡订单信息集合
     */
    public List<CgoTruckOrderInfo> selectCgoTruckOrderInfoByCustomerEmail(String customerEmail);

    /**
     * 集卡询价
     * 
     * @param request 询价请求
     * @return 询价响应
     */
    public TruckQuotationResponse quotation(TruckQuotationRequest request);

    /**
     * 集卡下单
     * 
     * @param request 下单请求
     * @return 下单响应
     */
    public TruckQuotationResponse createOrder(TruckQuotationRequest request);

    /**
     * 更新订单状态
     * 
     * @param truckOrderId 订单号
     * @param status 新状态
     * @param statusInfo 状态备注信息
     * @return 结果
     */
    public int updateOrderStatus(String truckOrderId, String status, String statusInfo);

    /**
     * 取消订单
     * 
     * @param truckOrderId 订单号
     * @param reason 取消原因
     * @return 结果
     */
    public int cancelOrder(String truckOrderId, String reason);

    /**
     * 添加额外费用
     * 
     * @param truckOrderId 订单号
     * @param feeType 费用类型
     * @param feeAmount 费用金额
     * @param feeRemark 费用备注
     * @return 结果
     */
    public int addExtraFee(String truckOrderId, String feeType, BigDecimal feeAmount, String feeRemark);

    /**
     * 获取订单额外费用列表
     * 
     * @param truckOrderId 订单号
     * @return 额外费用列表
     */
    public List<Map<String, Object>> getOrderExtraFees(String truckOrderId);

    /**
     * 删除额外费用
     * 
     * @param truckOrderId 订单号
     * @param feeType 费用类型
     * @param feeAmount 费用金额
     * @return 结果
     */
    public int deleteExtraFee(String truckOrderId, String feeType, BigDecimal feeAmount, String feeRemark);

    /**
     * 审核取消订单
     * 
     * @param truckOrderId 订单号
     * @param approved 是否通过审核
     * @param reason 审核原因
     * @return 结果
     */
    public int reviewCancelOrder(String truckOrderId, boolean approved, String reason);

    /**
     * 更新订单备注
     * 
     * @param truckOrderId 订单号
     * @param remark 订单备注
     * @return 结果
     */
    public int updateOrderRemark(String truckOrderId, String remark);

    /**
     * 模糊匹配订单号查询订单列表
     * 
     * @param orderIdKeyword 订单号关键词（模糊匹配）
     * @return 集卡订单信息集合
     */
    public List<CgoTruckOrderInfo> selectCgoTruckOrderInfoByOrderIdLike(String orderIdKeyword);
}
