package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoContainerUnitType;

/**
 * 装运单元类型Mapper接口
 * 
 * @author A1
 * @date 2025-09-18
 */
public interface CgoContainerUnitTypeMapper 
{
    /**
     * 查询装运单元类型
     * 
     * @param id 装运单元类型主键
     * @return 装运单元类型
     */
    public CgoContainerUnitType selectCgoContainerUnitTypeById(Long id);

    /**
     * 查询装运单元类型列表
     * 
     * @param cgoContainerUnitType 装运单元类型
     * @return 装运单元类型集合
     */
    public List<CgoContainerUnitType> selectCgoContainerUnitTypeList(CgoContainerUnitType cgoContainerUnitType);

    /**
     * 新增装运单元类型
     * 
     * @param cgoContainerUnitType 装运单元类型
     * @return 结果
     */
    public int insertCgoContainerUnitType(CgoContainerUnitType cgoContainerUnitType);

    /**
     * 修改装运单元类型
     * 
     * @param cgoContainerUnitType 装运单元类型
     * @return 结果
     */
    public int updateCgoContainerUnitType(CgoContainerUnitType cgoContainerUnitType);

    /**
     * 删除装运单元类型
     * 
     * @param id 装运单元类型主键
     * @return 结果
     */
    public int deleteCgoContainerUnitTypeById(Long id);

    /**
     * 批量删除装运单元类型
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoContainerUnitTypeByIds(Long[] ids);
}
