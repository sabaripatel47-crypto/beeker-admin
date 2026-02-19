package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkCarTypeCoefficient;
import com.ruoyi.cargo.mapper.CgoBulkCarTypeCoefficientMapper;
import com.ruoyi.cargo.service.ICgoBulkCarTypeCoefficientService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 散货直送车型系数Service业务层处理
 *
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoBulkCarTypeCoefficientServiceImpl implements ICgoBulkCarTypeCoefficientService
{
    @Autowired
    private CgoBulkCarTypeCoefficientMapper cgoBulkCarTypeCoefficientMapper;

    /**
     * 检查CgoBulkCarTypeCoefficient中所有系数是否在指定范围内(0-1000000)
     *
     * @param coefficient CgoBulkCarTypeCoefficient对象
     */
    private void validateCoefficient(CgoBulkCarTypeCoefficient coefficient) {
        if (coefficient == null) {
            throw new IllegalArgumentException("系数对象不能为空");
        }

        BigDecimal zero = BigDecimal.ZERO;
        BigDecimal max = new BigDecimal("1000000");
        Double maxDouble = 1000000.0;

        if (coefficient.getBasePrice() != null &&
            (coefficient.getBasePrice().compareTo(zero) < 0 ||
             coefficient.getBasePrice().compareTo(max) > 0)) {
            throw new IllegalArgumentException("固定价格系数值不合法，必须在0-1000000之间");
        }

        if (coefficient.getWeightThreshold() != null &&
            (coefficient.getWeightThreshold() < 0 ||
             coefficient.getWeightThreshold() > maxDouble)) {
            throw new IllegalArgumentException("重量阈值系数值不合法，必须在0-1000000之间");
        }

        if (coefficient.getLoadingmeterThreshold() != null &&
            (coefficient.getLoadingmeterThreshold().compareTo(zero) < 0 ||
             coefficient.getLoadingmeterThreshold().compareTo(max) > 0)) {
            throw new IllegalArgumentException("loadingmeter阈值系数值不合法，必须在0-1000000之间");
        }

        if (coefficient.getFirstDistanceRange() != null &&
            (coefficient.getFirstDistanceRange().compareTo(zero) < 0 ||
             coefficient.getFirstDistanceRange().compareTo(max) > 0)) {
            throw new IllegalArgumentException("路程价格区间1系数值不合法，必须在0-1000000之间");
        }

        if (coefficient.getSecondDistanceRange() != null &&
            (coefficient.getSecondDistanceRange().compareTo(zero) < 0 ||
             coefficient.getSecondDistanceRange().compareTo(max) > 0)) {
            throw new IllegalArgumentException("路程价格区间2系数值不合法，必须在0-1000000之间");
        }

        if (coefficient.getThirdDistanceRange() != null &&
            (coefficient.getThirdDistanceRange().compareTo(zero) < 0 ||
             coefficient.getThirdDistanceRange().compareTo(max) > 0)) {
            throw new IllegalArgumentException("路程价格区间3系数值不合法，必须在0-1000000之间");
        }
    }

    /**
     * 查询散货直送车型系数
     *
     * @param id 散货直送车型系数主键
     * @return 散货直送车型系数
     */
    @Override
    public CgoBulkCarTypeCoefficient selectCgoBulkCarTypeCoefficientById(Long id)
    {
        return cgoBulkCarTypeCoefficientMapper.selectCgoBulkCarTypeCoefficientById(id);
    }

    /**
     * 查询散货直送车型系数列表
     *
     * @param cgoBulkCarTypeCoefficient 散货直送车型系数
     * @return 散货直送车型系数集合
     */
    @Override
    public List<CgoBulkCarTypeCoefficient> selectCgoBulkCarTypeCoefficientList(CgoBulkCarTypeCoefficient cgoBulkCarTypeCoefficient)
    {
        return cgoBulkCarTypeCoefficientMapper.selectCgoBulkCarTypeCoefficientList(cgoBulkCarTypeCoefficient);
    }

    /**
     * 查询所有有效的散货直送车型系数（按阈值排序）
     *
     * @return 散货直送车型系数集合
     */
    @Override
    public List<CgoBulkCarTypeCoefficient> selectAllValidCgoBulkCarTypeCoefficient()
    {
        return cgoBulkCarTypeCoefficientMapper.selectAllValidCgoBulkCarTypeCoefficient();
    }

    /**
     * 新增散货直送车型系数
     *
     * @param cgoBulkCarTypeCoefficient 散货直送车型系数
     * @return 结果
     */
    @Override
    public int insertCgoBulkCarTypeCoefficient(CgoBulkCarTypeCoefficient cgoBulkCarTypeCoefficient)
    {
        // 检查各个属性是否在指定范围内
        validateCoefficient(cgoBulkCarTypeCoefficient);

        cgoBulkCarTypeCoefficient.setCreateTime(DateUtils.getNowDate());
        cgoBulkCarTypeCoefficient.setIsDeleted(0);
        return cgoBulkCarTypeCoefficientMapper.insertCgoBulkCarTypeCoefficient(cgoBulkCarTypeCoefficient);
    }

    /**
     * 修改散货直送车型系数
     *
     * @param cgoBulkCarTypeCoefficient 散货直送车型系数
     * @return 结果
     */
    @Override
    public int updateCgoBulkCarTypeCoefficient(CgoBulkCarTypeCoefficient cgoBulkCarTypeCoefficient)
    {
        // 检查各个属性是否在指定范围内
        validateCoefficient(cgoBulkCarTypeCoefficient);

        return cgoBulkCarTypeCoefficientMapper.updateCgoBulkCarTypeCoefficient(cgoBulkCarTypeCoefficient);
    }

    /**
     * 批量删除散货直送车型系数
     *
     * @param ids 需要删除的散货直送车型系数主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkCarTypeCoefficientByIds(Long[] ids)
    {
        return cgoBulkCarTypeCoefficientMapper.deleteCgoBulkCarTypeCoefficientByIds(ids);
    }

    /**
     * 删除散货直送车型系数信息
     *
     * @param id 散货直送车型系数主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkCarTypeCoefficientById(Long id)
    {
        return cgoBulkCarTypeCoefficientMapper.deleteCgoBulkCarTypeCoefficientById(id);
    }
}

