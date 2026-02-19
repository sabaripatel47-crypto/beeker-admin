package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;
import java.util.List;

import com.ruoyi.cargo.domain.CgoBulkCountryCoefficient;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoBulkLevelCoefficientMapper;
import com.ruoyi.cargo.domain.CgoBulkLevelCoefficient;
import com.ruoyi.cargo.service.ICgoBulkLevelCoefficientService;

/**
 * 散货等级系数Service业务层处理
 * 
 * @author A1
 * @date 2025-01-27
 */
@Service
public class CgoBulkLevelCoefficientServiceImpl implements ICgoBulkLevelCoefficientService 
{
    @Autowired
    private CgoBulkLevelCoefficientMapper cgoBulkLevelCoefficientMapper;

    /**
     * 检查所有BigDecimal属性是否在指定范围内
     *
     * @param coefficient 散货等级系数对象
     * @return true 表示所有属性都在指定范围内，false 表示有属性超出范围
     */
    private boolean areAllBigDecimalAttributesInRange(CgoBulkLevelCoefficient coefficient) {
        if (coefficient == null) {
            return false;
        }

        // 定义范围边界
        BigDecimal zero = BigDecimal.ZERO;
        BigDecimal max = new BigDecimal("1000000");

        // 检查每个BigDecimal属性
        if (coefficient.getProfitCoefficient() != null &&
                (coefficient.getProfitCoefficient().compareTo(zero) < 0 || coefficient.getProfitCoefficient().compareTo(max) > 0)) {
            throw new IllegalArgumentException("ProfitCoefficient系数不合法");
        }

        return true;
    }

    /**
     * 查询散货等级系数
     * 
     * @param id 散货等级系数主键
     * @return 散货等级系数
     */
    @Override
    public CgoBulkLevelCoefficient selectCgoBulkLevelCoefficientById(Long id)
    {
        return cgoBulkLevelCoefficientMapper.selectCgoBulkLevelCoefficientById(id);
    }

    /**
     * 查询散货等级系数列表
     * 
     * @param cgoBulkLevelCoefficient 散货等级系数
     * @return 散货等级系数
     */
    @Override
    public List<CgoBulkLevelCoefficient> selectCgoBulkLevelCoefficientList(CgoBulkLevelCoefficient cgoBulkLevelCoefficient)
    {
        return cgoBulkLevelCoefficientMapper.selectCgoBulkLevelCoefficientList(cgoBulkLevelCoefficient);
    }

    /**
     * 根据客户等级查询利润系数
     * 
     * @param customerLevel 客户等级
     * @return 利润系数
     */
    @Override
    public BigDecimal selectProfitCoefficientByCustomerLevel(String customerLevel)
    {
        return cgoBulkLevelCoefficientMapper.selectProfitCoefficientByCustomerLevel(customerLevel);
    }

    /**
     * 新增散货等级系数
     * 
     * @param cgoBulkLevelCoefficient 散货等级系数
     * @return 结果
     */
    @Override
    public int insertCgoBulkLevelCoefficient(CgoBulkLevelCoefficient cgoBulkLevelCoefficient)
    {
        // 检查所有属性是否合法
        areAllBigDecimalAttributesInRange(cgoBulkLevelCoefficient);

        cgoBulkLevelCoefficient.setCreateTime(DateUtils.getNowDate());
        cgoBulkLevelCoefficient.setIsDeleted(0);
        return cgoBulkLevelCoefficientMapper.insertCgoBulkLevelCoefficient(cgoBulkLevelCoefficient);
    }

    /**
     * 修改散货等级系数
     * 
     * @param cgoBulkLevelCoefficient 散货等级系数
     * @return 结果
     */
    @Override
    public int updateCgoBulkLevelCoefficient(CgoBulkLevelCoefficient cgoBulkLevelCoefficient)
    {
        // 检查所有属性是否合法
        areAllBigDecimalAttributesInRange(cgoBulkLevelCoefficient);

        cgoBulkLevelCoefficient.setUpdateTime(DateUtils.getNowDate());
        return cgoBulkLevelCoefficientMapper.updateCgoBulkLevelCoefficient(cgoBulkLevelCoefficient);
    }

    /**
     * 批量删除散货等级系数
     * 
     * @param ids 需要删除的散货等级系数主键集合
     * @return 结果
     */
    @Override
    public int deleteCgoBulkLevelCoefficientByIds(Long[] ids)
    {
        return cgoBulkLevelCoefficientMapper.deleteCgoBulkLevelCoefficientByIds(ids);
    }

    /**
     * 删除散货等级系数信息
     * 
     * @param id 散货等级系数主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkLevelCoefficientById(Long id)
    {
        return cgoBulkLevelCoefficientMapper.deleteCgoBulkLevelCoefficientById(id);
    }
}
