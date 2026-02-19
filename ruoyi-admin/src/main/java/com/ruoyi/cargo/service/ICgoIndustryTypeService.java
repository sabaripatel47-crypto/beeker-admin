package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoIndustryType;

/**
 * 行业类型Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoIndustryTypeService 
{
    /**
     * 查询行业类型
     * 
     * @param id 行业类型主键
     * @return 行业类型
     */
    public CgoIndustryType selectCgoIndustryTypeById(Long id);

    /**
     * 查询行业类型列表
     * 
     * @param cgoIndustryType 行业类型
     * @return 行业类型集合
     */
    public List<CgoIndustryType> selectCgoIndustryTypeList(CgoIndustryType cgoIndustryType);

    /**
     * 新增行业类型
     * 
     * @param cgoIndustryType 行业类型
     * @return 结果
     */
    public int insertCgoIndustryType(CgoIndustryType cgoIndustryType);

    /**
     * 修改行业类型
     * 
     * @param cgoIndustryType 行业类型
     * @return 结果
     */
    public int updateCgoIndustryType(CgoIndustryType cgoIndustryType);

    /**
     * 批量删除行业类型
     * 
     * @param ids 需要删除的行业类型主键集合
     * @return 结果
     */
    public int deleteCgoIndustryTypeByIds(Long[] ids);

    /**
     * 删除行业类型信息
     * 
     * @param id 行业类型主键
     * @return 结果
     */
    public int deleteCgoIndustryTypeById(Long id);

    /**
     * 查询所有有效的行业类型
     * 
     * @return 行业类型列表
     */
    public List<CgoIndustryType> selectAllValidIndustryTypes();
}