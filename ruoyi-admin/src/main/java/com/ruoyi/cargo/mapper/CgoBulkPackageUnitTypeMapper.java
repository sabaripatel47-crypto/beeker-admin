package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkPackageUnitType;

/**
 * 散货货物包装单元信息Mapper接口
 * 
 * @author A1
 * @date 2025-01-27
 */
public interface CgoBulkPackageUnitTypeMapper 
{
    /**
     * 查询散货货物包装单元信息
     * 
     * @param id 散货货物包装单元信息主键
     * @return 散货货物包装单元信息
     */
    public CgoBulkPackageUnitType selectCgoBulkPackageUnitTypeById(Long id);

    /**
     * 根据包装类型精确查询
     *
     * @param packageType 包装类型
     * @return 包装单元信息
     */
    public CgoBulkPackageUnitType selectCgoBulkPackageUnitTypeByPackageType(String packageType);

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
     * 删除散货货物包装单元信息
     * 
     * @param id 散货货物包装单元信息主键
     * @return 结果
     */
    public int deleteCgoBulkPackageUnitTypeById(Long id);

    /**
     * 批量删除散货货物包装单元信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkPackageUnitTypeByIds(Long[] ids);
}
