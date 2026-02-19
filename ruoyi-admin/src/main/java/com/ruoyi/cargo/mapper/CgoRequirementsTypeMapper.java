package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoRequirementsType;

/**
 * 订单额外需求类型Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoRequirementsTypeMapper 
{
    /**
     * 查询订单额外需求类型
     * 
     * @param id 订单额外需求类型主键
     * @return 订单额外需求类型
     */
    public CgoRequirementsType selectCgoRequirementsTypeById(Long id);

    /**
     * 查询订单额外需求类型列表
     * 
     * @param cgoRequirementsType 订单额外需求类型
     * @return 订单额外需求类型集合
     */
    public List<CgoRequirementsType> selectCgoRequirementsTypeList(CgoRequirementsType cgoRequirementsType);

    /**
     * 新增订单额外需求类型
     * 
     * @param cgoRequirementsType 订单额外需求类型
     * @return 结果
     */
    public int insertCgoRequirementsType(CgoRequirementsType cgoRequirementsType);

    /**
     * 修改订单额外需求类型
     * 
     * @param cgoRequirementsType 订单额外需求类型
     * @return 结果
     */
    public int updateCgoRequirementsType(CgoRequirementsType cgoRequirementsType);

    /**
     * 删除订单额外需求类型
     * 
     * @param id 订单额外需求类型主键
     * @return 结果
     */
    public int deleteCgoRequirementsTypeById(Long id);

    /**
     * 批量删除订单额外需求类型
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoRequirementsTypeByIds(Long[] ids);
}
