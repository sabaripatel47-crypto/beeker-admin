package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoIndustryType;

/**
 * 行业类型Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoIndustryTypeMapper 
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
     * 删除行业类型
     * 
     * @param id 行业类型主键
     * @return 结果
     */
    public int deleteCgoIndustryTypeById(Long id);

    /**
     * 批量删除行业类型
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoIndustryTypeByIds(Long[] ids);

    /**
     * 查询所有有效的行业类型
     * 
     * @return 行业类型列表
     */
    public List<CgoIndustryType> selectAllValidIndustryTypes();
}