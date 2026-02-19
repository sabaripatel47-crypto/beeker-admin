package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckContainerDetail;

/**
 * 集卡集装箱信息Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoTruckContainerDetailMapper 
{
    /**
     * 查询集卡集装箱信息
     * 
     * @param id 集卡集装箱信息主键
     * @return 集卡集装箱信息
     */
    public CgoTruckContainerDetail selectCgoTruckContainerDetailById(Long id);

    /**
     * 查询集卡集装箱信息列表
     * 
     * @param cgoTruckContainerDetail 集卡集装箱信息
     * @return 集卡集装箱信息集合
     */
    public List<CgoTruckContainerDetail> selectCgoTruckContainerDetailList(CgoTruckContainerDetail cgoTruckContainerDetail);

    /**
     * 新增集卡集装箱信息
     * 
     * @param cgoTruckContainerDetail 集卡集装箱信息
     * @return 结果
     */
    public int insertCgoTruckContainerDetail(CgoTruckContainerDetail cgoTruckContainerDetail);

    /**
     * 修改集卡集装箱信息
     * 
     * @param cgoTruckContainerDetail 集卡集装箱信息
     * @return 结果
     */
    public int updateCgoTruckContainerDetail(CgoTruckContainerDetail cgoTruckContainerDetail);

    /**
     * 删除集卡集装箱信息
     * 
     * @param id 集卡集装箱信息主键
     * @return 结果
     */
    public int deleteCgoTruckContainerDetailById(Long id);

    /**
     * 批量删除集卡集装箱信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoTruckContainerDetailByIds(Long[] ids);

    /**
     * 根据订单ID查询集卡集装箱信息
     * 
     * @param truckOrderId 订单ID
     * @return 集卡集装箱信息
     */
    public CgoTruckContainerDetail selectCgoTruckContainerDetailByOrderId(String truckOrderId);

    /**
     * 根据多个订单ID批量查询集卡集装箱信息
     * 
     * @param truckOrderIds 订单ID列表
     * @return 集卡集装箱信息集合
     */
    public List<CgoTruckContainerDetail> selectCgoTruckContainerDetailByOrderIds(List<String> truckOrderIds);
}
