package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoIndustryTypeMapper;
import com.ruoyi.cargo.domain.CgoIndustryType;
import com.ruoyi.cargo.service.ICgoIndustryTypeService;

/**
 * 行业类型Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoIndustryTypeServiceImpl implements ICgoIndustryTypeService 
{
    @Autowired
    private CgoIndustryTypeMapper cgoIndustryTypeMapper;

    /**
     * 查询行业类型
     * 
     * @param id 行业类型主键
     * @return 行业类型
     */
    @Override
    public CgoIndustryType selectCgoIndustryTypeById(Long id)
    {
        return cgoIndustryTypeMapper.selectCgoIndustryTypeById(id);
    }

    /**
     * 查询行业类型列表
     * 
     * @param cgoIndustryType 行业类型
     * @return 行业类型
     */
    @Override
    public List<CgoIndustryType> selectCgoIndustryTypeList(CgoIndustryType cgoIndustryType)
    {
        return cgoIndustryTypeMapper.selectCgoIndustryTypeList(cgoIndustryType);
    }

    /**
     * 新增行业类型
     * 
     * @param cgoIndustryType 行业类型
     * @return 结果
     */
    @Override
    public int insertCgoIndustryType(CgoIndustryType cgoIndustryType)
    {
        cgoIndustryType.setCreateTime(DateUtils.getNowDate());
        cgoIndustryType.setIsDeleted(0L);
        return cgoIndustryTypeMapper.insertCgoIndustryType(cgoIndustryType);
    }

    /**
     * 修改行业类型
     * 
     * @param cgoIndustryType 行业类型
     * @return 结果
     */
    @Override
    public int updateCgoIndustryType(CgoIndustryType cgoIndustryType)
    {
        cgoIndustryType.setUpdateTime(DateUtils.getNowDate());
        return cgoIndustryTypeMapper.updateCgoIndustryType(cgoIndustryType);
    }

    /**
     * 批量删除行业类型
     * 
     * @param ids 需要删除的行业类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoIndustryTypeByIds(Long[] ids)
    {
        return cgoIndustryTypeMapper.deleteCgoIndustryTypeByIds(ids);
    }

    /**
     * 删除行业类型信息
     * 
     * @param id 行业类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoIndustryTypeById(Long id)
    {
        return cgoIndustryTypeMapper.deleteCgoIndustryTypeById(id);
    }

    /**
     * 查询所有有效的行业类型
     * 
     * @return 行业类型列表
     */
    @Override
    public List<CgoIndustryType> selectAllValidIndustryTypes()
    {
        return cgoIndustryTypeMapper.selectAllValidIndustryTypes();
    }
}