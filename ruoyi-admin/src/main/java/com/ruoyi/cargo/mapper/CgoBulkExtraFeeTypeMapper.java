package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkExtraFeeType;

/**
 * 散货额外费用类型Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkExtraFeeTypeMapper 
{
    /**
     * 查询散货额外费用类型
     * 
     * @param id 散货额外费用类型主键
     * @return 散货额外费用类型
     */
    public CgoBulkExtraFeeType selectCgoBulkExtraFeeTypeById(Long id);

    /**
     * 查询散货额外费用类型列表
     * 
     * @param cgoBulkExtraFeeType 散货额外费用类型
     * @return 散货额外费用类型集合
     */
    public List<CgoBulkExtraFeeType> selectCgoBulkExtraFeeTypeList(CgoBulkExtraFeeType cgoBulkExtraFeeType);

    /**
     * 新增散货额外费用类型
     * 
     * @param cgoBulkExtraFeeType 散货额外费用类型
     * @return 结果
     */
    public int insertCgoBulkExtraFeeType(CgoBulkExtraFeeType cgoBulkExtraFeeType);

    /**
     * 修改散货额外费用类型
     * 
     * @param cgoBulkExtraFeeType 散货额外费用类型
     * @return 结果
     */
    public int updateCgoBulkExtraFeeType(CgoBulkExtraFeeType cgoBulkExtraFeeType);

    /**
     * 删除散货额外费用类型
     * 
     * @param id 散货额外费用类型主键
     * @return 结果
     */
    public int deleteCgoBulkExtraFeeTypeById(Long id);

    /**
     * 批量删除散货额外费用类型
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkExtraFeeTypeByIds(Long[] ids);
}
