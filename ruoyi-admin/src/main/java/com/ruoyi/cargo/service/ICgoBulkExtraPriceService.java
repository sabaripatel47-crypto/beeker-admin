package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkExtraPrice;

/**
 * 散货额外费用Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoBulkExtraPriceService 
{
    /**
     * 查询散货额外费用
     * 
     * @param id 散货额外费用主键
     * @return 散货额外费用
     */
    public CgoBulkExtraPrice selectCgoBulkExtraPriceById(Long id);

    /**
     * 查询散货额外费用列表
     * 
     * @param cgoBulkExtraPrice 散货额外费用
     * @return 散货额外费用集合
     */
    public List<CgoBulkExtraPrice> selectCgoBulkExtraPriceList(CgoBulkExtraPrice cgoBulkExtraPrice);

    /**
     * 根据订单ID查询散货额外费用列表
     * 
     * @param bulkOrderId 散货订单ID
     * @return 散货额外费用集合
     */
    public List<CgoBulkExtraPrice> selectCgoBulkExtraPriceByOrderId(String bulkOrderId);

    /**
     * 根据订单ID列表批量查询散货额外费用列表
     * 
     * @param bulkOrderIds 散货订单ID列表
     * @return 散货额外费用集合
     */
    public List<CgoBulkExtraPrice> selectCgoBulkExtraPriceByOrderIds(List<String> bulkOrderIds);

    /**
     * 新增散货额外费用
     * 
     * @param cgoBulkExtraPrice 散货额外费用
     * @return 结果
     */
    public int insertCgoBulkExtraPrice(CgoBulkExtraPrice cgoBulkExtraPrice);

    /**
     * 修改散货额外费用
     * 
     * @param cgoBulkExtraPrice 散货额外费用
     * @return 结果
     */
    public int updateCgoBulkExtraPrice(CgoBulkExtraPrice cgoBulkExtraPrice);

    /**
     * 批量删除散货额外费用
     * 
     * @param ids 需要删除的散货额外费用主键集合
     * @return 结果
     */
    public int deleteCgoBulkExtraPriceByIds(Long[] ids);

    /**
     * 删除散货额外费用信息
     * 
     * @param id 散货额外费用主键
     * @return 结果
     */
    public int deleteCgoBulkExtraPriceById(Long id);
}
