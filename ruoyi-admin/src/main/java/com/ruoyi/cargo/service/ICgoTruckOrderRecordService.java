package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckOrderRecord;

/**
 * 集卡订单操作记录Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoTruckOrderRecordService 
{
    /**
     * 查询集卡订单操作记录
     * 
     * @param id 集卡订单操作记录主键
     * @return 集卡订单操作记录
     */
    public CgoTruckOrderRecord selectCgoTruckOrderRecordById(Long id);

    /**
     * 查询集卡订单操作记录列表
     * 
     * @param cgoTruckOrderRecord 集卡订单操作记录
     * @return 集卡订单操作记录集合
     */
    public List<CgoTruckOrderRecord> selectCgoTruckOrderRecordList(CgoTruckOrderRecord cgoTruckOrderRecord);

    /**
     * 根据订单ID查询操作记录列表
     * 
     * @param truckOrderId 订单ID
     * @return 操作记录列表
     */
    public List<CgoTruckOrderRecord> selectCgoTruckOrderRecordByOrderId(String truckOrderId);

    /**
     * 新增集卡订单操作记录
     * 
     * @param cgoTruckOrderRecord 集卡订单操作记录
     * @return 结果
     */
    public int insertCgoTruckOrderRecord(CgoTruckOrderRecord cgoTruckOrderRecord);

    /**
     * 修改集卡订单操作记录
     * 
     * @param cgoTruckOrderRecord 集卡订单操作记录
     * @return 结果
     */
    public int updateCgoTruckOrderRecord(CgoTruckOrderRecord cgoTruckOrderRecord);

    /**
     * 批量删除集卡订单操作记录
     * 
     * @param ids 需要删除的集卡订单操作记录主键集合
     * @return 结果
     */
    public int deleteCgoTruckOrderRecordByIds(Long[] ids);

    /**
     * 删除集卡订单操作记录信息
     * 
     * @param id 集卡订单操作记录主键
     * @return 结果
     */
    public int deleteCgoTruckOrderRecordById(Long id);

    /**
     * 记录订单操作
     * 
     * @param truckOrderId 订单ID
     * @param operatorId 操作人ID
     * @param operatorType 操作人类型
     * @param operateType 操作类型
     * @param beforeOperate 操作前状态
     * @param afterOperate 操作后状态
     * @param operatorRemark 操作备注
     * @return 结果
     */
    public int recordOrderOperation(String truckOrderId, Long operatorId, String operatorType, 
                                   String operateType, String beforeOperate, String afterOperate, String operatorRemark);

    /**
     * 根据订单ID与状态查询最新一条记录
     *
     * @param truckOrderId 订单ID
     * @param afterOperate 订单状态
     * @return 最新一条匹配记录
     */
    CgoTruckOrderRecord selectLatestByOrderIdAndAfterOperate(String truckOrderId, String afterOperate);
}
