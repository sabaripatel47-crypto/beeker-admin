package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckExtraFeeType;

/**
 * 集卡额外费用类型Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoTruckExtraFeeTypeMapper 
{
    /**
     * 查询集卡额外费用类型
     * 
     * @param id 集卡额外费用类型主键
     * @return 集卡额外费用类型
     */
    public CgoTruckExtraFeeType selectCgoTruckExtraFeeTypeById(Long id);

    /**
     * 查询集卡额外费用类型列表
     * 
     * @param cgoTruckExtraFeeType 集卡额外费用类型
     * @return 集卡额外费用类型集合
     */
    public List<CgoTruckExtraFeeType> selectCgoTruckExtraFeeTypeList(CgoTruckExtraFeeType cgoTruckExtraFeeType);

    /**
     * 新增集卡额外费用类型
     * 
     * @param cgoTruckExtraFeeType 集卡额外费用类型
     * @return 结果
     */
    public int insertCgoTruckExtraFeeType(CgoTruckExtraFeeType cgoTruckExtraFeeType);

    /**
     * 修改集卡额外费用类型
     * 
     * @param cgoTruckExtraFeeType 集卡额外费用类型
     * @return 结果
     */
    public int updateCgoTruckExtraFeeType(CgoTruckExtraFeeType cgoTruckExtraFeeType);

    /**
     * 删除集卡额外费用类型
     * 
     * @param id 集卡额外费用类型主键
     * @return 结果
     */
    public int deleteCgoTruckExtraFeeTypeById(Long id);

    /**
     * 批量删除集卡额外费用类型
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoTruckExtraFeeTypeByIds(Long[] ids);
}
