package com.ruoyi.cargo.mapper;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkLoadingMeter;
import org.apache.ibatis.annotations.Param;

/**
 * 散货loadingmeter系数对应extra_price_ratio值Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkLoadingMeterMapper 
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
     * 根据loading meter值查询对应的额外价格系数（左闭右开区间，求和到右边界）
     * 
     * @param loadingMeter loading meter值
     * @return 额外价格系数
     */
    public BigDecimal selectExtraPriceRatioByLoadingMeter(@Param("loadingMeter") Double loadingMeter);

    /**
     * 查询最大loading meter值
     *
     * @return 最大loading meter
     */
    public Double selectMaxLoadingMeter();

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
     * 删除散货loadingmeter系数对应extra_price_ratio值
     * 
     * @param id 散货loadingmeter系数对应extra_price_ratio值主键
     * @return 结果
     */
    public int deleteCgoBulkLoadingMeterById(Long id);

    /**
     * 批量删除散货loadingmeter系数对应extra_price_ratio值
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkLoadingMeterByIds(Long[] ids);
}
