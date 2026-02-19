package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkOrderRecord;

/**
 * 散货订单操作记录Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoBulkOrderRecordService 
{
    /**
     * 查询散货订单操作记录
     * 
     * @param id 散货订单操作记录主键
     * @return 散货订单操作记录
     */
    public CgoBulkOrderRecord selectCgoBulkOrderRecordById(Long id);

    /**
     * 查询散货订单操作记录列表
     * 
     * @param cgoBulkOrderRecord 散货订单操作记录
     * @return 散货订单操作记录集合
     */
    public List<CgoBulkOrderRecord> selectCgoBulkOrderRecordList(CgoBulkOrderRecord cgoBulkOrderRecord);

    /**
     * 根据订单ID查询操作记录列表
     * 
     * @param bulkOrderId 订单ID
     * @return 操作记录列表
     */
    public List<CgoBulkOrderRecord> selectCgoBulkOrderRecordByOrderId(String bulkOrderId);

    /**
     * 新增散货订单操作记录
     * 
     * @param cgoBulkOrderRecord 散货订单操作记录
     * @return 结果
     */
    public int insertCgoBulkOrderRecord(CgoBulkOrderRecord cgoBulkOrderRecord);

    /**
     * 修改散货订单操作记录
     * 
     * @param cgoBulkOrderRecord 散货订单操作记录
     * @return 结果
     */
    public int updateCgoBulkOrderRecord(CgoBulkOrderRecord cgoBulkOrderRecord);

    /**
     * 批量删除散货订单操作记录
     * 
     * @param ids 需要删除的散货订单操作记录主键集合
     * @return 结果
     */
    public int deleteCgoBulkOrderRecordByIds(Long[] ids);

    /**
     * 删除散货订单操作记录信息
     * 
     * @param id 散货订单操作记录主键
     * @return 结果
     */
    public int deleteCgoBulkOrderRecordById(Long id);

    /**
     * 记录订单操作
     * 
     * @param bulkOrderId 订单ID
     * @param operatorId 操作人ID
     * @param operatorType 操作人类型
     * @param operateType 操作类型
     * @param beforeOperate 操作前状态
     * @param afterOperate 操作后状态
     * @param operatorRemark 操作备注
     * @return 结果
     */
    public int recordOrderOperation(String bulkOrderId, Long operatorId, String operatorType, 
                                   String operateType, String beforeOperate, String afterOperate, String operatorRemark);

    /**
     * 根据订单ID与状态查询最新一条记录
     *
     * @param bulkOrderId 订单ID
     * @param afterOperate 订单状态
     * @return 最新一条匹配记录
     */
    CgoBulkOrderRecord selectLatestByOrderIdAndAfterOperate(String bulkOrderId, String afterOperate);
}
