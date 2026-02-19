package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckCargoDetail;

/**
 * 集卡货物信息Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoTruckCargoDetailMapper 
{
    /**
     * 查询集卡货物信息
     * 
     * @param id 集卡货物信息主键
     * @return 集卡货物信息
     */
    public CgoTruckCargoDetail selectCgoTruckCargoDetailById(Long id);

    /**
     * 查询集卡货物信息列表
     * 
     * @param cgoTruckCargoDetail 集卡货物信息
     * @return 集卡货物信息集合
     */
    public List<CgoTruckCargoDetail> selectCgoTruckCargoDetailList(CgoTruckCargoDetail cgoTruckCargoDetail);

    /**
     * 新增集卡货物信息
     * 
     * @param cgoTruckCargoDetail 集卡货物信息
     * @return 结果
     */
    public int insertCgoTruckCargoDetail(CgoTruckCargoDetail cgoTruckCargoDetail);

    /**
     * 修改集卡货物信息
     * 
     * @param cgoTruckCargoDetail 集卡货物信息
     * @return 结果
     */
    public int updateCgoTruckCargoDetail(CgoTruckCargoDetail cgoTruckCargoDetail);

    /**
     * 删除集卡货物信息
     * 
     * @param id 集卡货物信息主键
     * @return 结果
     */
    public int deleteCgoTruckCargoDetailById(Long id);

    /**
     * 批量删除集卡货物信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoTruckCargoDetailByIds(Long[] ids);

    /**
     * 根据订单ID查询集卡货物信息
     * 
     * @param truckOrderId 订单ID
     * @return 集卡货物信息
     */
    public CgoTruckCargoDetail selectCgoTruckCargoDetailByOrderId(String truckOrderId);

    /**
     * 根据多个订单ID批量查询集卡货物信息
     * 
     * @param truckOrderIds 订单ID列表
     * @return 集卡货物信息集合
     */
    public List<CgoTruckCargoDetail> selectCgoTruckCargoDetailByOrderIds(List<String> truckOrderIds);
}
