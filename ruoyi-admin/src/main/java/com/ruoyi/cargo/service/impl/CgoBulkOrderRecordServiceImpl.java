package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoBulkOrderRecordMapper;
import com.ruoyi.cargo.domain.CgoBulkOrderRecord;
import com.ruoyi.cargo.service.ICgoBulkOrderRecordService;

/**
 * 散货订单操作记录Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoBulkOrderRecordServiceImpl implements ICgoBulkOrderRecordService 
{
    @Autowired
    private CgoBulkOrderRecordMapper cgoBulkOrderRecordMapper;

    /**
     * 查询散货订单操作记录
     * 
     * @param id 散货订单操作记录主键
     * @return 散货订单操作记录
     */
    @Override
    public CgoBulkOrderRecord selectCgoBulkOrderRecordById(Long id)
    {
        return cgoBulkOrderRecordMapper.selectCgoBulkOrderRecordById(id);
    }

    /**
     * 查询散货订单操作记录列表
     * 
     * @param cgoBulkOrderRecord 散货订单操作记录
     * @return 散货订单操作记录
     */
    @Override
    public List<CgoBulkOrderRecord> selectCgoBulkOrderRecordList(CgoBulkOrderRecord cgoBulkOrderRecord)
    {
        return cgoBulkOrderRecordMapper.selectCgoBulkOrderRecordList(cgoBulkOrderRecord);
    }

    /**
     * 根据订单ID查询操作记录列表
     * 
     * @param bulkOrderId 订单ID
     * @return 操作记录列表
     */
    @Override
    public List<CgoBulkOrderRecord> selectCgoBulkOrderRecordByOrderId(String bulkOrderId)
    {
        return cgoBulkOrderRecordMapper.selectCgoBulkOrderRecordByOrderId(bulkOrderId);
    }

    /**
     * 新增散货订单操作记录
     * 
     * @param cgoBulkOrderRecord 散货订单操作记录
     * @return 结果
     */
    @Override
    public int insertCgoBulkOrderRecord(CgoBulkOrderRecord cgoBulkOrderRecord)
    {
        cgoBulkOrderRecord.setCreateTime(DateUtils.getNowDate());
        cgoBulkOrderRecord.setIsDeleted(0L);
        return cgoBulkOrderRecordMapper.insertCgoBulkOrderRecord(cgoBulkOrderRecord);
    }

    /**
     * 修改散货订单操作记录
     * 
     * @param cgoBulkOrderRecord 散货订单操作记录
     * @return 结果
     */
    @Override
    public int updateCgoBulkOrderRecord(CgoBulkOrderRecord cgoBulkOrderRecord)
    {
        cgoBulkOrderRecord.setUpdateTime(DateUtils.getNowDate());
        return cgoBulkOrderRecordMapper.updateCgoBulkOrderRecord(cgoBulkOrderRecord);
    }

    /**
     * 批量删除散货订单操作记录
     * 
     * @param ids 需要删除的散货订单操作记录主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkOrderRecordByIds(Long[] ids)
    {
        return cgoBulkOrderRecordMapper.deleteCgoBulkOrderRecordByIds(ids);
    }

    /**
     * 删除散货订单操作记录信息
     * 
     * @param id 散货订单操作记录主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkOrderRecordById(Long id)
    {
        return cgoBulkOrderRecordMapper.deleteCgoBulkOrderRecordById(id);
    }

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
    @Override
    public int recordOrderOperation(String bulkOrderId, Long operatorId, String operatorType, 
                                   String operateType, String beforeOperate, String afterOperate, String operatorRemark)
    {
        CgoBulkOrderRecord record = new CgoBulkOrderRecord();
        record.setBulkOrderId(bulkOrderId);
        record.setOperatorId(operatorId);
        record.setOperatorType(operatorType);
        record.setOperateType(operateType);
        record.setBeforeOperate(beforeOperate);
        record.setAfterOperate(afterOperate);
        record.setOperatorRemark(operatorRemark);
        return insertCgoBulkOrderRecord(record);
    }

    /**
     * 根据订单ID与状态查询最新一条记录
     *
     * @param bulkOrderId 订单ID
     * @param afterOperate 订单状态
     * @return 最新一条匹配记录
     */
    @Override
    public CgoBulkOrderRecord selectLatestByOrderIdAndAfterOperate(String bulkOrderId, String afterOperate)
    {
        return cgoBulkOrderRecordMapper.selectLatestByOrderIdAndAfterOperate(bulkOrderId, afterOperate);
    }
}
