package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;
import java.util.List;

import com.ruoyi.cargo.domain.CgoBulkKmCoefficient;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoTruckKmCoefficientMapper;
import com.ruoyi.cargo.domain.CgoTruckKmCoefficient;
import com.ruoyi.cargo.service.ICgoTruckKmCoefficientService;

/**
 * 公里系数规则Service业务层处理
 * 
 * @author A1
 * @date 2025-09-20
 */
@Service
public class CgoTruckKmCoefficientServiceImpl implements ICgoTruckKmCoefficientService 
{
    @Autowired
    private CgoTruckKmCoefficientMapper cgoTruckKmCoefficientMapper;

    /**
     * 检查所有BigDecimal属性是否在有效范围内
     *
     * @param coefficient 散货公里系数对象
     * @return true 表示所有属性都在有效范围内，false 表示有属性超出有效范围
     */
    private boolean areAllBigDecimalAttributesInRange(CgoTruckKmCoefficient coefficient) {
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
            throw new IllegalArgumentException("CoefficientRangeStart系数不合法");
        }

        return true;
    }

    /**
     * 查询公里系数规则
     * 
     * @param id 公里系数规则主键
     * @return 公里系数规则
     */
    @Override
    public CgoTruckKmCoefficient selectCgoTruckKmCoefficientById(Long id)
    {
        return cgoTruckKmCoefficientMapper.selectCgoTruckKmCoefficientById(id);
    }

    /**
     * 查询公里系数规则列表
     * 
     * @param cgoTruckKmCoefficient 公里系数规则
     * @return 公里系数规则
     */
    @Override
    public List<CgoTruckKmCoefficient> selectCgoTruckKmCoefficientList(CgoTruckKmCoefficient cgoTruckKmCoefficient)
    {
        return cgoTruckKmCoefficientMapper.selectCgoTruckKmCoefficientList(cgoTruckKmCoefficient);
    }

    /**
     * 新增公里系数规则
     * 
     * @param cgoTruckKmCoefficient 公里系数规则
     * @return 结果
     */
    @Override
    public int insertCgoTruckKmCoefficient(CgoTruckKmCoefficient cgoTruckKmCoefficient)
    {
        // 检查所有BigDecimal属性
        areAllBigDecimalAttributesInRange(cgoTruckKmCoefficient);

        cgoTruckKmCoefficient.setCreateTime(DateUtils.getNowDate());
        cgoTruckKmCoefficient.setUpdateTime(DateUtils.getNowDate());
        cgoTruckKmCoefficient.setIsDeleted(0L);
        return cgoTruckKmCoefficientMapper.insertCgoTruckKmCoefficient(cgoTruckKmCoefficient);
    }

    /**
     * 修改公里系数规则
     * 
     * @param cgoTruckKmCoefficient 公里系数规则
     * @return 结果
     */
    @Override
    public int updateCgoTruckKmCoefficient(CgoTruckKmCoefficient cgoTruckKmCoefficient)
    {
        // 检查所有BigDecimal属性
        areAllBigDecimalAttributesInRange(cgoTruckKmCoefficient);

        cgoTruckKmCoefficient.setUpdateTime(DateUtils.getNowDate());
        return cgoTruckKmCoefficientMapper.updateCgoTruckKmCoefficient(cgoTruckKmCoefficient);
    }

    /**
     * 批量删除公里系数规则
     * 
     * @param ids 需要删除的公里系数规则主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckKmCoefficientByIds(Long[] ids)
    {
        return cgoTruckKmCoefficientMapper.deleteCgoTruckKmCoefficientByIds(ids);
    }

    /**
     * 删除公里系数规则信息
     * 
     * @param id 公里系数规则主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckKmCoefficientById(Long id)
    {
        return cgoTruckKmCoefficientMapper.deleteCgoTruckKmCoefficientById(id);
    }
}
