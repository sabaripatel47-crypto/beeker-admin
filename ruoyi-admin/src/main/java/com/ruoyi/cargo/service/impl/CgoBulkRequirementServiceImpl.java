package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoBulkRequirementMapper;
import com.ruoyi.cargo.domain.CgoBulkRequirement;
import com.ruoyi.cargo.service.ICgoBulkRequirementService;

/**
 * 散货需求Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoBulkRequirementServiceImpl implements ICgoBulkRequirementService 
{
    @Autowired
    private CgoBulkRequirementMapper cgoBulkRequirementMapper;

    /**
     * 查询散货需求
     * 
     * @param id 散货需求主键
     * @return 散货需求
     */
    @Override
    public CgoBulkRequirement selectCgoBulkRequirementById(Long id)
    {
        return cgoBulkRequirementMapper.selectCgoBulkRequirementById(id);
    }

    /**
     * 查询散货需求列表
     * 
     * @param cgoBulkRequirement 散货需求
     * @return 散货需求
     */
    @Override
    public List<CgoBulkRequirement> selectCgoBulkRequirementList(CgoBulkRequirement cgoBulkRequirement)
    {
        return cgoBulkRequirementMapper.selectCgoBulkRequirementList(cgoBulkRequirement);
    }

    /**
     * 查询所有有效的散货需求
     * 
     * @return 散货需求集合
     */
    @Override
    public List<CgoBulkRequirement> selectAllValidCgoBulkRequirement()
    {
        return cgoBulkRequirementMapper.selectAllValidCgoBulkRequirement();
    }

    /**
     * 新增散货需求
     * 
     * @param cgoBulkRequirement 散货需求
     * @return 结果
     */
    @Override
    public int insertCgoBulkRequirement(CgoBulkRequirement cgoBulkRequirement)
    {
        cgoBulkRequirement.setCreateTime(DateUtils.getNowDate());
        cgoBulkRequirement.setIsDeleted(0);
        return cgoBulkRequirementMapper.insertCgoBulkRequirement(cgoBulkRequirement);
    }

    /**
     * 修改散货需求
     * 
     * @param cgoBulkRequirement 散货需求
     * @return 结果
     */
    @Override
    public int updateCgoBulkRequirement(CgoBulkRequirement cgoBulkRequirement)
    {
        cgoBulkRequirement.setUpdateTime(DateUtils.getNowDate());
        return cgoBulkRequirementMapper.updateCgoBulkRequirement(cgoBulkRequirement);
    }

    /**
     * 批量删除散货需求
     * 
     * @param ids 需要删除的散货需求主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkRequirementByIds(Long[] ids)
    {
        return cgoBulkRequirementMapper.deleteCgoBulkRequirementByIds(ids);
    }

    /**
     * 删除散货需求信息
     * 
     * @param id 散货需求主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkRequirementById(Long id)
    {
        return cgoBulkRequirementMapper.deleteCgoBulkRequirementById(id);
    }
}
