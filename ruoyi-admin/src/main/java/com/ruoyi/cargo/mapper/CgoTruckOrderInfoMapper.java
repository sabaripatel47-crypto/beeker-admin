package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckOrderInfo;
import org.apache.ibatis.annotations.Param;

/**
 * 集卡订单信息Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoTruckOrderInfoMapper 
{
    /**
     * 查询集卡订单信息
     * 
     * @param id 集卡订单信息主键
     * @return 集卡订单信息
     */
    public CgoTruckOrderInfo selectCgoTruckOrderInfoById(Long id);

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
     * 删除集卡订单信息
     * 
     * @param id 集卡订单信息主键
     * @return 结果
     */
    public int deleteCgoTruckOrderInfoById(Long id);

    /**
     * 批量删除集卡订单信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoTruckOrderInfoByIds(Long[] ids);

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
     * 更新订单状态
     * 
     * @param truckOrderId 订单号
     * @param status 新状态
     * @param statusInfo 状态备注信息
     * @return 结果
     */
    public int updateOrderStatus(@Param("truckOrderId") String truckOrderId, @Param("status") String status, @Param("statusInfo") String statusInfo);

    /**
     * 更新订单备注
     * 
     * @param truckOrderId 订单号
     * @param remark 订单备注
     * @return 结果
     */
    public int updateOrderRemark(@Param("truckOrderId") String truckOrderId, @Param("remark") String remark);

    /**
     * 模糊匹配订单号查询订单列表
     * 
     * @param orderIdKeyword 订单号关键词（模糊匹配）
     * @param companyName 企业名称（如果为null则查询所有订单）
     * @return 集卡订单信息集合
     */
    public List<CgoTruckOrderInfo> selectCgoTruckOrderInfoByOrderIdLike(@Param("orderIdKeyword") String orderIdKeyword, @Param("companyName") String companyName);
}
