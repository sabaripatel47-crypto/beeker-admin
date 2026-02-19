package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckExtraPrice;

/**
 * 集卡额外费用Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoTruckExtraPriceService 
{
    /**
     * 查询集卡额外费用
     * 
     * @param id 集卡额外费用主键
     * @return 集卡额外费用
     */
    public CgoTruckExtraPrice selectCgoTruckExtraPriceById(Long id);

    /**
     * 查询集卡额外费用列表
     * 
     * @param cgoTruckExtraPrice 集卡额外费用
     * @return 集卡额外费用集合
     */
    public List<CgoTruckExtraPrice> selectCgoTruckExtraPriceList(CgoTruckExtraPrice cgoTruckExtraPrice);

    /**
     * 根据订单ID查询集卡额外费用列表
     * 
     * @param truckOrderId 集卡订单ID
     * @return 集卡额外费用集合
     */
    public List<CgoTruckExtraPrice> selectCgoTruckExtraPriceByOrderId(String truckOrderId);

    /**
     * 根据订单ID列表批量查询集卡额外费用列表
     * 
     * @param truckOrderIds 集卡订单ID列表
     * @return 集卡额外费用集合
     */
    public List<CgoTruckExtraPrice> selectCgoTruckExtraPriceByOrderIds(List<String> truckOrderIds);

    /**
     * 新增集卡额外费用
     * 
     * @param cgoTruckExtraPrice 集卡额外费用
     * @return 结果
     */
    public int insertCgoTruckExtraPrice(CgoTruckExtraPrice cgoTruckExtraPrice);

    /**
     * 修改集卡额外费用
     * 
     * @param cgoTruckExtraPrice 集卡额外费用
     * @return 结果
     */
    public int updateCgoTruckExtraPrice(CgoTruckExtraPrice cgoTruckExtraPrice);

    /**
     * 批量删除集卡额外费用
     * 
     * @param ids 需要删除的集卡额外费用主键集合
     * @return 结果
     */
    public int deleteCgoTruckExtraPriceByIds(Long[] ids);

    /**
     * 删除集卡额外费用信息
     * 
     * @param id 集卡额外费用主键
     * @return 结果
     */
    public int deleteCgoTruckExtraPriceById(Long id);

    /**
     * 根据订单ID删除集卡额外费用
     * 
     * @param truckOrderId 集卡订单ID
     * @return 结果
     */
    public int deleteCgoTruckExtraPriceByOrderId(String truckOrderId);
}
