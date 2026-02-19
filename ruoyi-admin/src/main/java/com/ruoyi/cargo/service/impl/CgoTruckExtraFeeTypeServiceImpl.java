package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoTruckExtraFeeTypeMapper;
import com.ruoyi.cargo.domain.CgoTruckExtraFeeType;
import com.ruoyi.cargo.service.ICgoTruckExtraFeeTypeService;

/**
 * 集卡额外费用类型Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoTruckExtraFeeTypeServiceImpl implements ICgoTruckExtraFeeTypeService 
{
    @Autowired
    private CgoTruckExtraFeeTypeMapper cgoTruckExtraFeeTypeMapper;

    /**
     * 查询集卡额外费用类型
     * 
     * @param id 集卡额外费用类型主键
     * @return 集卡额外费用类型
     */
    @Override
    public CgoTruckExtraFeeType selectCgoTruckExtraFeeTypeById(Long id)
    {
        return cgoTruckExtraFeeTypeMapper.selectCgoTruckExtraFeeTypeById(id);
    }

    /**
     * 查询集卡额外费用类型列表
     * 
     * @param cgoTruckExtraFeeType 集卡额外费用类型
     * @return 集卡额外费用类型
     */
    @Override
    public List<CgoTruckExtraFeeType> selectCgoTruckExtraFeeTypeList(CgoTruckExtraFeeType cgoTruckExtraFeeType)
    {
        return cgoTruckExtraFeeTypeMapper.selectCgoTruckExtraFeeTypeList(cgoTruckExtraFeeType);
    }

    /**
     * 新增集卡额外费用类型
     * 
     * @param cgoTruckExtraFeeType 集卡额外费用类型
     * @return 结果
     */
    @Override
    public int insertCgoTruckExtraFeeType(CgoTruckExtraFeeType cgoTruckExtraFeeType)
    {
        cgoTruckExtraFeeType.setCreateTime(DateUtils.getNowDate());
        cgoTruckExtraFeeType.setUpdateTime(DateUtils.getNowDate());
        return cgoTruckExtraFeeTypeMapper.insertCgoTruckExtraFeeType(cgoTruckExtraFeeType);
    }

    /**
     * 修改集卡额外费用类型
     * 
     * @param cgoTruckExtraFeeType 集卡额外费用类型
     * @return 结果
     */
    @Override
    public int updateCgoTruckExtraFeeType(CgoTruckExtraFeeType cgoTruckExtraFeeType)
    {
        cgoTruckExtraFeeType.setUpdateTime(DateUtils.getNowDate());
        return cgoTruckExtraFeeTypeMapper.updateCgoTruckExtraFeeType(cgoTruckExtraFeeType);
    }

    /**
     * 批量删除集卡额外费用类型
     * 
     * @param ids 需要删除的集卡额外费用类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckExtraFeeTypeByIds(Long[] ids)
    {
        return cgoTruckExtraFeeTypeMapper.deleteCgoTruckExtraFeeTypeByIds(ids);
    }

    /**
     * 删除集卡额外费用类型信息
     * 
     * @param id 集卡额外费用类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckExtraFeeTypeById(Long id)
    {
        return cgoTruckExtraFeeTypeMapper.deleteCgoTruckExtraFeeTypeById(id);
    }
}
