package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkCargoDistanceRange;

/**
 * 散货直送路程区间货车系数Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkCargoDistanceRangeMapper 
{
    /**
     * 查询散货直送路程区间货车系数
     * 
     * @param id 散货直送路程区间货车系数主键
     * @return 散货直送路程区间货车系数
     */
    public CgoBulkCargoDistanceRange selectCgoBulkCargoDistanceRangeById(Long id);

    /**
     * 查询散货直送路程区间货车系数列表
     * 
     * @param cgoBulkCargoDistanceRange 散货直送路程区间货车系数
     * @return 散货直送路程区间货车系数集合
     */
    public List<CgoBulkCargoDistanceRange> selectCgoBulkCargoDistanceRangeList(CgoBulkCargoDistanceRange cgoBulkCargoDistanceRange);

    /**
     * 获取第一个有效的散货直送路程区间货车系数
     * 
     * @return 散货直送路程区间货车系数
     */
    public CgoBulkCargoDistanceRange selectFirstValidCgoBulkCargoDistanceRange();

    /**
     * 新增散货直送路程区间货车系数
     * 
     * @param cgoBulkCargoDistanceRange 散货直送路程区间货车系数
     * @return 结果
     */
    public int insertCgoBulkCargoDistanceRange(CgoBulkCargoDistanceRange cgoBulkCargoDistanceRange);

    /**
     * 修改散货直送路程区间货车系数
     * 
     * @param cgoBulkCargoDistanceRange 散货直送路程区间货车系数
     * @return 结果
     */
    public int updateCgoBulkCargoDistanceRange(CgoBulkCargoDistanceRange cgoBulkCargoDistanceRange);

    /**
     * 删除散货直送路程区间货车系数
     * 
     * @param id 散货直送路程区间货车系数主键
     * @return 结果
     */
    public int deleteCgoBulkCargoDistanceRangeById(Long id);

    /**
     * 批量删除散货直送路程区间货车系数
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkCargoDistanceRangeByIds(Long[] ids);
}

