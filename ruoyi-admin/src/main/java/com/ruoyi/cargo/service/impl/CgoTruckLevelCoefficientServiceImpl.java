package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;
import java.util.List;

import com.ruoyi.cargo.domain.CgoBulkLevelCoefficient;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoTruckLevelCoefficientMapper;
import com.ruoyi.cargo.domain.CgoTruckLevelCoefficient;
import com.ruoyi.cargo.service.ICgoTruckLevelCoefficientService;

/**
 * 客户级别与利润系数Service业务层处理
 * 
 * @author A1
 * @date 2025-09-20
 */
@Service
public class CgoTruckLevelCoefficientServiceImpl implements ICgoTruckLevelCoefficientService 
{
    @Autowired
    private CgoTruckLevelCoefficientMapper cgoTruckLevelCoefficientMapper;

    /**
     * 检查所有BigDecimal属性是否在指定范围内
     *
     * @param coefficient 散货等级系数对象
     * @return true 表示所有属性都在指定范围内，false 表示有属性超出范围
     */
    private boolean areAllBigDecimalAttributesInRange(CgoTruckLevelCoefficient coefficient) {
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
     * 查询客户级别与利润系数
     * 
     * @param id 客户级别与利润系数主键
     * @return 客户级别与利润系数
     */
    @Override
    public CgoTruckLevelCoefficient selectCgoTruckLevelCoefficientById(Long id)
    {
        return cgoTruckLevelCoefficientMapper.selectCgoTruckLevelCoefficientById(id);
    }

    /**
     * 查询客户级别与利润系数列表
     * 
     * @param cgoTruckLevelCoefficient 客户级别与利润系数
     * @return 客户级别与利润系数
     */
    @Override
    public List<CgoTruckLevelCoefficient> selectCgoTruckLevelCoefficientList(CgoTruckLevelCoefficient cgoTruckLevelCoefficient)
    {
        return cgoTruckLevelCoefficientMapper.selectCgoTruckLevelCoefficientList(cgoTruckLevelCoefficient);
    }

    /**
     * 新增客户级别与利润系数
     * 
     * @param cgoTruckLevelCoefficient 客户级别与利润系数
     * @return 结果
     */
    @Override
    public int insertCgoTruckLevelCoefficient(CgoTruckLevelCoefficient cgoTruckLevelCoefficient)
    {
        // 检查所有BigDecimal属性是否在指定范围内
        areAllBigDecimalAttributesInRange(cgoTruckLevelCoefficient);

        cgoTruckLevelCoefficient.setCreateTime(DateUtils.getNowDate());
        cgoTruckLevelCoefficient.setUpdateTime(DateUtils.getNowDate());
        cgoTruckLevelCoefficient.setIsDeleted(0L);
        return cgoTruckLevelCoefficientMapper.insertCgoTruckLevelCoefficient(cgoTruckLevelCoefficient);
    }

    /**
     * 修改客户级别与利润系数
     * 
     * @param cgoTruckLevelCoefficient 客户级别与利润系数
     * @return 结果
     */
    @Override
    public int updateCgoTruckLevelCoefficient(CgoTruckLevelCoefficient cgoTruckLevelCoefficient)
    {
        // 检查所有BigDecimal属性是否在指定范围内
        areAllBigDecimalAttributesInRange(cgoTruckLevelCoefficient);

        cgoTruckLevelCoefficient.setUpdateTime(DateUtils.getNowDate());
        return cgoTruckLevelCoefficientMapper.updateCgoTruckLevelCoefficient(cgoTruckLevelCoefficient);
    }

    /**
     * 批量删除客户级别与利润系数
     * 
     * @param ids 需要删除的客户级别与利润系数主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckLevelCoefficientByIds(Long[] ids)
    {
        return cgoTruckLevelCoefficientMapper.deleteCgoTruckLevelCoefficientByIds(ids);
    }

    /**
     * 删除客户级别与利润系数信息
     * 
     * @param id 客户级别与利润系数主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckLevelCoefficientById(Long id)
    {
        return cgoTruckLevelCoefficientMapper.deleteCgoTruckLevelCoefficientById(id);
    }
}
