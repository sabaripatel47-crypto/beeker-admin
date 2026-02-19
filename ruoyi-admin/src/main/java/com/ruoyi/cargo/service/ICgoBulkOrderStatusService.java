package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkOrderStatus;

/**
 * 散货订单状态Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoBulkOrderStatusService 
{
    /**
     * 查询散货订单状态
     * 
     * @param id 散货订单状态主键
     * @return 散货订单状态
     */
    public CgoBulkOrderStatus selectCgoBulkOrderStatusById(Long id);

    /**
     * 查询散货订单状态列表
     * 
     * @param cgoBulkOrderStatus 散货订单状态
     * @return 散货订单状态集合
     */
    public List<CgoBulkOrderStatus> selectCgoBulkOrderStatusList(CgoBulkOrderStatus cgoBulkOrderStatus);

    /**
     * 新增散货订单状态
     * 
     * @param cgoBulkOrderStatus 散货订单状态
     * @return 结果
     */
    public int insertCgoBulkOrderStatus(CgoBulkOrderStatus cgoBulkOrderStatus);

    /**
     * 修改散货订单状态
     * 
     * @param cgoBulkOrderStatus 散货订单状态
     * @return 结果
     */
    public int updateCgoBulkOrderStatus(CgoBulkOrderStatus cgoBulkOrderStatus);

    /**
     * 批量删除散货订单状态
     * 
     * @param ids 需要删除的散货订单状态主键集合
     * @return 结果
     */
    public int deleteCgoBulkOrderStatusByIds(Long[] ids);

    /**
     * 删除散货订单状态信息
     * 
     * @param id 散货订单状态主键
     * @return 结果
     */
    public int deleteCgoBulkOrderStatusById(Long id);
}
