package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkAdrPackageType;

/**
 * 散货adr包装类型Service接口
 * 
 * @author A1
 * @date 2025-01-27
 */
public interface ICgoBulkAdrPackageTypeService 
{
    /**
     * 查询散货adr包装类型
     * 
     * @param id 散货adr包装类型主键
     * @return 散货adr包装类型
     */
    public CgoBulkAdrPackageType selectCgoBulkAdrPackageTypeById(Long id);

    /**
     * 查询散货adr包装类型列表
     * 
     * @param cgoBulkAdrPackageType 散货adr包装类型
     * @return 散货adr包装类型集合
     */
    public List<CgoBulkAdrPackageType> selectCgoBulkAdrPackageTypeList(CgoBulkAdrPackageType cgoBulkAdrPackageType);

    /**
     * 新增散货adr包装类型
     * 
     * @param cgoBulkAdrPackageType 散货adr包装类型
     * @return 结果
     */
    public int insertCgoBulkAdrPackageType(CgoBulkAdrPackageType cgoBulkAdrPackageType);

    /**
     * 修改散货adr包装类型
     * 
     * @param cgoBulkAdrPackageType 散货adr包装类型
     * @return 结果
     */
    public int updateCgoBulkAdrPackageType(CgoBulkAdrPackageType cgoBulkAdrPackageType);

    /**
     * 批量删除散货adr包装类型
     * 
     * @param ids 需要删除的散货adr包装类型主键集合
     * @return 结果
     */
    public int deleteCgoBulkAdrPackageTypeByIds(Long[] ids);

    /**
     * 删除散货adr包装类型信息
     * 
     * @param id 散货adr包装类型主键
     * @return 结果
     */
    public int deleteCgoBulkAdrPackageTypeById(Long id);
}
