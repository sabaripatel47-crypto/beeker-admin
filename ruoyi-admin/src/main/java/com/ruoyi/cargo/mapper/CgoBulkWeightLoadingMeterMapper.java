package com.ruoyi.cargo.mapper;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkWeightLoadingMeter;
import org.apache.ibatis.annotations.Param;

/**
 * 散货weight与loading_meter对应值Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkWeightLoadingMeterMapper 
{
    /**
     * 查询散货weight与loading_meter对应值
     * 
     * @param id 散货weight与loading_meter对应值主键
     * @return 散货weight与loading_meter对应值
     */
    public CgoBulkWeightLoadingMeter selectCgoBulkWeightLoadingMeterById(Long id);

    /**
     * 查询最大weight值
     *
     * @return 最大weight
     */
    public Double selectMaxWeight();

    /**
     * 查询散货weight与loading_meter对应值列表
     * 
     * @param cgoBulkWeightLoadingMeter 散货weight与loading_meter对应值
     * @return 散货weight与loading_meter对应值集合
     */
    public List<CgoBulkWeightLoadingMeter> selectCgoBulkWeightLoadingMeterList(CgoBulkWeightLoadingMeter cgoBulkWeightLoadingMeter);

    /**
     * 根据重量和loading meter查询对应的值（左闭右开区间，求和到右边界）
     * 
     * @param weight 重量
     * @param loadingMeter loading meter
     * @return 对应值
     */
    public BigDecimal selectValueByWeightAndLoadingMeter(@Param("weight") Double weight, @Param("loadingMeter") Double loadingMeter);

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
     * 新增散货weight与loading_meter对应值
     *
     * @param cgoBulkWeightLoadingMeterList 散货weight与loading_meter对应值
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
     * 删除散货weight与loading_meter对应值
     * 
     * @param id 散货weight与loading_meter对应值主键
     * @return 结果
     */
    public int deleteCgoBulkWeightLoadingMeterById(Long id);

    /**
     * 批量删除散货weight与loading_meter对应值
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkWeightLoadingMeterByIds(Long[] ids);

}
