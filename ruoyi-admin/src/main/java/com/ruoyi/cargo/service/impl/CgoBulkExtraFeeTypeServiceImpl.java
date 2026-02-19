package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoBulkExtraFeeTypeMapper;
import com.ruoyi.cargo.domain.CgoBulkExtraFeeType;
import com.ruoyi.cargo.service.ICgoBulkExtraFeeTypeService;

/**
 * 散货额外费用类型Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoBulkExtraFeeTypeServiceImpl implements ICgoBulkExtraFeeTypeService 
{
    @Autowired
    private CgoBulkExtraFeeTypeMapper cgoBulkExtraFeeTypeMapper;

    /**
     * 查询散货额外费用类型
     * 
     * @param id 散货额外费用类型主键
     * @return 散货额外费用类型
     */
    @Override
    public CgoBulkExtraFeeType selectCgoBulkExtraFeeTypeById(Long id)
    {
        return cgoBulkExtraFeeTypeMapper.selectCgoBulkExtraFeeTypeById(id);
    }

    /**
     * 查询散货额外费用类型列表
     * 
     * @param cgoBulkExtraFeeType 散货额外费用类型
     * @return 散货额外费用类型
     */
    @Override
    public List<CgoBulkExtraFeeType> selectCgoBulkExtraFeeTypeList(CgoBulkExtraFeeType cgoBulkExtraFeeType)
    {
        return cgoBulkExtraFeeTypeMapper.selectCgoBulkExtraFeeTypeList(cgoBulkExtraFeeType);
    }

    /**
     * 新增散货额外费用类型
     * 
     * @param cgoBulkExtraFeeType 散货额外费用类型
     * @return 结果
     */
    @Override
    public int insertCgoBulkExtraFeeType(CgoBulkExtraFeeType cgoBulkExtraFeeType)
    {
        cgoBulkExtraFeeType.setCreateTime(DateUtils.getNowDate());
        cgoBulkExtraFeeType.setUpdateTime(DateUtils.getNowDate());
        cgoBulkExtraFeeType.setIsDeleted(0L);
        return cgoBulkExtraFeeTypeMapper.insertCgoBulkExtraFeeType(cgoBulkExtraFeeType);
    }

    /**
     * 修改散货额外费用类型
     * 
     * @param cgoBulkExtraFeeType 散货额外费用类型
     * @return 结果
     */
    @Override
    public int updateCgoBulkExtraFeeType(CgoBulkExtraFeeType cgoBulkExtraFeeType)
    {
        cgoBulkExtraFeeType.setUpdateTime(DateUtils.getNowDate());
        return cgoBulkExtraFeeTypeMapper.updateCgoBulkExtraFeeType(cgoBulkExtraFeeType);
    }

    /**
     * 批量删除散货额外费用类型
     * 
     * @param ids 需要删除的散货额外费用类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkExtraFeeTypeByIds(Long[] ids)
    {
        return cgoBulkExtraFeeTypeMapper.deleteCgoBulkExtraFeeTypeByIds(ids);
    }

    /**
     * 删除散货额外费用类型信息
     * 
     * @param id 散货额外费用类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkExtraFeeTypeById(Long id)
    {
        return cgoBulkExtraFeeTypeMapper.deleteCgoBulkExtraFeeTypeById(id);
    }
}
