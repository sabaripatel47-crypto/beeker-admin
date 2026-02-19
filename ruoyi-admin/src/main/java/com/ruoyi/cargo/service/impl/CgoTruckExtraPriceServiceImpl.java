package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoTruckExtraPriceMapper;
import com.ruoyi.cargo.domain.CgoTruckExtraPrice;
import com.ruoyi.cargo.service.ICgoTruckExtraPriceService;

/**
 * 集卡额外费用Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoTruckExtraPriceServiceImpl implements ICgoTruckExtraPriceService 
{
    @Autowired
    private CgoTruckExtraPriceMapper cgoTruckExtraPriceMapper;

    /**
     * 查询集卡额外费用
     * 
     * @param id 集卡额外费用主键
     * @return 集卡额外费用
     */
    @Override
    public CgoTruckExtraPrice selectCgoTruckExtraPriceById(Long id)
    {
        return cgoTruckExtraPriceMapper.selectCgoTruckExtraPriceById(id);
    }

    /**
     * 查询集卡额外费用列表
     * 
     * @param cgoTruckExtraPrice 集卡额外费用
     * @return 集卡额外费用
     */
    @Override
    public List<CgoTruckExtraPrice> selectCgoTruckExtraPriceList(CgoTruckExtraPrice cgoTruckExtraPrice)
    {
        return cgoTruckExtraPriceMapper.selectCgoTruckExtraPriceList(cgoTruckExtraPrice);
    }

    /**
     * 根据订单ID查询集卡额外费用列表
     * 
     * @param truckOrderId 集卡订单ID
     * @return 集卡额外费用集合
     */
    @Override
    public List<CgoTruckExtraPrice> selectCgoTruckExtraPriceByOrderId(String truckOrderId)
    {
        return cgoTruckExtraPriceMapper.selectCgoTruckExtraPriceByOrderId(truckOrderId);
    }

    /**
     * 根据订单ID列表批量查询集卡额外费用列表
     * 
     * @param truckOrderIds 集卡订单ID列表
     * @return 集卡额外费用集合
     */
    @Override
    public List<CgoTruckExtraPrice> selectCgoTruckExtraPriceByOrderIds(List<String> truckOrderIds)
    {
        if (truckOrderIds == null || truckOrderIds.isEmpty()) {
            return new java.util.ArrayList<>();
        }
        return cgoTruckExtraPriceMapper.selectCgoTruckExtraPriceByOrderIds(truckOrderIds);
    }

    /**
     * 新增集卡额外费用
     * 
     * @param cgoTruckExtraPrice 集卡额外费用
     * @return 结果
     */
    @Override
    public int insertCgoTruckExtraPrice(CgoTruckExtraPrice cgoTruckExtraPrice)
    {
        cgoTruckExtraPrice.setCreateTime(DateUtils.getNowDate());
//        cgoTruckExtraPrice.setUpdateTime(DateUtils.getNowDate());
        return cgoTruckExtraPriceMapper.insertCgoTruckExtraPrice(cgoTruckExtraPrice);
    }

    /**
     * 修改集卡额外费用
     * 
     * @param cgoTruckExtraPrice 集卡额外费用
     * @return 结果
     */
    @Override
    public int updateCgoTruckExtraPrice(CgoTruckExtraPrice cgoTruckExtraPrice)
    {
        cgoTruckExtraPrice.setUpdateTime(DateUtils.getNowDate());
        return cgoTruckExtraPriceMapper.updateCgoTruckExtraPrice(cgoTruckExtraPrice);
    }

    /**
     * 批量删除集卡额外费用
     * 
     * @param ids 需要删除的集卡额外费用主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckExtraPriceByIds(Long[] ids)
    {
        return cgoTruckExtraPriceMapper.deleteCgoTruckExtraPriceByIds(ids);
    }

    /**
     * 删除集卡额外费用信息
     * 
     * @param id 集卡额外费用主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckExtraPriceById(Long id)
    {
        return cgoTruckExtraPriceMapper.deleteCgoTruckExtraPriceById(id);
    }

    /**
     * 根据订单ID删除集卡额外费用
     * 
     * @param truckOrderId 集卡订单ID
     * @return 结果
     */
    @Override
    public int deleteCgoTruckExtraPriceByOrderId(String truckOrderId)
    {
        return cgoTruckExtraPriceMapper.deleteCgoTruckExtraPriceByOrderId(truckOrderId);
    }
}
