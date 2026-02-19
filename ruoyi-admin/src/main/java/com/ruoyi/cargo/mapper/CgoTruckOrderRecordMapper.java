package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckOrderRecord;
import io.swagger.annotations.ApiOperation;
import org.apache.ibatis.annotations.Param;

/**
 * 集卡订单操作记录Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoTruckOrderRecordMapper 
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
     * 删除集卡订单操作记录
     * 
     * @param id 集卡订单操作记录主键
     * @return 结果
     */
    public int deleteCgoTruckOrderRecordById(Long id);

    /**
     * 批量删除集卡订单操作记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoTruckOrderRecordByIds(Long[] ids);

    /**
     * 根据订单ID与状态查询最新一条记录
     *
     * @param truckOrderId 订单ID
     * @param afterOperate 订单状态
     * @return 最新一条匹配记录
     */
    public CgoTruckOrderRecord selectLatestByOrderIdAndAfterOperate(@Param("truckOrderId") String truckOrderId, @Param("afterOperate") String afterOperate);
}
