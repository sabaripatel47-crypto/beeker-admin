package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoBulkAdrPackageTypeMapper;
import com.ruoyi.cargo.domain.CgoBulkAdrPackageType;
import com.ruoyi.cargo.service.ICgoBulkAdrPackageTypeService;

/**
 * 散货adr包装类型Service业务层处理
 * 
 * @author A1
 * @date 2025-01-27
 */
@Service
public class CgoBulkAdrPackageTypeServiceImpl implements ICgoBulkAdrPackageTypeService 
{
    @Autowired
    private CgoBulkAdrPackageTypeMapper cgoBulkAdrPackageTypeMapper;

    /**
     * 查询散货adr包装类型
     * 
     * @param id 散货adr包装类型主键
     * @return 散货adr包装类型
     */
    @Override
    public CgoBulkAdrPackageType selectCgoBulkAdrPackageTypeById(Long id)
    {
        return cgoBulkAdrPackageTypeMapper.selectCgoBulkAdrPackageTypeById(id);
    }

    /**
     * 查询散货adr包装类型列表
     * 
     * @param cgoBulkAdrPackageType 散货adr包装类型
     * @return 散货adr包装类型
     */
    @Override
    public List<CgoBulkAdrPackageType> selectCgoBulkAdrPackageTypeList(CgoBulkAdrPackageType cgoBulkAdrPackageType)
    {
        return cgoBulkAdrPackageTypeMapper.selectCgoBulkAdrPackageTypeList(cgoBulkAdrPackageType);
    }

    /**
     * 新增散货adr包装类型
     * 
     * @param cgoBulkAdrPackageType 散货adr包装类型
     * @return 结果
     */
    @Override
    public int insertCgoBulkAdrPackageType(CgoBulkAdrPackageType cgoBulkAdrPackageType)
    {
        cgoBulkAdrPackageType.setCreateTime(DateUtils.getNowDate());
        return cgoBulkAdrPackageTypeMapper.insertCgoBulkAdrPackageType(cgoBulkAdrPackageType);
    }

    /**
     * 修改散货adr包装类型
     * 
     * @param cgoBulkAdrPackageType 散货adr包装类型
     * @return 结果
     */
    @Override
    public int updateCgoBulkAdrPackageType(CgoBulkAdrPackageType cgoBulkAdrPackageType)
    {
        cgoBulkAdrPackageType.setUpdateTime(DateUtils.getNowDate());
        return cgoBulkAdrPackageTypeMapper.updateCgoBulkAdrPackageType(cgoBulkAdrPackageType);
    }

    /**
     * 批量删除散货adr包装类型
     * 
     * @param ids 需要删除的散货adr包装类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkAdrPackageTypeByIds(Long[] ids)
    {
        return cgoBulkAdrPackageTypeMapper.deleteCgoBulkAdrPackageTypeByIds(ids);
    }

    /**
     * 删除散货adr包装类型信息
     * 
     * @param id 散货adr包装类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkAdrPackageTypeById(Long id)
    {
        return cgoBulkAdrPackageTypeMapper.deleteCgoBulkAdrPackageTypeById(id);
    }
}
