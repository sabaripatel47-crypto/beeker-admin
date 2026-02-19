package com.ruoyi.cargo.service;

import java.math.BigDecimal;
import com.ruoyi.cargo.domain.dto.BulkQuotationRequest;
import com.ruoyi.cargo.domain.dto.BulkQuotationResponse;

/**
 * 散货价格计算Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface IBulkPriceCalculationService 
{
    /**
     * 计算散货价格（标准和加快运输方式）
     * 
     * @param request 询价请求
     * @return 价格响应
     */
    public BulkQuotationResponse calculateStandardPrice(BulkQuotationRequest request);

    /**
     * 计算散货价格（直送运输方式）
     * 
     * @param request 询价请求
     * @return 价格响应
     */
    public BulkQuotationResponse calculateDirectPrice(BulkQuotationRequest request);

    /**
     * 计算散货价格（直送运输方式 - 新逻辑）
     * 
     * @param request 询价请求
     * @return 价格响应
     */
    public BulkQuotationResponse calculateNewDirectPrice(BulkQuotationRequest request);

    /**
     * 计算Google Maps路程距离
     * s
     * @param pickupAddress 提货地址
     * @param deliveryAddress 送货地址
     * @return 路程距离（公里）
     */
    public Double calculateGoogleDistance(String pickupAddress, String deliveryAddress);

    /**
     * 计算Loading Meter
     * 
     * @param cargoList 货物列表
     * @return Loading Meter值
     */
    public Double calculateLoadingMeter(java.util.List<BulkQuotationRequest.CargoInfo> cargoList);

    /**
     * 计算货物总重量
     * 
     * @param cargoList 货物列表
     * @return 总重量（kg）
     */
    public Double calculateTotalWeight(java.util.List<BulkQuotationRequest.CargoInfo> cargoList);

    /**
     * 计算额外需求价格
     * 
     * @param extraRequirements 额外需求
     * @return 额外需求价格
     */
    public BigDecimal calculateExtraRequirementPrice(BulkQuotationRequest.ExtraRequirements extraRequirements);

}
