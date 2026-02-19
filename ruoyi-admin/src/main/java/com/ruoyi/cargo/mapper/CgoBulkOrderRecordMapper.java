package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkOrderRecord;
import org.apache.ibatis.annotations.Param;

/**
 * 散货订单操作记录Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkOrderRecordMapper 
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
     * 删除散货订单操作记录
     * 
     * @param id 散货订单操作记录主键
     * @return 结果
     */
    public int deleteCgoBulkOrderRecordById(Long id);

    /**
     * 批量删除散货订单操作记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkOrderRecordByIds(Long[] ids);

    /**
     * 根据订单ID与状态查询最新一条记录
     *
     * @param bulkOrderId 订单ID
     * @param afterOperate 订单状态
     * @return 最新一条匹配记录
     */
    public CgoBulkOrderRecord selectLatestByOrderIdAndAfterOperate(@Param("bulkOrderId") String bulkOrderId, @Param("afterOperate") String afterOperate);
}
