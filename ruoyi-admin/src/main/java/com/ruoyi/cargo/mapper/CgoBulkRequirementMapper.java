package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkRequirement;

/**
 * 散货需求Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkRequirementMapper 
{
    /**
     * 查询散货需求
     * 
     * @param id 散货需求主键
     * @return 散货需求
     */
    public CgoBulkRequirement selectCgoBulkRequirementById(Long id);

    /**
     * 查询散货需求列表
     * 
     * @param cgoBulkRequirement 散货需求
     * @return 散货需求集合
     */
    public List<CgoBulkRequirement> selectCgoBulkRequirementList(CgoBulkRequirement cgoBulkRequirement);

    /**
     * 查询所有有效的散货需求
     * 
     * @return 散货需求集合
     */
    public List<CgoBulkRequirement> selectAllValidCgoBulkRequirement();

    /**
     * 新增散货需求
     * 
     * @param cgoBulkRequirement 散货需求
     * @return 结果
     */
    public int insertCgoBulkRequirement(CgoBulkRequirement cgoBulkRequirement);

    /**
     * 修改散货需求
     * 
     * @param cgoBulkRequirement 散货需求
     * @return 结果
     */
    public int updateCgoBulkRequirement(CgoBulkRequirement cgoBulkRequirement);

    /**
     * 删除散货需求
     * 
     * @param id 散货需求主键
     * @return 结果
     */
    public int deleteCgoBulkRequirementById(Long id);

    /**
     * 批量删除散货需求
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkRequirementByIds(Long[] ids);
}
