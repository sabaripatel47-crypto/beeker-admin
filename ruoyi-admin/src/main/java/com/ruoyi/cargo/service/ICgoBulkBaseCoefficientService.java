package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkBaseCoefficient;

/**
 * 散货基础价格系数Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoBulkBaseCoefficientService 
{
    /**
     * 查询散货基础价格系数
     * 
     * @param id 散货基础价格系数主键
     * @return 散货基础价格系数
     */
    public CgoBulkBaseCoefficient selectCgoBulkBaseCoefficientById(Long id);

    /**
     * 查询散货基础价格系数列表
     * 
     * @param cgoBulkBaseCoefficient 散货基础价格系数
     * @return 散货基础价格系数集合
     */
    public List<CgoBulkBaseCoefficient> selectCgoBulkBaseCoefficientList(CgoBulkBaseCoefficient cgoBulkBaseCoefficient);

    /**
     * 获取第一个有效的散货基础价格系数
     * 
     * @return 散货基础价格系数
     */
    public CgoBulkBaseCoefficient selectFirstValidCgoBulkBaseCoefficient();

    /**
     * 新增散货基础价格系数
     * 
     * @param cgoBulkBaseCoefficient 散货基础价格系数
     * @return 结果
     */
    public int insertCgoBulkBaseCoefficient(CgoBulkBaseCoefficient cgoBulkBaseCoefficient);

    /**
     * 修改散货基础价格系数
     * 
     * @param cgoBulkBaseCoefficient 散货基础价格系数
     * @return 结果
     */
    public int updateCgoBulkBaseCoefficient(CgoBulkBaseCoefficient cgoBulkBaseCoefficient);

    /**
     * 批量删除散货基础价格系数
     * 
     * @param ids 需要删除的散货基础价格系数主键集合
     * @return 结果
     */
    public int deleteCgoBulkBaseCoefficientByIds(Long[] ids);

    /**
     * 删除散货基础价格系数信息
     * 
     * @param id 散货基础价格系数主键
     * @return 结果
     */
    public int deleteCgoBulkBaseCoefficientById(Long id);
}
