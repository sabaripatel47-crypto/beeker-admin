package com.ruoyi.cargo.service;

import java.math.BigDecimal;

/**
 * 集卡价格计算服务接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ITruckPriceCalculationService 
{
    /**
     * 计算路程距离
     * 
     * @param originLat 起点纬度
     * @param originLng 起点经度
     * @param destinationLat 终点纬度
     * @param destinationLng 终点经度
     * @return 距离（公里）
     */
    public Double calculateDistance(BigDecimal originLat, BigDecimal originLng, 
                                   BigDecimal destinationLat, BigDecimal destinationLng);

    /**
     * 计算实际行驶距离
     * 
     * @param googleDistance Google Maps计算的距离
     * @return 实际行驶距离（公里）
     */
    public Double calculateActualDistance(Double googleDistance);

    /**
     * 获取成本系数
     * 
     * @param countryCode 国家代码
     * @return 成本系数
     */
    public BigDecimal getCostCoefficient(String countryCode);

    /**
     * 获取利润系数
     * 
     * @param userName 用户名
     * @return 利润系数
     */
    public BigDecimal getProfitCoefficient(String userName);

    /**
     * 获取客户企业等级
     * 
     * @return 企业等级
     */
    public String getCustomerLevel();

    /**
     * 获取客户企业等级的利润系数
     * 
     * @return 利润系数
     */
    public BigDecimal getCustomerLevelCoefficient();

    /**
     * 获取路程系数
     * 
     * @return 路程系数
     */
    public BigDecimal getKmCoefficient();

    /**
     * 获取固定费用
     * 
     * @param countryCode 国家代码
     * @return 固定费用
     */
    public BigDecimal getFixedFee(String countryCode);

    /**
     * 获取起步价
     * 
     * @param countryCode 国家代码
     * @return 起步价
     */
    public BigDecimal getStartPrice(String countryCode);

    /**
     * 计算总价格
     * 
     * @param actualDistance 实际行驶距离
     * @param costCoefficient 成本系数
     * @param profitCoefficient 利润系数
     * @param fixedFee 固定费用
     * @param extraPrice 额外路程费用
     * @return 总价格
     */
    public BigDecimal calculateTotalPrice(Double actualDistance, BigDecimal costCoefficient, 
                                        BigDecimal profitCoefficient, BigDecimal fixedFee, 
                                        BigDecimal extraPrice);

}
