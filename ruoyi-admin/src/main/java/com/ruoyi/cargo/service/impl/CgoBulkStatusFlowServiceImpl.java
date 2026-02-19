package com.ruoyi.cargo.service.impl;

import java.util.List;
import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.domain.CgoBulkStatusFlow;
import com.ruoyi.cargo.mapper.CgoBulkStatusFlowMapper;
import com.ruoyi.cargo.service.ICgoBulkStatusFlowService;
import com.ruoyi.common.utils.DateUtils;

/**
 * 散货订单状态流转Service业务层处理
 *
 * @author
 * @date 2025-11-11
 */
@Service
public class CgoBulkStatusFlowServiceImpl implements ICgoBulkStatusFlowService
{
    @Autowired
    private CgoBulkStatusFlowMapper cgoBulkStatusFlowMapper;

    @Override
    public CgoBulkStatusFlow selectStatusFlow(String currentStatus, String nextStatus, String allowRoleKey)
    {
        return cgoBulkStatusFlowMapper.selectStatusFlow(currentStatus, nextStatus, allowRoleKey);
    }

    @Override
    public List<CgoBulkStatusFlow> selectCgoBulkStatusFlowList(CgoBulkStatusFlow cgoBulkStatusFlow)
    {
        return cgoBulkStatusFlowMapper.selectCgoBulkStatusFlowList(cgoBulkStatusFlow);
    }

    @Override
    public CgoBulkStatusFlow selectCgoBulkStatusFlowById(Integer id)
    {
        return cgoBulkStatusFlowMapper.selectCgoBulkStatusFlowById(id);
    }

    @Override
    public List<String> selectAvailableNextStatus(String currentStatus, String allowRoleKey)
    {
        return cgoBulkStatusFlowMapper.selectAvailableNextStatus(currentStatus, allowRoleKey);
    }

    @Override
    public int insertCgoBulkStatusFlow(CgoBulkStatusFlow cgoBulkStatusFlow)
    {
        Date now = DateUtils.getNowDate();
        cgoBulkStatusFlow.setCreateTime(now);
        cgoBulkStatusFlow.setUpdateTime(now);
        cgoBulkStatusFlow.setIsDeleted(cgoBulkStatusFlow.getIsDeleted() == null ? 0 : cgoBulkStatusFlow.getIsDeleted());
        return cgoBulkStatusFlowMapper.insertCgoBulkStatusFlow(cgoBulkStatusFlow);
    }

    @Override
    public int updateCgoBulkStatusFlow(CgoBulkStatusFlow cgoBulkStatusFlow)
    {
        cgoBulkStatusFlow.setUpdateTime(DateUtils.getNowDate());
        return cgoBulkStatusFlowMapper.updateCgoBulkStatusFlow(cgoBulkStatusFlow);
    }

    @Override
    public int deleteCgoBulkStatusFlowById(Integer id)
    {
        return cgoBulkStatusFlowMapper.deleteCgoBulkStatusFlowById(id);
    }

    @Override
    public int deleteCgoBulkStatusFlowByIds(Integer[] ids)
    {
        return cgoBulkStatusFlowMapper.deleteCgoBulkStatusFlowByIds(ids);
    }
}

