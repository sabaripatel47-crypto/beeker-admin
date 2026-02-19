package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkTransportInfo;

/**
 * 散货运输详情信息Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkTransportInfoMapper 
{
    /**
     * 查询散货运输详情信息
     * 
     * @param id 散货运输详情信息主键
     * @return 散货运输详情信息
     */
    public CgoBulkTransportInfo selectCgoBulkTransportInfoById(Long id);

    /**
     * 查询散货运输详情信息列表
     * 
     * @param cgoBulkTransportInfo 散货运输详情信息
     * @return 散货运输详情信息集合
     */
    public List<CgoBulkTransportInfo> selectCgoBulkTransportInfoList(CgoBulkTransportInfo cgoBulkTransportInfo);

    /**
     * 新增散货运输详情信息
     * 
     * @param cgoBulkTransportInfo 散货运输详情信息
     * @return 结果
     */
    public int insertCgoBulkTransportInfo(CgoBulkTransportInfo cgoBulkTransportInfo);

    /**
     * 修改散货运输详情信息
     * 
     * @param cgoBulkTransportInfo 散货运输详情信息
     * @return 结果
     */
    public int updateCgoBulkTransportInfo(CgoBulkTransportInfo cgoBulkTransportInfo);

    /**
     * 删除散货运输详情信息
     * 
     * @param id 散货运输详情信息主键
     * @return 结果
     */
    public int deleteCgoBulkTransportInfoById(Long id);

    /**
     * 批量删除散货运输详情信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkTransportInfoByIds(Long[] ids);

    /**
     * 根据订单ID查询散货运输详情信息
     * 
     * @param bulkOrderId 订单ID
     * @return 散货运输详情信息
     */
    public CgoBulkTransportInfo selectCgoBulkTransportInfoByOrderId(String bulkOrderId);

    /**
     * 根据多个订单ID批量查询散货运输详情信息
     * 
     * @param bulkOrderIds 订单ID列表
     * @return 散货运输详情信息集合
     */
    public List<CgoBulkTransportInfo> selectCgoBulkTransportInfoByOrderIds(List<String> bulkOrderIds);

}
