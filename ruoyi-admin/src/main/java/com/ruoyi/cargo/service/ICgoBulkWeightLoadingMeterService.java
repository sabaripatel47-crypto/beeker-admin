package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkWeightLoadingMeter;

/**
 * 散货weight与loading_meter对应值Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoBulkWeightLoadingMeterService 
{
    /**
     * 查询散货weight与loading_meter对应值
     * 
     * @param id 散货weight与loading_meter对应值主键
     * @return 散货weight与loading_meter对应值
     */
    public CgoBulkWeightLoadingMeter selectCgoBulkWeightLoadingMeterById(Long id);

    /**
     * 查询散货weight与loading_meter对应值列表
     * 
     * @param cgoBulkWeightLoadingMeter 散货weight与loading_meter对应值
     * @return 散货weight与loading_meter对应值集合
     */
    public List<CgoBulkWeightLoadingMeter> selectCgoBulkWeightLoadingMeterList(CgoBulkWeightLoadingMeter cgoBulkWeightLoadingMeter);

    /**
     * 查询所有有效的weight与loading_meter对应值
     * 
     * @return 散货weight与loading_meter对应值集合
     */
    public List<CgoBulkWeightLoadingMeter> selectAllValidCgoBulkWeightLoadingMeter();

    /**
     * 新增散货weight与loading_meter对应值
     * 
     * @param cgoBulkWeightLoadingMeter 散货weight与loading_meter对应值
     * @return 结果
     */
    public int insertCgoBulkWeightLoadingMeter(CgoBulkWeightLoadingMeter cgoBulkWeightLoadingMeter);

    /**
     * 批量新增散货weight与loading_meter对应值
     *
     * @param cgoBulkWeightLoadingMeterList 散货weight与loading_meter对应值列表
     * @return 结果
     */
    public int insertCgoBulkWeightLoadingMeterList(List<CgoBulkWeightLoadingMeter> cgoBulkWeightLoadingMeterList);

    /**
     * 修改散货weight与loading_meter对应值
     * 
     * @param cgoBulkWeightLoadingMeter 散货weight与loading_meter对应值
     * @return 结果
     */
    public int updateCgoBulkWeightLoadingMeter(CgoBulkWeightLoadingMeter cgoBulkWeightLoadingMeter);

    /**
     * 批量删除散货weight与loading_meter对应值
     * 
     * @param ids 需要删除的散货weight与loading_meter对应值主键集合
     * @return 结果
     */
    public int deleteCgoBulkWeightLoadingMeterByIds(Long[] ids);

    /**
     * 删除散货weight与loading_meter对应值信息
     * 
     * @param id 散货weight与loading_meter对应值主键
     * @return 结果
     */
    public int deleteCgoBulkWeightLoadingMeterById(Long id);
}
