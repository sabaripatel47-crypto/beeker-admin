package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckOrderRequirement;

/**
 * 集卡订单客户额外需求Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoTruckOrderRequirementMapper 
{
    /**
     * 查询集卡订单客户额外需求
     * 
     * @param id 集卡订单客户额外需求主键
     * @return 集卡订单客户额外需求
     */
    public CgoTruckOrderRequirement selectCgoTruckOrderRequirementById(Long id);

    /**
     * 查询集卡订单客户额外需求列表
     * 
     * @param cgoTruckOrderRequirement 集卡订单客户额外需求
     * @return 集卡订单客户额外需求集合
     */
    public List<CgoTruckOrderRequirement> selectCgoTruckOrderRequirementList(CgoTruckOrderRequirement cgoTruckOrderRequirement);

    /**
     * 根据订单号查询集卡订单客户额外需求列表
     * 
     * @param truckOrderId 集卡订单号
     * @return 集卡订单客户额外需求集合
     */
    public List<CgoTruckOrderRequirement> selectCgoTruckOrderRequirementByOrderId(String truckOrderId);

    /**
     * 根据多个订单号批量查询集卡订单客户额外需求列表
     * 
     * @param truckOrderIds 集卡订单号列表
     * @return 集卡订单客户额外需求集合
     */
    public List<CgoTruckOrderRequirement> selectCgoTruckOrderRequirementByOrderIds(List<String> truckOrderIds);

    /**
     * 新增集卡订单客户额外需求
     * 
     * @param cgoTruckOrderRequirement 集卡订单客户额外需求
     * @return 结果
     */
    public int insertCgoTruckOrderRequirement(CgoTruckOrderRequirement cgoTruckOrderRequirement);

    /**
     * 批量新增集卡订单客户额外需求
     * 
     * @param requirementList 集卡订单客户额外需求列表
     * @return 结果
     */
    public int batchInsertCgoTruckOrderRequirement(List<CgoTruckOrderRequirement> requirementList);

    /**
     * 修改集卡订单客户额外需求
     * 
     * @param cgoTruckOrderRequirement 集卡订单客户额外需求
     * @return 结果
     */
    public int updateCgoTruckOrderRequirement(CgoTruckOrderRequirement cgoTruckOrderRequirement);

    /**
     * 删除集卡订单客户额外需求
     * 
     * @param id 集卡订单客户额外需求主键
     * @return 结果
     */
    public int deleteCgoTruckOrderRequirementById(Long id);

    /**
     * 批量删除集卡订单客户额外需求
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoTruckOrderRequirementByIds(Long[] ids);

    /**
     * 根据订单号删除集卡订单客户额外需求
     * 
     * @param truckOrderId 集卡订单号
     * @return 结果
     */
    public int deleteCgoTruckOrderRequirementByOrderId(String truckOrderId);
}

