package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkLoadingMeter;

/**
 * 散货loadingmeter系数对应extra_price_ratio值Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoBulkLoadingMeterService 
{
    /**
     * 查询散货loadingmeter系数对应extra_price_ratio值
     * 
     * @param id 散货loadingmeter系数对应extra_price_ratio值主键
     * @return 散货loadingmeter系数对应extra_price_ratio值
     */
    public CgoBulkLoadingMeter selectCgoBulkLoadingMeterById(Long id);

    /**
     * 查询散货loadingmeter系数对应extra_price_ratio值列表
     * 
     * @param cgoBulkLoadingMeter 散货loadingmeter系数对应extra_price_ratio值
     * @return 散货loadingmeter系数对应extra_price_ratio值集合
     */
    public List<CgoBulkLoadingMeter> selectCgoBulkLoadingMeterList(CgoBulkLoadingMeter cgoBulkLoadingMeter);

    /**
     * 查询所有有效的loading meter系数
     * 
     * @return 散货loadingmeter系数对应extra_price_ratio值集合
     */
    public List<CgoBulkLoadingMeter> selectAllValidCgoBulkLoadingMeter();

    /**
     * 新增散货loadingmeter系数对应extra_price_ratio值
     * 
     * @param cgoBulkLoadingMeter 散货loadingmeter系数对应extra_price_ratio值
     * @return 结果
     */
    public int insertCgoBulkLoadingMeter(CgoBulkLoadingMeter cgoBulkLoadingMeter);

    /**
     * 修改散货loadingmeter系数对应extra_price_ratio值
     * 
     * @param cgoBulkLoadingMeter 散货loadingmeter系数对应extra_price_ratio值
     * @return 结果
     */
    public int updateCgoBulkLoadingMeter(CgoBulkLoadingMeter cgoBulkLoadingMeter);

    /**
     * 批量删除散货loadingmeter系数对应extra_price_ratio值
     * 
     * @param ids 需要删除的散货loadingmeter系数对应extra_price_ratio值主键集合
     * @return 结果
     */
    public int deleteCgoBulkLoadingMeterByIds(Long[] ids);

    /**
     * 删除散货loadingmeter系数对应extra_price_ratio值信息
     * 
     * @param id 散货loadingmeter系数对应extra_price_ratio值主键
     * @return 结果
     */
    public int deleteCgoBulkLoadingMeterById(Long id);
}
