package com.ruoyi.cargo.mapper;

import java.util.List;

import com.ruoyi.cargo.domain.CgoBulkOrderInfo;
import org.apache.ibatis.annotations.Param;

/**
 * 散货订单信息Mapper接口
 *
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkOrderInfoMapper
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
     * 删除散货订单信息
     *
     * @param id 散货订单信息主键
     * @return 结果
     */
    public int deleteCgoBulkOrderInfoById(Long id);

    /**
     * 批量删除散货订单信息
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkOrderInfoByIds(Long[] ids);

    /**
     * 根据订单号查询散货订单信息
     *
     * @param bulkOrderId 订单号
     * @return 散货订单信息
     */
    public CgoBulkOrderInfo selectCgoBulkOrderInfoByOrderId(String bulkOrderId);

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
    public int updateOrderStatus(@Param("bulkOrderId") String bulkOrderId, @Param("status") String status, @Param("statusInfo") String statusInfo);

    /**
     * 更新订单备注
     *
     * @param bulkOrderId 订单号
     * @param remark 订单备注
     * @return 结果
     */
    public int updateOrderRemark(@Param("bulkOrderId") String bulkOrderId, @Param("remark") String remark);

    /**
     * 根据客户ID和订单状态查询订单列表
     *
     * @param customerId 客户ID
     * @param orderStatus 订单状态
     * @return 散货订单信息集合
     */
    public List<CgoBulkOrderInfo> selectCgoBulkOrderInfoByCustomerIdAndStatus(@Param("customerId") Long customerId, @Param("orderStatus") String orderStatus);

    /**
     * 模糊匹配订单号查询订单列表
     *
     * @param orderIdKeyword 订单号关键词（模糊匹配）
     * @param companyName 企业名称（如果为null则查询所有订单）
     * @return 散货订单信息集合
     */
    public List<CgoBulkOrderInfo> selectCgoBulkOrderInfoByOrderIdLike(@Param("orderIdKeyword") String orderIdKeyword, @Param("companyName") String companyName);

}
