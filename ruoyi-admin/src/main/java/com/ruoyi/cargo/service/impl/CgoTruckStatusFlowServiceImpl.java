package com.ruoyi.cargo.service.impl;

import java.util.List;
import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.domain.CgoTruckStatusFlow;
import com.ruoyi.cargo.mapper.CgoTruckStatusFlowMapper;
import com.ruoyi.cargo.service.ICgoTruckStatusFlowService;
import com.ruoyi.common.utils.DateUtils;

/**
 * 集卡订单状态流转Service业务层处理
 *
 * @author
 * @date 2025-11-11
 */
@Service
public class CgoTruckStatusFlowServiceImpl implements ICgoTruckStatusFlowService
{
    @Autowired
    private CgoTruckStatusFlowMapper cgoTruckStatusFlowMapper;

    @Override
    public CgoTruckStatusFlow selectStatusFlow(String currentStatus, String nextStatus, String allowRoleKey)
    {
        return cgoTruckStatusFlowMapper.selectStatusFlow(currentStatus, nextStatus, allowRoleKey);
    }

    @Override
    public List<CgoTruckStatusFlow> selectCgoTruckStatusFlowList(CgoTruckStatusFlow cgoTruckStatusFlow)
    {
        return cgoTruckStatusFlowMapper.selectCgoTruckStatusFlowList(cgoTruckStatusFlow);
    }

    @Override
    public CgoTruckStatusFlow selectCgoTruckStatusFlowById(Integer id)
    {
        return cgoTruckStatusFlowMapper.selectCgoTruckStatusFlowById(id);
    }

    @Override
    public List<String> selectAvailableNextStatus(String currentStatus, String allowRoleKey)
    {
        return cgoTruckStatusFlowMapper.selectAvailableNextStatus(currentStatus, allowRoleKey);
    }

    @Override
    public int insertCgoTruckStatusFlow(CgoTruckStatusFlow cgoTruckStatusFlow)
    {
        Date now = DateUtils.getNowDate();
        cgoTruckStatusFlow.setCreateTime(now);
        cgoTruckStatusFlow.setUpdateTime(now);
        cgoTruckStatusFlow.setIsDeleted(cgoTruckStatusFlow.getIsDeleted() == null ? 0 : cgoTruckStatusFlow.getIsDeleted());
        return cgoTruckStatusFlowMapper.insertCgoTruckStatusFlow(cgoTruckStatusFlow);
    }

    @Override
    public int updateCgoTruckStatusFlow(CgoTruckStatusFlow cgoTruckStatusFlow)
    {
        cgoTruckStatusFlow.setUpdateTime(DateUtils.getNowDate());
        return cgoTruckStatusFlowMapper.updateCgoTruckStatusFlow(cgoTruckStatusFlow);
    }

    @Override
    public int deleteCgoTruckStatusFlowById(Integer id)
    {
        return cgoTruckStatusFlowMapper.deleteCgoTruckStatusFlowById(id);
    }

    @Override
    public int deleteCgoTruckStatusFlowByIds(Integer[] ids)
    {
        return cgoTruckStatusFlowMapper.deleteCgoTruckStatusFlowByIds(ids);
    }
}

