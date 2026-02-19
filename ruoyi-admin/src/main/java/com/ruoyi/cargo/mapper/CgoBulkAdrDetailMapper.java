package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkAdrDetail;

/**
 * 散货ADR信息Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkAdrDetailMapper 
{
    /**
     * 查询散货ADR信息
     * 
     * @param id 散货ADR信息主键
     * @return 散货ADR信息
     */
    public CgoBulkAdrDetail selectCgoBulkAdrDetailById(Long id);

    /**
     * 查询散货ADR信息列表
     * 
     * @param cgoBulkAdrDetail 散货ADR信息
     * @return 散货ADR信息集合
     */
    public List<CgoBulkAdrDetail> selectCgoBulkAdrDetailList(CgoBulkAdrDetail cgoBulkAdrDetail);

    /**
     * 根据订单ID查询散货ADR信息列表
     * 
     * @param bulkOrderId 散货订单ID
     * @return 散货ADR信息集合
     */
    public List<CgoBulkAdrDetail> selectCgoBulkAdrDetailListByOrderId(String bulkOrderId);

    /**
     * 根据多个订单ID批量查询散货ADR信息列表
     * 
     * @param bulkOrderIds 散货订单ID列表
     * @return 散货ADR信息集合
     */
    public List<CgoBulkAdrDetail> selectCgoBulkAdrDetailListByOrderIds(List<String> bulkOrderIds);

    /**
     * 新增散货ADR信息
     * 
     * @param cgoBulkAdrDetail 散货ADR信息
     * @return 结果
     */
    public int insertCgoBulkAdrDetail(CgoBulkAdrDetail cgoBulkAdrDetail);

    /**
     * 修改散货ADR信息
     * 
     * @param cgoBulkAdrDetail 散货ADR信息
     * @return 结果
     */
    public int updateCgoBulkAdrDetail(CgoBulkAdrDetail cgoBulkAdrDetail);

    /**
     * 删除散货ADR信息
     * 
     * @param id 散货ADR信息主键
     * @return 结果
     */
    public int deleteCgoBulkAdrDetailById(Long id);

    /**
     * 批量删除散货ADR信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkAdrDetailByIds(Long[] ids);
}
