package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkPackageUnitType;

/**
 * 散货货物包装单元信息Service接口
 * 
 * @author A1
 * @date 2025-01-27
 */
public interface ICgoBulkPackageUnitTypeService 
{
    /**
     * 查询散货货物包装单元信息
     * 
     * @param id 散货货物包装单元信息主键
     * @return 散货货物包装单元信息
     */
    public CgoBulkPackageUnitType selectCgoBulkPackageUnitTypeById(Long id);

    /**
     * 查询散货货物包装单元信息列表
     * 
     * @param cgoBulkPackageUnitType 散货货物包装单元信息
     * @return 散货货物包装单元信息集合
     */
    public List<CgoBulkPackageUnitType> selectCgoBulkPackageUnitTypeList(CgoBulkPackageUnitType cgoBulkPackageUnitType);

    /**
     * 新增散货货物包装单元信息
     * 
     * @param cgoBulkPackageUnitType 散货货物包装单元信息
     * @return 结果
     */
    public int insertCgoBulkPackageUnitType(CgoBulkPackageUnitType cgoBulkPackageUnitType);

    /**
     * 修改散货货物包装单元信息
     * 
     * @param cgoBulkPackageUnitType 散货货物包装单元信息
     * @return 结果
     */
    public int updateCgoBulkPackageUnitType(CgoBulkPackageUnitType cgoBulkPackageUnitType);

    /**
     * 批量删除散货货物包装单元信息
     * 
     * @param ids 需要删除的散货货物包装单元信息主键集合
     * @return 结果
     */
    public int deleteCgoBulkPackageUnitTypeByIds(Long[] ids);

    /**
     * 删除散货货物包装单元信息信息
     * 
     * @param id 散货货物包装单元信息主键
     * @return 结果
     */
    public int deleteCgoBulkPackageUnitTypeById(Long id);
}
