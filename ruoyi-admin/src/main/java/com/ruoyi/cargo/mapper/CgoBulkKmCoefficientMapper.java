package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkKmCoefficient;

/**
 * 散货公里系数Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkKmCoefficientMapper 
{
    /**
     * 查询散货公里系数
     * 
     * @param id 散货公里系数主键
     * @return 散货公里系数
     */
    public CgoBulkKmCoefficient selectCgoBulkKmCoefficientById(Long id);

    /**
     * 查询散货公里系数列表
     * 
     * @param cgoBulkKmCoefficient 散货公里系数
     * @return 散货公里系数集合
     */
    public List<CgoBulkKmCoefficient> selectCgoBulkKmCoefficientList(CgoBulkKmCoefficient cgoBulkKmCoefficient);

    /**
     * 获取第一个有效的散货公里系数
     * 
     * @return 散货公里系数
     */
    public CgoBulkKmCoefficient selectFirstValidCgoBulkKmCoefficient();

    /**
     * 新增散货公里系数
     * 
     * @param cgoBulkKmCoefficient 散货公里系数
     * @return 结果
     */
    public int insertCgoBulkKmCoefficient(CgoBulkKmCoefficient cgoBulkKmCoefficient);

    /**
     * 修改散货公里系数
     * 
     * @param cgoBulkKmCoefficient 散货公里系数
     * @return 结果
     */
    public int updateCgoBulkKmCoefficient(CgoBulkKmCoefficient cgoBulkKmCoefficient);

    /**
     * 删除散货公里系数
     * 
     * @param id 散货公里系数主键
     * @return 结果
     */
    public int deleteCgoBulkKmCoefficientById(Long id);

    /**
     * 批量删除散货公里系数
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkKmCoefficientByIds(Long[] ids);
}
