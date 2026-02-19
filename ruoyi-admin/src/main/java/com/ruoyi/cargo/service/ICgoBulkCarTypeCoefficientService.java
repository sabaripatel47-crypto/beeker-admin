package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkCarTypeCoefficient;

/**
 * 散货直送车型系数Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoBulkCarTypeCoefficientService 
{
    /**
     * 查询散货直送车型系数
     * 
     * @param id 散货直送车型系数主键
     * @return 散货直送车型系数
     */
    public CgoBulkCarTypeCoefficient selectCgoBulkCarTypeCoefficientById(Long id);

    /**
     * 查询散货直送车型系数列表
     * 
     * @param cgoBulkCarTypeCoefficient 散货直送车型系数
     * @return 散货直送车型系数集合
     */
    public List<CgoBulkCarTypeCoefficient> selectCgoBulkCarTypeCoefficientList(CgoBulkCarTypeCoefficient cgoBulkCarTypeCoefficient);

    /**
     * 查询所有有效的散货直送车型系数（按阈值排序）
     * 
     * @return 散货直送车型系数集合
     */
    public List<CgoBulkCarTypeCoefficient> selectAllValidCgoBulkCarTypeCoefficient();

    /**
     * 新增散货直送车型系数
     * 
     * @param cgoBulkCarTypeCoefficient 散货直送车型系数
     * @return 结果
     */
    public int insertCgoBulkCarTypeCoefficient(CgoBulkCarTypeCoefficient cgoBulkCarTypeCoefficient);

    /**
     * 修改散货直送车型系数
     * 
     * @param cgoBulkCarTypeCoefficient 散货直送车型系数
     * @return 结果
     */
    public int updateCgoBulkCarTypeCoefficient(CgoBulkCarTypeCoefficient cgoBulkCarTypeCoefficient);

    /**
     * 批量删除散货直送车型系数
     * 
     * @param ids 需要删除的散货直送车型系数主键集合
     * @return 结果
     */
    public int deleteCgoBulkCarTypeCoefficientByIds(Long[] ids);

    /**
     * 删除散货直送车型系数信息
     * 
     * @param id 散货直送车型系数主键
     * @return 结果
     */
    public int deleteCgoBulkCarTypeCoefficientById(Long id);
}

