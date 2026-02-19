package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoBulkOrderStatusMapper;
import com.ruoyi.cargo.domain.CgoBulkOrderStatus;
import com.ruoyi.cargo.service.ICgoBulkOrderStatusService;

/**
 * 散货订单状态Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoBulkOrderStatusServiceImpl implements ICgoBulkOrderStatusService 
{
    @Autowired
    private CgoBulkOrderStatusMapper cgoBulkOrderStatusMapper;

    /**
     * 查询散货订单状态
     * 
     * @param id 散货订单状态主键
     * @return 散货订单状态
     */
    @Override
    public CgoBulkOrderStatus selectCgoBulkOrderStatusById(Long id)
    {
        return cgoBulkOrderStatusMapper.selectCgoBulkOrderStatusById(id);
    }

    /**
     * 查询散货订单状态列表
     * 
     * @param cgoBulkOrderStatus 散货订单状态
     * @return 散货订单状态
     */
    @Override
    public List<CgoBulkOrderStatus> selectCgoBulkOrderStatusList(CgoBulkOrderStatus cgoBulkOrderStatus)
    {
        return cgoBulkOrderStatusMapper.selectCgoBulkOrderStatusList(cgoBulkOrderStatus);
    }

    /**
     * 新增散货订单状态
     * 
     * @param cgoBulkOrderStatus 散货订单状态
     * @return 结果
     */
    @Override
    public int insertCgoBulkOrderStatus(CgoBulkOrderStatus cgoBulkOrderStatus)
    {
        cgoBulkOrderStatus.setCreateTime(DateUtils.getNowDate());
        cgoBulkOrderStatus.setUpdateTime(DateUtils.getNowDate());
        cgoBulkOrderStatus.setIsDeleted(0L);
        return cgoBulkOrderStatusMapper.insertCgoBulkOrderStatus(cgoBulkOrderStatus);
    }

    /**
     * 修改散货订单状态
     * 
     * @param cgoBulkOrderStatus 散货订单状态
     * @return 结果
     */
    @Override
    public int updateCgoBulkOrderStatus(CgoBulkOrderStatus cgoBulkOrderStatus)
    {
        cgoBulkOrderStatus.setUpdateTime(DateUtils.getNowDate());
        return cgoBulkOrderStatusMapper.updateCgoBulkOrderStatus(cgoBulkOrderStatus);
    }

    /**
     * 批量删除散货订单状态
     * 
     * @param ids 需要删除的散货订单状态主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkOrderStatusByIds(Long[] ids)
    {
        return cgoBulkOrderStatusMapper.deleteCgoBulkOrderStatusByIds(ids);
    }

    /**
     * 删除散货订单状态信息
     * 
     * @param id 散货订单状态主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkOrderStatusById(Long id)
    {
        return cgoBulkOrderStatusMapper.deleteCgoBulkOrderStatusById(id);
    }
}
