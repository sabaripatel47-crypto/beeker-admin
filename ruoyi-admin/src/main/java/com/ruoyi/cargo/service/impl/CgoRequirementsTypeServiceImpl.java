package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoRequirementsTypeMapper;
import com.ruoyi.cargo.domain.CgoRequirementsType;
import com.ruoyi.cargo.service.ICgoRequirementsTypeService;

/**
 * 订单额外需求类型Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoRequirementsTypeServiceImpl implements ICgoRequirementsTypeService 
{
    @Autowired
    private CgoRequirementsTypeMapper cgoRequirementsTypeMapper;

    /**
     * 查询订单额外需求类型
     * 
     * @param id 订单额外需求类型主键
     * @return 订单额外需求类型
     */
    @Override
    public CgoRequirementsType selectCgoRequirementsTypeById(Long id)
    {
        return cgoRequirementsTypeMapper.selectCgoRequirementsTypeById(id);
    }

    /**
     * 查询订单额外需求类型列表
     * 
     * @param cgoRequirementsType 订单额外需求类型
     * @return 订单额外需求类型
     */
    @Override
    public List<CgoRequirementsType> selectCgoRequirementsTypeList(CgoRequirementsType cgoRequirementsType)
    {
        return cgoRequirementsTypeMapper.selectCgoRequirementsTypeList(cgoRequirementsType);
    }

    /**
     * 新增订单额外需求类型
     * 
     * @param cgoRequirementsType 订单额外需求类型
     * @return 结果
     */
    @Override
    public int insertCgoRequirementsType(CgoRequirementsType cgoRequirementsType)
    {
        cgoRequirementsType.setCreateTime(DateUtils.getNowDate());
        cgoRequirementsType.setUpdateTime(DateUtils.getNowDate());
        cgoRequirementsType.setIsDeleted(0);
        return cgoRequirementsTypeMapper.insertCgoRequirementsType(cgoRequirementsType);
    }

    /**
     * 修改订单额外需求类型
     * 
     * @param cgoRequirementsType 订单额外需求类型
     * @return 结果
     */
    @Override
    public int updateCgoRequirementsType(CgoRequirementsType cgoRequirementsType)
    {
        cgoRequirementsType.setUpdateTime(DateUtils.getNowDate());
        return cgoRequirementsTypeMapper.updateCgoRequirementsType(cgoRequirementsType);
    }

    /**
     * 批量删除订单额外需求类型
     * 
     * @param ids 需要删除的订单额外需求类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoRequirementsTypeByIds(Long[] ids)
    {
        return cgoRequirementsTypeMapper.deleteCgoRequirementsTypeByIds(ids);
    }

    /**
     * 删除订单额外需求类型信息
     * 
     * @param id 订单额外需求类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoRequirementsTypeById(Long id)
    {
        return cgoRequirementsTypeMapper.deleteCgoRequirementsTypeById(id);
    }
}
