package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkAdrPackageType;

/**
 * 散货adr包装类型Mapper接口
 * 
 * @author A1
 * @date 2025-01-27
 */
public interface CgoBulkAdrPackageTypeMapper 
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
     * 删除散货adr包装类型
     * 
     * @param id 散货adr包装类型主键
     * @return 结果
     */
    public int deleteCgoBulkAdrPackageTypeById(Long id);

    /**
     * 批量删除散货adr包装类型
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkAdrPackageTypeByIds(Long[] ids);
}
