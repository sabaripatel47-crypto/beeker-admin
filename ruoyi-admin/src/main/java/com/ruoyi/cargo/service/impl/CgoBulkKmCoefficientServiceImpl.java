package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;
import java.util.List;

import com.ruoyi.cargo.domain.CgoTruckCountryCoefficient;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoBulkKmCoefficientMapper;
import com.ruoyi.cargo.domain.CgoBulkKmCoefficient;
import com.ruoyi.cargo.service.ICgoBulkKmCoefficientService;

/**
 * 散货公里系数Service业务层处理
 * 
 * @author A1
 * @date 2025-01-27
 */
@Service
public class CgoBulkKmCoefficientServiceImpl implements ICgoBulkKmCoefficientService 
{
    @Autowired
    private CgoBulkKmCoefficientMapper cgoBulkKmCoefficientMapper;

    /**
     * 检查所有BigDecimal属性是否在有效范围内
     *
     * @param coefficient 散货公里系数对象
     * @return true 表示所有属性都在有效范围内，false 表示有属性超出有效范围
     */
    private boolean areAllBigDecimalAttributesInRange(CgoBulkKmCoefficient coefficient) {
        if (coefficient == null) {
            return false;
        }

        if(coefficient.getCoefficientRangeStart().compareTo(coefficient.getCoefficientRangeEnd()) >= 0){
            throw new IllegalArgumentException("区间起始值不能大于等于结束值");
        }

        // 定义范围边界
        BigDecimal zero = BigDecimal.ZERO;
        BigDecimal max = new BigDecimal("1000000");

        // 检查每个BigDecimal属性
        if (coefficient.getCoefficientRangeStart() != null &&
                (coefficient.getCoefficientRangeStart().compareTo(zero) < 0 || coefficient.getCoefficientRangeStart().compareTo(max) > 0)) {
            throw new IllegalArgumentException("CoefficientRangeStart系数不合法");
        }

        if (coefficient.getCoefficientRangeEnd() != null &&
                (coefficient.getCoefficientRangeEnd().compareTo(zero) < 0 || coefficient.getCoefficientRangeEnd().compareTo(max) > 0)) {
            throw new IllegalArgumentException("CoefficientRangeEnd系数不合法");
        }

        return true;
    }

    /**
     * 查询散货公里系数
     * 
     * @param id 散货公里系数主键
     * @return 散货公里系数
     */
    @Override
    public CgoBulkKmCoefficient selectCgoBulkKmCoefficientById(Long id)
    {
        return cgoBulkKmCoefficientMapper.selectCgoBulkKmCoefficientById(id);
    }

    /**
     * 查询散货公里系数列表
     * 
     * @param cgoBulkKmCoefficient 散货公里系数
     * @return 散货公里系数
     */
    @Override
    public List<CgoBulkKmCoefficient> selectCgoBulkKmCoefficientList(CgoBulkKmCoefficient cgoBulkKmCoefficient)
    {
        return cgoBulkKmCoefficientMapper.selectCgoBulkKmCoefficientList(cgoBulkKmCoefficient);
    }

    /**
     * 获取第一个有效的散货公里系数
     * 
     * @return 散货公里系数
     */
    @Override
    public CgoBulkKmCoefficient selectFirstValidCgoBulkKmCoefficient()
    {
        return cgoBulkKmCoefficientMapper.selectFirstValidCgoBulkKmCoefficient();
    }

    /**
     * 新增散货公里系数
     * 
     * @param cgoBulkKmCoefficient 散货公里系数
     * @return 结果
     */
    @Override
    public int insertCgoBulkKmCoefficient(CgoBulkKmCoefficient cgoBulkKmCoefficient)
    {
        // 检查所有BigDecimal属性是否在有效范围内
        areAllBigDecimalAttributesInRange(cgoBulkKmCoefficient);

        cgoBulkKmCoefficient.setCreateTime(DateUtils.getNowDate());
        cgoBulkKmCoefficient.setIsDeleted(0);
        return cgoBulkKmCoefficientMapper.insertCgoBulkKmCoefficient(cgoBulkKmCoefficient);
    }

    /**
     * 修改散货公里系数
     * 
     * @param cgoBulkKmCoefficient 散货公里系数
     * @return 结果
     */
    @Override
    public int updateCgoBulkKmCoefficient(CgoBulkKmCoefficient cgoBulkKmCoefficient)
    {
        // 检查所有BigDecimal属性是否在有效范围内
        areAllBigDecimalAttributesInRange(cgoBulkKmCoefficient);

        cgoBulkKmCoefficient.setUpdateTime(DateUtils.getNowDate());
        return cgoBulkKmCoefficientMapper.updateCgoBulkKmCoefficient(cgoBulkKmCoefficient);
    }

    /**
     * 批量删除散货公里系数
     * 
     * @param ids 需要删除的散货公里系数主键集合
     * @return 结果
     */
    @Override
    public int deleteCgoBulkKmCoefficientByIds(Long[] ids)
    {
        return cgoBulkKmCoefficientMapper.deleteCgoBulkKmCoefficientByIds(ids);
    }

    /**
     * 删除散货公里系数信息
     * 
     * @param id 散货公里系数主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkKmCoefficientById(Long id)
    {
        return cgoBulkKmCoefficientMapper.deleteCgoBulkKmCoefficientById(id);
    }
}
