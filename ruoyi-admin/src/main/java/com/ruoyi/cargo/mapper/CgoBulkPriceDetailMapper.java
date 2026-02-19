package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkPriceDetail;

/**
 * 散货价格详情Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkPriceDetailMapper 
{
    /**
     * 查询散货价格详情
     * 
     * @param id 散货价格详情主键
     * @return 散货价格详情
     */
    public CgoBulkPriceDetail selectCgoBulkPriceDetailById(Long id);

    /**
     * 查询散货价格详情列表
     * 
     * @param cgoBulkPriceDetail 散货价格详情
     * @return 散货价格详情集合
     */
    public List<CgoBulkPriceDetail> selectCgoBulkPriceDetailList(CgoBulkPriceDetail cgoBulkPriceDetail);

    /**
     * 新增散货价格详情
     * 
     * @param cgoBulkPriceDetail 散货价格详情
     * @return 结果
     */
    public int insertCgoBulkPriceDetail(CgoBulkPriceDetail cgoBulkPriceDetail);

    /**
     * 修改散货价格详情
     * 
     * @param cgoBulkPriceDetail 散货价格详情
     * @return 结果
     */
    public int updateCgoBulkPriceDetail(CgoBulkPriceDetail cgoBulkPriceDetail);

    /**
     * 删除散货价格详情
     * 
     * @param id 散货价格详情主键
     * @return 结果
     */
    public int deleteCgoBulkPriceDetailById(Long id);

    /**
     * 批量删除散货价格详情
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkPriceDetailByIds(Long[] ids);

    /**
     * 根据订单ID查询散货价格详情
     * 
     * @param bulkOrderId 订单ID
     * @return 散货价格详情
     */
    public CgoBulkPriceDetail selectCgoBulkPriceDetailByOrderId(String bulkOrderId);

    /**
     * 根据多个订单ID批量查询散货价格详情
     * 
     * @param bulkOrderIds 订单ID列表
     * @return 散货价格详情集合
     */
    public List<CgoBulkPriceDetail> selectCgoBulkPriceDetailByOrderIds(List<String> bulkOrderIds);

}
