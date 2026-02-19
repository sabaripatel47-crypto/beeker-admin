package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkCargoDetail;

/**
 * 散货货物信息Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkCargoDetailMapper 
{
    /**
     * 查询散货货物信息
     * 
     * @param id 散货货物信息主键
     * @return 散货货物信息
     */
    public CgoBulkCargoDetail selectCgoBulkCargoDetailById(Long id);

    /**
     * 查询散货货物信息列表
     * 
     * @param cgoBulkCargoDetail 散货货物信息
     * @return 散货货物信息集合
     */
    public List<CgoBulkCargoDetail> selectCgoBulkCargoDetailList(CgoBulkCargoDetail cgoBulkCargoDetail);

    /**
     * 新增散货货物信息
     * 
     * @param cgoBulkCargoDetail 散货货物信息
     * @return 结果
     */
    public int insertCgoBulkCargoDetail(CgoBulkCargoDetail cgoBulkCargoDetail);

    /**
     * 修改散货货物信息
     * 
     * @param cgoBulkCargoDetail 散货货物信息
     * @return 结果
     */
    public int updateCgoBulkCargoDetail(CgoBulkCargoDetail cgoBulkCargoDetail);

    /**
     * 删除散货货物信息
     * 
     * @param id 散货货物信息主键
     * @return 结果
     */
    public int deleteCgoBulkCargoDetailById(Long id);

    /**
     * 批量删除散货货物信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkCargoDetailByIds(Long[] ids);

    /**
     * 根据订单ID查询散货货物信息列表
     * 
     * @param bulkOrderId 订单ID
     * @return 散货货物信息集合
     */
    public List<CgoBulkCargoDetail> selectCgoBulkCargoDetailByOrderId(String bulkOrderId);

    /**
     * 根据多个订单ID批量查询散货货物信息列表
     * 
     * @param bulkOrderIds 订单ID列表
     * @return 散货货物信息集合
     */
    public List<CgoBulkCargoDetail> selectCgoBulkCargoDetailByOrderIds(List<String> bulkOrderIds);


    /**
     * 批量插入散货货物信息
     * 
     * @param cargoDetailList 货物信息列表
     * @return 结果
     */
    public int batchInsertCgoBulkCargoDetail(List<CgoBulkCargoDetail> cargoDetailList);
}
