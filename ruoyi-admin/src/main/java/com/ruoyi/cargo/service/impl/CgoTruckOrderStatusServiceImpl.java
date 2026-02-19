package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoTruckOrderStatusMapper;
import com.ruoyi.cargo.domain.CgoTruckOrderStatus;
import com.ruoyi.cargo.service.ICgoTruckOrderStatusService;

/**
 * 集卡订单状态Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoTruckOrderStatusServiceImpl implements ICgoTruckOrderStatusService 
{
    @Autowired
    private CgoTruckOrderStatusMapper cgoTruckOrderStatusMapper;

    /**
     * 查询集卡订单状态
     * 
     * @param id 集卡订单状态主键
     * @return 集卡订单状态
     */
    @Override
    public CgoTruckOrderStatus selectCgoTruckOrderStatusById(Long id)
    {
        return cgoTruckOrderStatusMapper.selectCgoTruckOrderStatusById(id);
    }

    /**
     * 查询集卡订单状态列表
     * 
     * @param cgoTruckOrderStatus 集卡订单状态
     * @return 集卡订单状态
     */
    @Override
    public List<CgoTruckOrderStatus> selectCgoTruckOrderStatusList(CgoTruckOrderStatus cgoTruckOrderStatus)
    {
        return cgoTruckOrderStatusMapper.selectCgoTruckOrderStatusList(cgoTruckOrderStatus);
    }

    /**
     * 新增集卡订单状态
     * 
     * @param cgoTruckOrderStatus 集卡订单状态
     * @return 结果
     */
    @Override
    public int insertCgoTruckOrderStatus(CgoTruckOrderStatus cgoTruckOrderStatus)
    {
        cgoTruckOrderStatus.setCreateTime(DateUtils.getNowDate());
        cgoTruckOrderStatus.setUpdateTime(DateUtils.getNowDate());
        cgoTruckOrderStatus.setIsDeleted(0L);
        return cgoTruckOrderStatusMapper.insertCgoTruckOrderStatus(cgoTruckOrderStatus);
    }

    /**
     * 修改集卡订单状态
     * 
     * @param cgoTruckOrderStatus 集卡订单状态
     * @return 结果
     */
    @Override
    public int updateCgoTruckOrderStatus(CgoTruckOrderStatus cgoTruckOrderStatus)
    {
        cgoTruckOrderStatus.setUpdateTime(DateUtils.getNowDate());
        return cgoTruckOrderStatusMapper.updateCgoTruckOrderStatus(cgoTruckOrderStatus);
    }

    /**
     * 批量删除集卡订单状态
     * 
     * @param ids 需要删除的集卡订单状态主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckOrderStatusByIds(Long[] ids)
    {
        return cgoTruckOrderStatusMapper.deleteCgoTruckOrderStatusByIds(ids);
    }

    /**
     * 删除集卡订单状态信息
     * 
     * @param id 集卡订单状态主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckOrderStatusById(Long id)
    {
        return cgoTruckOrderStatusMapper.deleteCgoTruckOrderStatusById(id);
    }
}
