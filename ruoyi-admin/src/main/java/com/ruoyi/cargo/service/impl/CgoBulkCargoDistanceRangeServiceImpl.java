package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkCargoDistanceRange;
import com.ruoyi.cargo.mapper.CgoBulkCargoDistanceRangeMapper;
import com.ruoyi.cargo.service.ICgoBulkCargoDistanceRangeService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 散货直送路程区间货车系数Service业务层处理
 *
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoBulkCargoDistanceRangeServiceImpl implements ICgoBulkCargoDistanceRangeService
{
    @Autowired
    private CgoBulkCargoDistanceRangeMapper cgoBulkCargoDistanceRangeMapper;

    /**
     * 检查CgoBulkCargoDistanceRange中所有系数是否在指定范围内(0-1000000)
     *
     * @param range CgoBulkCargoDistanceRange对象
     */
    private void validateCoefficient(CgoBulkCargoDistanceRange range) {
        if (range == null) {
            throw new IllegalArgumentException("系数对象不能为空");
        }

        Double max = 1000000.0;
        BigDecimal maxDecimal = new BigDecimal("1000000");

        if (range.getIntervalValueFirst() != null &&
            (range.getIntervalValueFirst() < 0 ||
             range.getIntervalValueFirst() > max)) {
            throw new IllegalArgumentException("路程价格切换点1系数值不合法，必须在0-1000000之间");
        }

        if (range.getIntervalValueSecond() != null &&
            (range.getIntervalValueSecond() < 0 ||
             range.getIntervalValueSecond() > max)) {
            throw new IllegalArgumentException("路程价格切换点2系数值不合法，必须在0-1000000之间");
        }

        if (range.getStartPrice() != null &&
            (range.getStartPrice().compareTo(BigDecimal.ZERO) < 0 ||
             range.getStartPrice().compareTo(maxDecimal) > 0)) {
            throw new IllegalArgumentException("起步价系数值不合法，必须在0-1000000之间");
        }

        // 检查区间值的合理性：intervalValueSecond应该大于intervalValueFirst
        if (range.getIntervalValueFirst() != null && range.getIntervalValueSecond() != null &&
            range.getIntervalValueSecond() <= range.getIntervalValueFirst()) {
            throw new IllegalArgumentException("路程价格切换点2系数值必须大于路程价格切换点1系数值");
        }
    }

    /**
     * 查询散货直送路程区间货车系数
     *
     * @param id 散货直送路程区间货车系数主键
     * @return 散货直送路程区间货车系数
     */
    @Override
    public CgoBulkCargoDistanceRange selectCgoBulkCargoDistanceRangeById(Long id)
    {
        return cgoBulkCargoDistanceRangeMapper.selectCgoBulkCargoDistanceRangeById(id);
    }

    /**
     * 查询散货直送路程区间货车系数列表
     *
     * @param cgoBulkCargoDistanceRange 散货直送路程区间货车系数
     * @return 散货直送路程区间货车系数集合
     */
    @Override
    public List<CgoBulkCargoDistanceRange> selectCgoBulkCargoDistanceRangeList(CgoBulkCargoDistanceRange cgoBulkCargoDistanceRange)
    {
        return cgoBulkCargoDistanceRangeMapper.selectCgoBulkCargoDistanceRangeList(cgoBulkCargoDistanceRange);
    }

    /**
     * 获取第一个有效的散货直送路程区间货车系数
     *
     * @return 散货直送路程区间货车系数
     */
    @Override
    public CgoBulkCargoDistanceRange selectFirstValidCgoBulkCargoDistanceRange()
    {
        return cgoBulkCargoDistanceRangeMapper.selectFirstValidCgoBulkCargoDistanceRange();
    }

    /**
     * 新增散货直送路程区间货车系数
     *
     * @param cgoBulkCargoDistanceRange 散货直送路程区间货车系数
     * @return 结果
     */
    @Override
    public int insertCgoBulkCargoDistanceRange(CgoBulkCargoDistanceRange cgoBulkCargoDistanceRange)
    {
        // 检查各个属性是否在指定范围内
        validateCoefficient(cgoBulkCargoDistanceRange);

        cgoBulkCargoDistanceRange.setCreateTime(DateUtils.getNowDate());
        cgoBulkCargoDistanceRange.setIsDeleted(0);
        return cgoBulkCargoDistanceRangeMapper.insertCgoBulkCargoDistanceRange(cgoBulkCargoDistanceRange);
    }

    /**
     * 修改散货直送路程区间货车系数
     *
     * @param cgoBulkCargoDistanceRange 散货直送路程区间货车系数
     * @return 结果
     */
    @Override
    public int updateCgoBulkCargoDistanceRange(CgoBulkCargoDistanceRange cgoBulkCargoDistanceRange)
    {
        // 检查各个属性是否在指定范围内
        validateCoefficient(cgoBulkCargoDistanceRange);

        return cgoBulkCargoDistanceRangeMapper.updateCgoBulkCargoDistanceRange(cgoBulkCargoDistanceRange);
    }

    /**
     * 批量删除散货直送路程区间货车系数
     *
     * @param ids 需要删除的散货直送路程区间货车系数主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkCargoDistanceRangeByIds(Long[] ids)
    {
        return cgoBulkCargoDistanceRangeMapper.deleteCgoBulkCargoDistanceRangeByIds(ids);
    }

    /**
     * 删除散货直送路程区间货车系数信息
     *
     * @param id 散货直送路程区间货车系数主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkCargoDistanceRangeById(Long id)
    {
        return cgoBulkCargoDistanceRangeMapper.deleteCgoBulkCargoDistanceRangeById(id);
    }
}

