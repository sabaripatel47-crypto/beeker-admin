package com.ruoyi.cargo.mapper;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkLevelCoefficient;
import org.apache.ibatis.annotations.Param;

/**
 * 散货等级系数Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkLevelCoefficientMapper 
{
    /**
     * 查询散货等级系数
     * 
     * @param id 散货等级系数主键
     * @return 散货等级系数
     */
    public CgoBulkLevelCoefficient selectCgoBulkLevelCoefficientById(Long id);

    /**
     * 查询散货等级系数列表
     * 
     * @param cgoBulkLevelCoefficient 散货等级系数
     * @return 散货等级系数集合
     */
    public List<CgoBulkLevelCoefficient> selectCgoBulkLevelCoefficientList(CgoBulkLevelCoefficient cgoBulkLevelCoefficient);

    /**
     * 根据客户等级查询利润系数
     * 
     * @param customerLevel 客户等级
     * @return 利润系数
     */
    public BigDecimal selectProfitCoefficientByCustomerLevel(@Param("customerLevel") String customerLevel);

    /**
     * 新增散货等级系数
     * 
     * @param cgoBulkLevelCoefficient 散货等级系数
     * @return 结果
     */
    public int insertCgoBulkLevelCoefficient(CgoBulkLevelCoefficient cgoBulkLevelCoefficient);

    /**
     * 修改散货等级系数
     * 
     * @param cgoBulkLevelCoefficient 散货等级系数
     * @return 结果
     */
    public int updateCgoBulkLevelCoefficient(CgoBulkLevelCoefficient cgoBulkLevelCoefficient);

    /**
     * 删除散货等级系数
     * 
     * @param id 散货等级系数主键
     * @return 结果
     */
    public int deleteCgoBulkLevelCoefficientById(Long id);

    /**
     * 批量删除散货等级系数
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkLevelCoefficientByIds(Long[] ids);
}
