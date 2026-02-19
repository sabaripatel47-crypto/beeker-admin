package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoBulkExtraPriceMapper;
import com.ruoyi.cargo.domain.CgoBulkExtraPrice;
import com.ruoyi.cargo.service.ICgoBulkExtraPriceService;

/**
 * 散货额外费用Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoBulkExtraPriceServiceImpl implements ICgoBulkExtraPriceService 
{
    @Autowired
    private CgoBulkExtraPriceMapper cgoBulkExtraPriceMapper;

    /**
     * 查询散货额外费用
     * 
     * @param id 散货额外费用主键
     * @return 散货额外费用
     */
    @Override
    public CgoBulkExtraPrice selectCgoBulkExtraPriceById(Long id)
    {
        return cgoBulkExtraPriceMapper.selectCgoBulkExtraPriceById(id);
    }

    /**
     * 查询散货额外费用列表
     * 
     * @param cgoBulkExtraPrice 散货额外费用
     * @return 散货额外费用
     */
    @Override
    public List<CgoBulkExtraPrice> selectCgoBulkExtraPriceList(CgoBulkExtraPrice cgoBulkExtraPrice)
    {
        return cgoBulkExtraPriceMapper.selectCgoBulkExtraPriceList(cgoBulkExtraPrice);
    }

    /**
     * 根据订单ID查询散货额外费用列表
     * 
     * @param bulkOrderId 散货订单ID
     * @return 散货额外费用集合
     */
    @Override
    public List<CgoBulkExtraPrice> selectCgoBulkExtraPriceByOrderId(String bulkOrderId)
    {
        return cgoBulkExtraPriceMapper.selectCgoBulkExtraPriceByOrderId(bulkOrderId);
    }

    /**
     * 根据订单ID列表批量查询散货额外费用列表
     * 
     * @param bulkOrderIds 散货订单ID列表
     * @return 散货额外费用集合
     */
    @Override
    public List<CgoBulkExtraPrice> selectCgoBulkExtraPriceByOrderIds(List<String> bulkOrderIds)
    {
        if (bulkOrderIds == null || bulkOrderIds.isEmpty()) {
            return new java.util.ArrayList<>();
        }
        return cgoBulkExtraPriceMapper.selectCgoBulkExtraPriceByOrderIds(bulkOrderIds);
    }

    /**
     * 新增散货额外费用
     * 
     * @param cgoBulkExtraPrice 散货额外费用
     * @return 结果
     */
    @Override
    public int insertCgoBulkExtraPrice(CgoBulkExtraPrice cgoBulkExtraPrice)
    {
        cgoBulkExtraPrice.setCreateTime(DateUtils.getNowDate());
//        cgoBulkExtraPrice.setUpdateTime(DateUtils.getNowDate());
//        cgoBulkExtraPrice.setIsDeleted(0L);
        return cgoBulkExtraPriceMapper.insertCgoBulkExtraPrice(cgoBulkExtraPrice);
    }

    /**
     * 修改散货额外费用
     * 
     * @param cgoBulkExtraPrice 散货额外费用
     * @return 结果
     */
    @Override
    public int updateCgoBulkExtraPrice(CgoBulkExtraPrice cgoBulkExtraPrice)
    {
        cgoBulkExtraPrice.setUpdateTime(DateUtils.getNowDate());
        return cgoBulkExtraPriceMapper.updateCgoBulkExtraPrice(cgoBulkExtraPrice);
    }

    /**
     * 批量删除散货额外费用
     * 
     * @param ids 需要删除的散货额外费用主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkExtraPriceByIds(Long[] ids)
    {
        return cgoBulkExtraPriceMapper.deleteCgoBulkExtraPriceByIds(ids);
    }

    /**
     * 删除散货额外费用信息
     * 
     * @param id 散货额外费用主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkExtraPriceById(Long id)
    {
        return cgoBulkExtraPriceMapper.deleteCgoBulkExtraPriceById(id);
    }
}
