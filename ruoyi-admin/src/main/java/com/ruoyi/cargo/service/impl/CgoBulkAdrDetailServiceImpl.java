package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoBulkAdrDetailMapper;
import com.ruoyi.cargo.domain.CgoBulkAdrDetail;
import com.ruoyi.cargo.service.ICgoBulkAdrDetailService;

/**
 * 散货ADR信息Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoBulkAdrDetailServiceImpl implements ICgoBulkAdrDetailService 
{
    @Autowired
    private CgoBulkAdrDetailMapper cgoBulkAdrDetailMapper;

    /**
     * 查询散货ADR信息
     * 
     * @param id 散货ADR信息主键
     * @return 散货ADR信息
     */
    @Override
    public CgoBulkAdrDetail selectCgoBulkAdrDetailById(Long id)
    {
        return cgoBulkAdrDetailMapper.selectCgoBulkAdrDetailById(id);
    }

    /**
     * 查询散货ADR信息列表
     * 
     * @param cgoBulkAdrDetail 散货ADR信息
     * @return 散货ADR信息
     */
    @Override
    public List<CgoBulkAdrDetail> selectCgoBulkAdrDetailList(CgoBulkAdrDetail cgoBulkAdrDetail)
    {
        return cgoBulkAdrDetailMapper.selectCgoBulkAdrDetailList(cgoBulkAdrDetail);
    }

    /**
     * 根据订单ID查询散货ADR信息列表
     * 
     * @param bulkOrderId 散货订单ID
     * @return 散货ADR信息集合
     */
    @Override
    public List<CgoBulkAdrDetail> selectCgoBulkAdrDetailListByOrderId(String bulkOrderId)
    {
        return cgoBulkAdrDetailMapper.selectCgoBulkAdrDetailListByOrderId(bulkOrderId);
    }

    /**
     * 新增散货ADR信息
     * 
     * @param cgoBulkAdrDetail 散货ADR信息
     * @return 结果
     */
    @Override
    public int insertCgoBulkAdrDetail(CgoBulkAdrDetail cgoBulkAdrDetail)
    {
        cgoBulkAdrDetail.setCreateTime(DateUtils.getNowDate());
        return cgoBulkAdrDetailMapper.insertCgoBulkAdrDetail(cgoBulkAdrDetail);
    }

    /**
     * 修改散货ADR信息
     * 
     * @param cgoBulkAdrDetail 散货ADR信息
     * @return 结果
     */
    @Override
    public int updateCgoBulkAdrDetail(CgoBulkAdrDetail cgoBulkAdrDetail)
    {
        return cgoBulkAdrDetailMapper.updateCgoBulkAdrDetail(cgoBulkAdrDetail);
    }

    /**
     * 批量删除散货ADR信息
     * 
     * @param ids 需要删除的散货ADR信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkAdrDetailByIds(Long[] ids)
    {
        return cgoBulkAdrDetailMapper.deleteCgoBulkAdrDetailByIds(ids);
    }

    /**
     * 删除散货ADR信息信息
     * 
     * @param id 散货ADR信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkAdrDetailById(Long id)
    {
        return cgoBulkAdrDetailMapper.deleteCgoBulkAdrDetailById(id);
    }
}
