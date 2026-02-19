package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkProfitCoefficient;

/**
 * 散货直送路程区间与利润系数关系Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoBulkProfitCoefficientService 
{
    /**
     * 查询散货直送路程区间与利润系数关系
     * 
     * @param id 散货直送路程区间与利润系数关系主键
     * @return 散货直送路程区间与利润系数关系
     */
    public CgoBulkProfitCoefficient selectCgoBulkProfitCoefficientById(Long id);

    /**
     * 查询散货直送路程区间与利润系数关系列表
     * 
     * @param cgoBulkProfitCoefficient 散货直送路程区间与利润系数关系
     * @return 散货直送路程区间与利润系数关系集合
     */
    public List<CgoBulkProfitCoefficient> selectCgoBulkProfitCoefficientList(CgoBulkProfitCoefficient cgoBulkProfitCoefficient);

    /**
     * 根据路程距离查询对应的利润系数
     * 
     * @param distance 路程距离
     * @return 散货直送路程区间与利润系数关系
     */
    public CgoBulkProfitCoefficient selectCgoBulkProfitCoefficientByDistance(Double distance);

    /**
     * 查询所有有效的散货直送路程区间与利润系数关系（按左区间值排序）
     * 
     * @return 散货直送路程区间与利润系数关系集合
     */
    public List<CgoBulkProfitCoefficient> selectAllValidCgoBulkProfitCoefficient();

    /**
     * 新增散货直送路程区间与利润系数关系
     * 
     * @param cgoBulkProfitCoefficient 散货直送路程区间与利润系数关系
     * @return 结果
     */
    public int insertCgoBulkProfitCoefficient(CgoBulkProfitCoefficient cgoBulkProfitCoefficient);

    /**
     * 修改散货直送路程区间与利润系数关系
     * 
     * @param cgoBulkProfitCoefficient 散货直送路程区间与利润系数关系
     * @return 结果
     */
    public int updateCgoBulkProfitCoefficient(CgoBulkProfitCoefficient cgoBulkProfitCoefficient);

    /**
     * 批量删除散货直送路程区间与利润系数关系
     * 
     * @param ids 需要删除的散货直送路程区间与利润系数关系主键集合
     * @return 结果
     */
    public int deleteCgoBulkProfitCoefficientByIds(Long[] ids);

    /**
     * 删除散货直送路程区间与利润系数关系信息
     * 
     * @param id 散货直送路程区间与利润系数关系主键
     * @return 结果
     */
    public int deleteCgoBulkProfitCoefficientById(Long id);
}

