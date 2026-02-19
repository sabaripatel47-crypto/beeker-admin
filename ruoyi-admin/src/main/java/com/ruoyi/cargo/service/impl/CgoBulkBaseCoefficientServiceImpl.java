package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkBaseCoefficient;
import com.ruoyi.cargo.mapper.CgoBulkBaseCoefficientMapper;
import com.ruoyi.cargo.service.ICgoBulkBaseCoefficientService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 散货基础价格系数Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoBulkBaseCoefficientServiceImpl implements ICgoBulkBaseCoefficientService 
{
    @Autowired
    private CgoBulkBaseCoefficientMapper cgoBulkBaseCoefficientMapper;

    /**
     * 检查CgoBulkBaseCoefficient中所有BigDecimal属性是否在指定范围内(0-1000000)
     * 
     * @param coefficient CgoBulkBaseCoefficient对象
     * @return 检查结果，true表示所有属性都在范围内，false表示有属性超出范围
     */
    public boolean areAllAttributesInRange(CgoBulkBaseCoefficient coefficient) {
        if (coefficient == null) {
            return false;
        }
        
        // 检查各个BigDecimal属性是否在0到1000000之间
        BigDecimal zero = BigDecimal.ZERO;
        BigDecimal max = new BigDecimal("1000000");
        
        if (coefficient.getBaseExtraPrice() != null && 
            (coefficient.getBaseExtraPrice().compareTo(zero) < 0 || 
             coefficient.getBaseExtraPrice().compareTo(max) > 0)) {
            throw new IllegalArgumentException("baseExtraPrice系数值不合法");
        }
        
        if (coefficient.getLowestPriceThreshold() != null && 
            (coefficient.getLowestPriceThreshold().compareTo(zero) < 0 || 
             coefficient.getLowestPriceThreshold().compareTo(max) > 0)) {
            throw new IllegalArgumentException("lowestPriceThreshold系数值不合法");
        }
        
        if (coefficient.getPremiumExtraPrice() != null && 
            (coefficient.getPremiumExtraPrice().compareTo(zero) < 0 || 
             coefficient.getPremiumExtraPrice().compareTo(max) > 0)) {
            throw new IllegalArgumentException("premiumExtraPrice系数值不合法");
        }
        
        if (coefficient.getExtraPricePerKm() != null && 
            (coefficient.getExtraPricePerKm().compareTo(zero) < 0 || 
             coefficient.getExtraPricePerKm().compareTo(max) > 0)) {
            throw new IllegalArgumentException("extraPricePerKm系数值不合法");
        }
        
        if (coefficient.getPricePerKm() != null && 
            (coefficient.getPricePerKm().compareTo(zero) < 0 || 
             coefficient.getPricePerKm().compareTo(max) > 0)) {
            throw new IllegalArgumentException("pricePerKm系数值不合法");
        }
        
        if (coefficient.getPriceBase() != null &&
            (coefficient.getPriceBase().compareTo(zero) < 0 || 
             coefficient.getPriceBase().compareTo(max) > 0)) {
            throw new IllegalArgumentException("priceBase系数值不合法");
        }
        
        if (coefficient.getBaseMileage() != null && 
            (coefficient.getBaseMileage().compareTo(zero) < 0 || 
             coefficient.getBaseMileage().compareTo(max) > 0)) {
            throw new IllegalArgumentException("baseMileage系数值不合法");
        }
        
        return true;
    }

    /**
     * 查询散货基础价格系数
     * 
     * @param id 散货基础价格系数主键
     * @return 散货基础价格系数
     */
    @Override
    public CgoBulkBaseCoefficient selectCgoBulkBaseCoefficientById(Long id)
    {
        return cgoBulkBaseCoefficientMapper.selectCgoBulkBaseCoefficientById(id);
    }

    /**
     * 查询散货基础价格系数列表
     * 
     * @param cgoBulkBaseCoefficient 散货基础价格系数
     * @return 散货基础价格系数
     */
    @Override
    public List<CgoBulkBaseCoefficient> selectCgoBulkBaseCoefficientList(CgoBulkBaseCoefficient cgoBulkBaseCoefficient)
    {
        return cgoBulkBaseCoefficientMapper.selectCgoBulkBaseCoefficientList(cgoBulkBaseCoefficient);
    }

    /**
     * 获取第一个有效的散货基础价格系数
     * 
     * @return 散货基础价格系数
     */
    @Override
    public CgoBulkBaseCoefficient selectFirstValidCgoBulkBaseCoefficient()
    {
        return cgoBulkBaseCoefficientMapper.selectFirstValidCgoBulkBaseCoefficient();
    }

    /**
     * 新增散货基础价格系数
     * 
     * @param cgoBulkBaseCoefficient 散货基础价格系数
     * @return 结果
     */
    @Override
    public int insertCgoBulkBaseCoefficient(CgoBulkBaseCoefficient cgoBulkBaseCoefficient)
    {
        // 检查各个属性是否在指定范围内
        areAllAttributesInRange(cgoBulkBaseCoefficient);

        cgoBulkBaseCoefficient.setCreateTime(DateUtils.getNowDate());
        return cgoBulkBaseCoefficientMapper.insertCgoBulkBaseCoefficient(cgoBulkBaseCoefficient);
    }

    /**
     * 修改散货基础价格系数
     * 
     * @param cgoBulkBaseCoefficient 散货基础价格系数
     * @return 结果
     */
    @Override
    public int updateCgoBulkBaseCoefficient(CgoBulkBaseCoefficient cgoBulkBaseCoefficient)
    {
        // 检查各个属性是否在指定范围内
        areAllAttributesInRange(cgoBulkBaseCoefficient);

        return cgoBulkBaseCoefficientMapper.updateCgoBulkBaseCoefficient(cgoBulkBaseCoefficient);
    }

    /**
     * 批量删除散货基础价格系数
     * 
     * @param ids 需要删除的散货基础价格系数主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkBaseCoefficientByIds(Long[] ids)
    {
        return cgoBulkBaseCoefficientMapper.deleteCgoBulkBaseCoefficientByIds(ids);
    }

    /**
     * 删除散货基础价格系数信息
     * 
     * @param id 散货基础价格系数主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkBaseCoefficientById(Long id)
    {
        return cgoBulkBaseCoefficientMapper.deleteCgoBulkBaseCoefficientById(id);
    }
}
