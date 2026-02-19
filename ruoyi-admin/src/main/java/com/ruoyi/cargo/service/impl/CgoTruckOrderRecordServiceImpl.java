package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoTruckOrderRecordMapper;
import com.ruoyi.cargo.domain.CgoTruckOrderRecord;
import com.ruoyi.cargo.service.ICgoTruckOrderRecordService;

/**
 * 集卡订单操作记录Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoTruckOrderRecordServiceImpl implements ICgoTruckOrderRecordService 
{
    @Autowired
    private CgoTruckOrderRecordMapper cgoTruckOrderRecordMapper;

    /**
     * 查询集卡订单操作记录
     * 
     * @param id 集卡订单操作记录主键
     * @return 集卡订单操作记录
     */
    @Override
    public CgoTruckOrderRecord selectCgoTruckOrderRecordById(Long id)
    {
        return cgoTruckOrderRecordMapper.selectCgoTruckOrderRecordById(id);
    }

    /**
     * 查询集卡订单操作记录列表
     * 
     * @param cgoTruckOrderRecord 集卡订单操作记录
     * @return 集卡订单操作记录
     */
    @Override
    public List<CgoTruckOrderRecord> selectCgoTruckOrderRecordList(CgoTruckOrderRecord cgoTruckOrderRecord)
    {
        return cgoTruckOrderRecordMapper.selectCgoTruckOrderRecordList(cgoTruckOrderRecord);
    }

    /**
     * 根据订单ID查询操作记录列表
     * 
     * @param truckOrderId 订单ID
     * @return 操作记录列表
     */
    @Override
    public List<CgoTruckOrderRecord> selectCgoTruckOrderRecordByOrderId(String truckOrderId)
    {
        return cgoTruckOrderRecordMapper.selectCgoTruckOrderRecordByOrderId(truckOrderId);
    }

    /**
     * 新增集卡订单操作记录
     * 
     * @param cgoTruckOrderRecord 集卡订单操作记录
     * @return 结果
     */
    @Override
    public int insertCgoTruckOrderRecord(CgoTruckOrderRecord cgoTruckOrderRecord)
    {
        cgoTruckOrderRecord.setCreateTime(DateUtils.getNowDate());
        cgoTruckOrderRecord.setIsDeleted(0L);
        return cgoTruckOrderRecordMapper.insertCgoTruckOrderRecord(cgoTruckOrderRecord);
    }

    /**
     * 修改集卡订单操作记录
     * 
     * @param cgoTruckOrderRecord 集卡订单操作记录
     * @return 结果
     */
    @Override
    public int updateCgoTruckOrderRecord(CgoTruckOrderRecord cgoTruckOrderRecord)
    {
        cgoTruckOrderRecord.setUpdateTime(DateUtils.getNowDate());
        return cgoTruckOrderRecordMapper.updateCgoTruckOrderRecord(cgoTruckOrderRecord);
    }

    /**
     * 批量删除集卡订单操作记录
     * 
     * @param ids 需要删除的集卡订单操作记录主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckOrderRecordByIds(Long[] ids)
    {
        return cgoTruckOrderRecordMapper.deleteCgoTruckOrderRecordByIds(ids);
    }

    /**
     * 删除集卡订单操作记录信息
     * 
     * @param id 集卡订单操作记录主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckOrderRecordById(Long id)
    {
        return cgoTruckOrderRecordMapper.deleteCgoTruckOrderRecordById(id);
    }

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
    @Override
    public int recordOrderOperation(String truckOrderId, Long operatorId, String operatorType, 
                                   String operateType, String beforeOperate, String afterOperate, String operatorRemark)
    {
        CgoTruckOrderRecord record = new CgoTruckOrderRecord();
        record.setTruckOrderId(truckOrderId);
        record.setOperatorId(operatorId);
        record.setOperatorType(operatorType);
        record.setOperateType(operateType);
        record.setBeforeOperate(beforeOperate);
        record.setAfterOperate(afterOperate);
        record.setOperatorRemark(operatorRemark);
        return insertCgoTruckOrderRecord(record);
    }

    /**
     * 根据订单ID与状态查询最新一条记录
     *
     * @param truckOrderId 订单ID
     * @param afterOperate 订单状态
     * @return 最新一条匹配记录
     */
    @Override
    public CgoTruckOrderRecord selectLatestByOrderIdAndAfterOperate(String truckOrderId, String afterOperate)
    {
        return cgoTruckOrderRecordMapper.selectLatestByOrderIdAndAfterOperate(truckOrderId, afterOperate);
    }
}
