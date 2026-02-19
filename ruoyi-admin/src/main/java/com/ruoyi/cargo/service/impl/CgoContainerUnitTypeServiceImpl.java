package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoContainerUnitTypeMapper;
import com.ruoyi.cargo.domain.CgoContainerUnitType;
import com.ruoyi.cargo.service.ICgoContainerUnitTypeService;

/**
 * 装运单元类型Service业务层处理
 * 
 * @author A1
 * @date 2025-09-18
 */
@Service
public class CgoContainerUnitTypeServiceImpl implements ICgoContainerUnitTypeService 
{
    @Autowired
    private CgoContainerUnitTypeMapper cgoContainerUnitTypeMapper;

    /**
     * 查询装运单元类型
     * 
     * @param id 装运单元类型主键
     * @return 装运单元类型
     */
    @Override
    public CgoContainerUnitType selectCgoContainerUnitTypeById(Long id)
    {
        return cgoContainerUnitTypeMapper.selectCgoContainerUnitTypeById(id);
    }

    /**
     * 查询装运单元类型列表
     * 
     * @param cgoContainerUnitType 装运单元类型
     * @return 装运单元类型
     */
    @Override
    public List<CgoContainerUnitType> selectCgoContainerUnitTypeList(CgoContainerUnitType cgoContainerUnitType)
    {
        return cgoContainerUnitTypeMapper.selectCgoContainerUnitTypeList(cgoContainerUnitType);
    }

    /**
     * 新增装运单元类型
     * 
     * @param cgoContainerUnitType 装运单元类型
     * @return 结果
     */
    @Override
    public int insertCgoContainerUnitType(CgoContainerUnitType cgoContainerUnitType)
    {
        cgoContainerUnitType.setCreateTime(DateUtils.getNowDate());
        cgoContainerUnitType.setUpdateTime(DateUtils.getNowDate());
        cgoContainerUnitType.setIsDeleted(0L);
        return cgoContainerUnitTypeMapper.insertCgoContainerUnitType(cgoContainerUnitType);
    }

    /**
     * 修改装运单元类型
     * 
     * @param cgoContainerUnitType 装运单元类型
     * @return 结果
     */
    @Override
    public int updateCgoContainerUnitType(CgoContainerUnitType cgoContainerUnitType)
    {
        cgoContainerUnitType.setUpdateTime(DateUtils.getNowDate());
        return cgoContainerUnitTypeMapper.updateCgoContainerUnitType(cgoContainerUnitType);
    }

    /**
     * 批量删除装运单元类型
     * 
     * @param ids 需要删除的装运单元类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoContainerUnitTypeByIds(Long[] ids)
    {
        return cgoContainerUnitTypeMapper.deleteCgoContainerUnitTypeByIds(ids);
    }

    /**
     * 删除装运单元类型信息
     * 
     * @param id 装运单元类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoContainerUnitTypeById(Long id)
    {
        return cgoContainerUnitTypeMapper.deleteCgoContainerUnitTypeById(id);
    }
}
