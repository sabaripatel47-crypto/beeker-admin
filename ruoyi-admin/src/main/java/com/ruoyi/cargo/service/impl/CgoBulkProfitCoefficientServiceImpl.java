package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkProfitCoefficient;
import com.ruoyi.cargo.mapper.CgoBulkProfitCoefficientMapper;
import com.ruoyi.cargo.service.ICgoBulkProfitCoefficientService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 散货直送路程区间与利润系数关系Service业务层处理
 *
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoBulkProfitCoefficientServiceImpl implements ICgoBulkProfitCoefficientService
{
    @Autowired
    private CgoBulkProfitCoefficientMapper cgoBulkProfitCoefficientMapper;

    /**
     * 检查CgoBulkProfitCoefficient中所有系数是否在指定范围内(0-1000000)
     *
     * @param coefficient CgoBulkProfitCoefficient对象
     */
    private void validateCoefficient(CgoBulkProfitCoefficient coefficient) {
        if (coefficient == null) {
            throw new IllegalArgumentException("系数对象不能为空");
        }

        BigDecimal zero = BigDecimal.ZERO;
        BigDecimal max = new BigDecimal("1000000");
        Double maxDouble = 1000000.0;

        if (coefficient.getLeftIntervalValue() != null &&
            (coefficient.getLeftIntervalValue() < 0 ||
             coefficient.getLeftIntervalValue() > maxDouble)) {
            throw new IllegalArgumentException("起始值系数值不合法，必须在0-1000000之间");
        }

        if (coefficient.getRightIntervalValue() != null &&
            (coefficient.getRightIntervalValue() < 0 ||
             coefficient.getRightIntervalValue() > maxDouble)) {
            throw new IllegalArgumentException("结束值系数值不合法，必须在0-1000000之间");
        }

        if (coefficient.getProfitCoefficient() != null &&
            (coefficient.getProfitCoefficient().compareTo(zero) < 0 ||
             coefficient.getProfitCoefficient().compareTo(max) > 0)) {
            throw new IllegalArgumentException("利润系数系数值不合法，必须在0-1000000之间");
        }

        // 检查区间值的合理性：rightIntervalValue应该大于leftIntervalValue
        if (coefficient.getLeftIntervalValue() != null && coefficient.getRightIntervalValue() != null &&
            coefficient.getRightIntervalValue() <= coefficient.getLeftIntervalValue()) {
            throw new IllegalArgumentException("结束值必须大于起始值");
        }
    }

    /**
     * 查询散货直送路程区间与利润系数关系
     *
     * @param id 散货直送路程区间与利润系数关系主键
     * @return 散货直送路程区间与利润系数关系
     */
    @Override
    public CgoBulkProfitCoefficient selectCgoBulkProfitCoefficientById(Long id)
    {
        return cgoBulkProfitCoefficientMapper.selectCgoBulkProfitCoefficientById(id);
    }

    /**
     * 查询散货直送路程区间与利润系数关系列表
     *
     * @param cgoBulkProfitCoefficient 散货直送路程区间与利润系数关系
     * @return 散货直送路程区间与利润系数关系集合
     */
    @Override
    public List<CgoBulkProfitCoefficient> selectCgoBulkProfitCoefficientList(CgoBulkProfitCoefficient cgoBulkProfitCoefficient)
    {
        return cgoBulkProfitCoefficientMapper.selectCgoBulkProfitCoefficientList(cgoBulkProfitCoefficient);
    }

    /**
     * 根据路程距离查询对应的利润系数
     *
     * @param distance 路程距离
     * @return 散货直送路程区间与利润系数关系
     */
    @Override
    public CgoBulkProfitCoefficient selectCgoBulkProfitCoefficientByDistance(Double distance)
    {
        return cgoBulkProfitCoefficientMapper.selectCgoBulkProfitCoefficientByDistance(distance);
    }

    /**
     * 查询所有有效的散货直送路程区间与利润系数关系（按左区间值排序）
     *
     * @return 散货直送路程区间与利润系数关系集合
     */
    @Override
    public List<CgoBulkProfitCoefficient> selectAllValidCgoBulkProfitCoefficient()
    {
        return cgoBulkProfitCoefficientMapper.selectAllValidCgoBulkProfitCoefficient();
    }

    /**
     * 新增散货直送路程区间与利润系数关系
     *
     * @param cgoBulkProfitCoefficient 散货直送路程区间与利润系数关系
     * @return 结果
     */
    @Override
    public int insertCgoBulkProfitCoefficient(CgoBulkProfitCoefficient cgoBulkProfitCoefficient)
    {
        // 检查各个属性是否在指定范围内
        validateCoefficient(cgoBulkProfitCoefficient);

        cgoBulkProfitCoefficient.setCreateTime(DateUtils.getNowDate());
        cgoBulkProfitCoefficient.setIsDeleted(0);
        int result = cgoBulkProfitCoefficientMapper.insertCgoBulkProfitCoefficient(cgoBulkProfitCoefficient);

        // 插入后，重新排序所有数据（按leftIntervalValue排序）
        // 这里不需要手动排序，因为查询时已经按leftIntervalValue排序了

        return result;
    }

    /**
     * 修改散货直送路程区间与利润系数关系
     *
     * @param cgoBulkProfitCoefficient 散货直送路程区间与利润系数关系
     * @return 结果
     */
    @Override
    public int updateCgoBulkProfitCoefficient(CgoBulkProfitCoefficient cgoBulkProfitCoefficient)
    {
        // 检查各个属性是否在指定范围内
        validateCoefficient(cgoBulkProfitCoefficient);

        return cgoBulkProfitCoefficientMapper.updateCgoBulkProfitCoefficient(cgoBulkProfitCoefficient);
    }

    /**
     * 批量删除散货直送路程区间与利润系数关系
     *
     * @param ids 需要删除的散货直送路程区间与利润系数关系主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkProfitCoefficientByIds(Long[] ids)
    {
        return cgoBulkProfitCoefficientMapper.deleteCgoBulkProfitCoefficientByIds(ids);
    }

    /**
     * 删除散货直送路程区间与利润系数关系信息
     *
     * @param id 散货直送路程区间与利润系数关系主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkProfitCoefficientById(Long id)
    {
        return cgoBulkProfitCoefficientMapper.deleteCgoBulkProfitCoefficientById(id);
    }
}

