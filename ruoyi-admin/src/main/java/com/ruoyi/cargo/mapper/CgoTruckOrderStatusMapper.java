package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckOrderStatus;
import org.apache.ibatis.annotations.Param;

/**
 * 集卡订单状态Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoTruckOrderStatusMapper 
{
    /**
     * 查询集卡订单状态
     * 
     * @param id 集卡订单状态主键
     * @return 集卡订单状态
     */
    public CgoTruckOrderStatus selectCgoTruckOrderStatusById(Long id);

    /**
     * 查询集卡订单状态列表
     * 
     * @param cgoTruckOrderStatus 集卡订单状态
     * @return 集卡订单状态集合
     */
    public List<CgoTruckOrderStatus> selectCgoTruckOrderStatusList(CgoTruckOrderStatus cgoTruckOrderStatus);

    /**
     * 新增集卡订单状态
     * 
     * @param cgoTruckOrderStatus 集卡订单状态
     * @return 结果
     */
    public int insertCgoTruckOrderStatus(CgoTruckOrderStatus cgoTruckOrderStatus);

    /**
     * 修改集卡订单状态
     * 
     * @param cgoTruckOrderStatus 集卡订单状态
     * @return 结果
     */
    public int updateCgoTruckOrderStatus(CgoTruckOrderStatus cgoTruckOrderStatus);

    /**
     * 删除集卡订单状态
     * 
     * @param id 集卡订单状态主键
     * @return 结果
     */
    public int deleteCgoTruckOrderStatusById(Long id);

    /**
     * 批量删除集卡订单状态
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoTruckOrderStatusByIds(Long[] ids);
}
