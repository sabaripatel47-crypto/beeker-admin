package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoBulkPackageUnitTypeMapper;
import com.ruoyi.cargo.domain.CgoBulkPackageUnitType;
import com.ruoyi.cargo.service.ICgoBulkPackageUnitTypeService;

/**
 * 散货货物包装单元信息Service业务层处理
 * 
 * @author A1
 * @date 2025-01-27
 */
@Service
public class CgoBulkPackageUnitTypeServiceImpl implements ICgoBulkPackageUnitTypeService 
{
    @Autowired
    private CgoBulkPackageUnitTypeMapper cgoBulkPackageUnitTypeMapper;

    /**
     * 查询散货货物包装单元信息
     * 
     * @param id 散货货物包装单元信息主键
     * @return 散货货物包装单元信息
     */
    @Override
    public CgoBulkPackageUnitType selectCgoBulkPackageUnitTypeById(Long id)
    {
        return cgoBulkPackageUnitTypeMapper.selectCgoBulkPackageUnitTypeById(id);
    }

    /**
     * 查询散货货物包装单元信息列表
     * 
     * @param cgoBulkPackageUnitType 散货货物包装单元信息
     * @return 散货货物包装单元信息
     */
    @Override
    public List<CgoBulkPackageUnitType> selectCgoBulkPackageUnitTypeList(CgoBulkPackageUnitType cgoBulkPackageUnitType)
    {
        return cgoBulkPackageUnitTypeMapper.selectCgoBulkPackageUnitTypeList(cgoBulkPackageUnitType);
    }

    /**
     * 新增散货货物包装单元信息
     * 
     * @param cgoBulkPackageUnitType 散货货物包装单元信息
     * @return 结果
     */
    @Override
    public int insertCgoBulkPackageUnitType(CgoBulkPackageUnitType cgoBulkPackageUnitType)
    {
        cgoBulkPackageUnitType.setCreateTime(DateUtils.getNowDate());
        cgoBulkPackageUnitType.setIsDeleted(0);
        return cgoBulkPackageUnitTypeMapper.insertCgoBulkPackageUnitType(cgoBulkPackageUnitType);
    }

    /**
     * 修改散货货物包装单元信息
     * 
     * @param cgoBulkPackageUnitType 散货货物包装单元信息
     * @return 结果
     */
    @Override
    public int updateCgoBulkPackageUnitType(CgoBulkPackageUnitType cgoBulkPackageUnitType)
    {
        cgoBulkPackageUnitType.setUpdateTime(DateUtils.getNowDate());
        return cgoBulkPackageUnitTypeMapper.updateCgoBulkPackageUnitType(cgoBulkPackageUnitType);
    }

    /**
     * 批量删除散货货物包装单元信息
     * 
     * @param ids 需要删除的散货货物包装单元信息主键集合
     * @return 结果
     */
    @Override
    public int deleteCgoBulkPackageUnitTypeByIds(Long[] ids)
    {
        return cgoBulkPackageUnitTypeMapper.deleteCgoBulkPackageUnitTypeByIds(ids);
    }

    /**
     * 删除散货货物包装单元信息信息
     * 
     * @param id 散货货物包装单元信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkPackageUnitTypeById(Long id)
    {
        return cgoBulkPackageUnitTypeMapper.deleteCgoBulkPackageUnitTypeById(id);
    }
}
