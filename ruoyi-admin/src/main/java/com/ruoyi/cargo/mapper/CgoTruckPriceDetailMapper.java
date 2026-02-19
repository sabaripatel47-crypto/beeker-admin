package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckPriceDetail;

/**
 * 集卡价格信息Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoTruckPriceDetailMapper 
{
    /**
     * 查询集卡价格信息
     * 
     * @param id 集卡价格信息主键
     * @return 集卡价格信息
     */
    public CgoTruckPriceDetail selectCgoTruckPriceDetailById(Long id);

    /**
     * 查询集卡价格信息列表
     * 
     * @param cgoTruckPriceDetail 集卡价格信息
     * @return 集卡价格信息集合
     */
    public List<CgoTruckPriceDetail> selectCgoTruckPriceDetailList(CgoTruckPriceDetail cgoTruckPriceDetail);

    /**
     * 新增集卡价格信息
     * 
     * @param cgoTruckPriceDetail 集卡价格信息
     * @return 结果
     */
    public int insertCgoTruckPriceDetail(CgoTruckPriceDetail cgoTruckPriceDetail);

    /**
     * 修改集卡价格信息
     * 
     * @param cgoTruckPriceDetail 集卡价格信息
     * @return 结果
     */
    public int updateCgoTruckPriceDetail(CgoTruckPriceDetail cgoTruckPriceDetail);

    /**
     * 删除集卡价格信息
     * 
     * @param id 集卡价格信息主键
     * @return 结果
     */
    public int deleteCgoTruckPriceDetailById(Long id);

    /**
     * 批量删除集卡价格信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoTruckPriceDetailByIds(Long[] ids);


    /**
     * 根据订单ID查询集卡价格信息
     * 
     * @param truckOrderId 订单ID
     * @return 集卡价格信息
     */
    public CgoTruckPriceDetail selectCgoTruckPriceDetailByOrderId(String truckOrderId);

    /**
     * 根据多个订单ID批量查询集卡价格信息
     * 
     * @param truckOrderIds 订单ID列表
     * @return 集卡价格信息集合
     */
    public List<CgoTruckPriceDetail> selectCgoTruckPriceDetailByOrderIds(List<String> truckOrderIds);
}
