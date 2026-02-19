package com.ruoyi.cargo.service;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkOrderInfo;
import com.ruoyi.cargo.domain.dto.BulkQuotationRequest;
import com.ruoyi.cargo.domain.dto.BulkQuotationResponse;
import com.ruoyi.cargo.domain.vo.CgoBulkOrderInfoVo;

/**
 * 散货订单信息Service接口
 *
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoBulkOrderInfoService
{
    /**
     * 查询散货订单信息
     *
     * @param id 散货订单信息主键
     * @return 散货订单信息
     */
    public CgoBulkOrderInfo selectCgoBulkOrderInfoById(Long id);

    /**
     * 查询散货订单信息列表
     *
     * @param cgoBulkOrderInfo 散货订单信息
     * @return 散货订单信息集合
     */
    public List<CgoBulkOrderInfo> selectCgoBulkOrderInfoList(CgoBulkOrderInfo cgoBulkOrderInfo);

    /**
     * 查询散货订单信息列表（包含额外费用）
     *
     * @param cgoBulkOrderInfo 散货订单信息
     * @return 散货订单信息集合
     */
    public List<CgoBulkOrderInfo> selectCgoBulkOrderInfoListWithExtraFees(CgoBulkOrderInfo cgoBulkOrderInfo);

    /**
     * 新增散货订单信息
     *
     * @param cgoBulkOrderInfo 散货订单信息
     * @return 结果
     */
    public int insertCgoBulkOrderInfo(CgoBulkOrderInfo cgoBulkOrderInfo);

    /**
     * 修改散货订单信息
     *
     * @param cgoBulkOrderInfo 散货订单信息
     * @return 结果
     */
    public int updateCgoBulkOrderInfo(CgoBulkOrderInfo cgoBulkOrderInfo);

    /**
     * 批量删除散货订单信息
     *
     * @param ids 需要删除的散货订单信息主键集合
     * @return 结果
     */
    public int deleteCgoBulkOrderInfoByIds(Long[] ids);

    /**
     * 删除散货订单信息信息
     *
     * @param id 散货订单信息主键
     * @return 结果
     */
    public int deleteCgoBulkOrderInfoById(Long id);

    /**
     * 根据订单号查询散货订单信息
     *
     * @param bulkOrderId 订单号
     * @return 散货订单信息
     */
    public CgoBulkOrderInfoVo selectCgoBulkOrderInfoByOrderId(String bulkOrderId);

    /**
     * 根据客户ID查询散货订单信息列表
     *
     * @param customerId 客户ID
     * @return 散货订单信息集合
     */
    public List<CgoBulkOrderInfo> selectCgoBulkOrderInfoByCustomerId(Long customerId);

    /**
     * 更新订单状态
     *
     * @param bulkOrderId 订单号
     * @param status 新状态
     * @param statusInfo 状态备注信息
     * @return 结果
     */
    public int updateOrderStatus(String bulkOrderId, String status, String statusInfo);

    /**
     * 根据客户ID和订单状态查询订单列表
     *
     * @param customerId 客户ID
     * @param orderStatus 订单状态
     * @return 散货订单信息集合
     */
    public List<CgoBulkOrderInfo> selectCgoBulkOrderInfoByCustomerIdAndStatus(Long customerId, String orderStatus);

    /**
     * 散货询价下单
     *
     * @param request 询价请求
     * @return 询价响应
     */
    public BulkQuotationResponse processBulkQuotation(BulkQuotationRequest request);

    /**
     * 计算散货价格
     *
     * @param request 询价请求
     * @return 价格详情
     */
    public BulkQuotationResponse calculateBulkPrice(BulkQuotationRequest request);

    /**
     * 取消订单
     *
     * @param bulkOrderId 订单号
     * @param reason 取消原因
     * @return 结果
     */
    public int cancelOrder(String bulkOrderId, String reason);

    /**
     * 审核取消订单
     *
     * @param bulkOrderId 订单号
     * @param approved 是否通过审核
     * @param reason 审核原因
     * @return 结果
     */
    public int reviewCancelOrder(String bulkOrderId, boolean approved, String reason);

    /**
     * 添加额外费用
     *
     * @param bulkOrderId 订单号
     * @param feeType 费用类型
     * @param feeAmount 费用金额
     * @param feeRemark 费用备注
     * @return 结果
     */
    public int addExtraFee(String bulkOrderId, String feeType, BigDecimal feeAmount, String feeRemark);

    /**
     * 获取订单额外费用列表
     *
     * @param bulkOrderId 订单号
     * @return 额外费用列表
     */
    public List<java.util.Map<String, Object>> getOrderExtraFees(String bulkOrderId);

    /**
     * 删除额外费用
     *
     * @param bulkOrderId 订单号
     * @param feeType 费用类型
     * @param feeAmount 费用金额
     * @return 结果
     */
    public int deleteExtraFee(String bulkOrderId, String feeType, BigDecimal feeAmount, String feeRemark);

    /**
     * 更新订单备注
     *
     * @param bulkOrderId 订单号
     * @param remark 订单备注
     * @return 结果
     */
    public int updateOrderRemark(String bulkOrderId, String remark);

    /**
     * 模糊匹配订单号查询订单列表
     *
     * @param orderIdKeyword 订单号关键词（模糊匹配）
     * @return 散货订单信息集合
     */
    public List<CgoBulkOrderInfo> selectCgoBulkOrderInfoByOrderIdLike(String orderIdKeyword);
}
