package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckRouteDetail;

/**
 * 集卡路线信息Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoTruckRouteDetailMapper 
{
    /**
     * 查询集卡路线信息
     * 
     * @param id 集卡路线信息主键
     * @return 集卡路线信息
     */
    public CgoTruckRouteDetail selectCgoTruckRouteDetailById(Long id);

    /**
     * 查询集卡路线信息列表
     * 
     * @param cgoTruckRouteDetail 集卡路线信息
     * @return 集卡路线信息集合
     */
    public List<CgoTruckRouteDetail> selectCgoTruckRouteDetailList(CgoTruckRouteDetail cgoTruckRouteDetail);

    /**
     * 新增集卡路线信息
     * 
     * @param cgoTruckRouteDetail 集卡路线信息
     * @return 结果
     */
    public int insertCgoTruckRouteDetail(CgoTruckRouteDetail cgoTruckRouteDetail);

    /**
     * 修改集卡路线信息
     * 
     * @param cgoTruckRouteDetail 集卡路线信息
     * @return 结果
     */
    public int updateCgoTruckRouteDetail(CgoTruckRouteDetail cgoTruckRouteDetail);

    /**
     * 删除集卡路线信息
     * 
     * @param id 集卡路线信息主键
     * @return 结果
     */
    public int deleteCgoTruckRouteDetailById(Long id);

    /**
     * 批量删除集卡路线信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoTruckRouteDetailByIds(Long[] ids);

    /**
     * 根据订单ID查询集卡路线信息
     * 
     * @param truckOrderId 订单ID
     * @return 集卡路线信息
     */
    public CgoTruckRouteDetail selectCgoTruckRouteDetailByOrderId(String truckOrderId);

    /**
     * 根据多个订单ID批量查询集卡路线信息
     * 
     * @param truckOrderIds 订单ID列表
     * @return 集卡路线信息集合
     */
    public List<CgoTruckRouteDetail> selectCgoTruckRouteDetailByOrderIds(List<String> truckOrderIds);
}
