package com.ruoyi.cargo.domain.dto;

import java.math.BigDecimal;

/**
 * 散货询价响应对象
 * 
 * @author A1
 * @date 2025-01-24
 */
public class BulkQuotationResponse
{
    /** 是否成功 */
    private Boolean success;

    /** 消息 */
    private String message;

    /** 散货订单号 */
    private String bulkOrderId;

    /** 额外需求价格 */
    private BigDecimal extraRequirementPrice;

    /** 预约取货费用 */
    private BigDecimal appointmentCollection;

    /** 预约送货费用 */
    private BigDecimal appointmentDelivery;

    /** 送货前电话通知费用 */
    private BigDecimal callBeforeDelivery;

    /** 保险费用 */
    private BigDecimal insurancePrice;

    /** 环境保护费用 */
    private BigDecimal climateProtectionContributionPrice;

    /** 托盘置换费用 */
    private BigDecimal palletExchangePrice;

    /** 危险品费用 */
    private BigDecimal adrPrice;

    /** 送货前电话通知费用 */
    private BigDecimal callBeforeDeliveryPrice;

    /** 路线费用 */
    private BigDecimal transportPrice;

    /** 托盘置换费用单价 */
    private BigDecimal perPalletExchangePrice;

    /** 今日取货费用 */
    private BigDecimal pickUpTodayPrice;

    /** 私人个体收货费用 */
    private BigDecimal privateConsigneePrice;

    /** 总价格 */
    private BigDecimal totalPrice;

    /** 里程数 */
    private BigDecimal mileage;

    /** Google计算的距离 */
    private Double googleDistance;

    /** 货物总重量 */
    private Double totalWeight;

    /** 货物总loading meter */
    private Double totalLoadingMeter;

    /** 订单状态 */
    private String orderStatus;

    // 标准/加快运输计算时使用的系数
    /** 基础额外价格 */
    private BigDecimal baseExtraPrice;
    /** 最低价格门槛 */
    private BigDecimal lowestPriceThreshold;
    /** 高级额外价格 */
    private BigDecimal premiumExtraPrice;
    /** 每7.2km额外价格 */
    private BigDecimal extraPricePerKm;
    /** 每km价格 */
    private BigDecimal pricePerKm;
    /** 基础价格 */
    private BigDecimal priceBase;
    /** 基础里程 */
    private BigDecimal baseMileage;
    /** 保险系数 */
    private BigDecimal insuranceCoefficient;

    // 直送运输计算时使用的系数
    /** 公里系数取值 */
    private BigDecimal kmCoefficient;
    /** 取货国家场站固定费用 */
    private BigDecimal pickPrice;
    /** 卸货国家场站固定费用 */
    private BigDecimal dropPrice;
    /** 取货国家成本系数 */
    private BigDecimal costCoefficient;
    /** 取货国家起步价 */
    private BigDecimal startPrice;
    /** 客户所在企业等级 */
    private String customerLevel;
    /** 客户所在企业等级对应的利润系数 */
    private BigDecimal levelCoefficient;
    /** 实际路程距离 */
    private Double actualDistance;

    /** Loading Meter额外价格系数 */
    private BigDecimal loadingMeterExtraPriceRatio;

    /** Weight额外价格系数 */
    private BigDecimal weightExtraPriceRatio;

    // 直送运输新逻辑计算时使用的系数
    /** 货车类型 */
    private String carType;
    /** 货车基础价格 */
    private BigDecimal basePrice;
    /** 重量阈值 */
    private Double weightThreshold;
    /** loadingmeter阈值 */
    private BigDecimal loadingmeterThreshold;
    /** 第一段路程价格区间系数 */
    private BigDecimal firstDistanceRange;
    /** 第二段路程价格区间系数 */
    private BigDecimal secondDistanceRange;
    /** 第三段路程价格区间系数 */
    private BigDecimal thirdDistanceRange;
    /** 路程区间利润系数 */
    private BigDecimal profitCoefficient;

    public BulkQuotationResponse() {}

    public BulkQuotationResponse(Boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    // Getters and Setters
    public Boolean getSuccess() { return success; }
    public void setSuccess(Boolean success) { this.success = success; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getBulkOrderId() { return bulkOrderId; }
    public void setBulkOrderId(String bulkOrderId) { this.bulkOrderId = bulkOrderId; }
    public BigDecimal getExtraRequirementPrice() { return extraRequirementPrice; }
    public void setExtraRequirementPrice(BigDecimal extraRequirementPrice) { this.extraRequirementPrice = extraRequirementPrice; }
    public BigDecimal getAppointmentCollection() { return appointmentCollection; }
    public void setAppointmentCollection(BigDecimal appointmentCollection) { this.appointmentCollection = appointmentCollection; }
    public BigDecimal getAppointmentDelivery() { return appointmentDelivery; }
    public void setAppointmentDelivery(BigDecimal appointmentDelivery) { this.appointmentDelivery = appointmentDelivery; }
    public BigDecimal getCallBeforeDelivery() { return callBeforeDelivery; }
    public void setCallBeforeDelivery(BigDecimal callBeforeDelivery) { this.callBeforeDelivery = callBeforeDelivery; }
    public BigDecimal getInsurancePrice() { return insurancePrice; }
    public void setInsurancePrice(BigDecimal insurancePrice) { this.insurancePrice = insurancePrice; }
    public BigDecimal getClimateProtectionContributionPrice() { return climateProtectionContributionPrice; }
    public void setClimateProtectionContributionPrice(BigDecimal climateProtectionContributionPrice) { this.climateProtectionContributionPrice = climateProtectionContributionPrice; }
    public BigDecimal getPalletExchangePrice() { return palletExchangePrice; }
    public void setPalletExchangePrice(BigDecimal palletExchangePrice) { this.palletExchangePrice = palletExchangePrice; }
    public BigDecimal getAdrPrice() { return adrPrice; }
    public void setAdrPrice(BigDecimal adrPrice) { this.adrPrice = adrPrice; }
    public BigDecimal getCallBeforeDeliveryPrice() { return callBeforeDeliveryPrice; }
    public void setCallBeforeDeliveryPrice(BigDecimal callBeforeDeliveryPrice) { this.callBeforeDeliveryPrice = callBeforeDeliveryPrice; }
    public BigDecimal getTransportPrice() { return transportPrice; }
    public void setTransportPrice(BigDecimal transportPrice) { this.transportPrice = transportPrice; }
    public BigDecimal getPerPalletExchangePrice() { return perPalletExchangePrice; }
    public void setPerPalletExchangePrice(BigDecimal perPalletExchangePrice) { this.perPalletExchangePrice = perPalletExchangePrice; }
    public BigDecimal getPickUpTodayPrice() { return pickUpTodayPrice; }
    public void setPickUpTodayPrice(BigDecimal pickUpTodayPrice) { this.pickUpTodayPrice = pickUpTodayPrice; }
    public BigDecimal getPrivateConsigneePrice() { return privateConsigneePrice; }
    public void setPrivateConsigneePrice(BigDecimal privateConsigneePrice) { this.privateConsigneePrice = privateConsigneePrice; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
    public BigDecimal getMileage() { return mileage; }
    public void setMileage(BigDecimal mileage) { this.mileage = mileage; }
    public Double getGoogleDistance() { return googleDistance; }
    public void setGoogleDistance(Double googleDistance) { this.googleDistance = googleDistance; }
    public Double getTotalWeight() { return totalWeight; }
    public void setTotalWeight(Double totalWeight) { this.totalWeight = totalWeight; }
    public Double getTotalLoadingMeter() { return totalLoadingMeter; }
    public void setTotalLoadingMeter(Double totalLoadingMeter) { this.totalLoadingMeter = totalLoadingMeter; }
    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }

    // 标准/加快运输系数的getter和setter
    public BigDecimal getBaseExtraPrice() { return baseExtraPrice; }
    public void setBaseExtraPrice(BigDecimal baseExtraPrice) { this.baseExtraPrice = baseExtraPrice; }
    public BigDecimal getLowestPriceThreshold() { return lowestPriceThreshold; }
    public void setLowestPriceThreshold(BigDecimal lowestPriceThreshold) { this.lowestPriceThreshold = lowestPriceThreshold; }
    public BigDecimal getPremiumExtraPrice() { return premiumExtraPrice; }
    public void setPremiumExtraPrice(BigDecimal premiumExtraPrice) { this.premiumExtraPrice = premiumExtraPrice; }
    public BigDecimal getExtraPricePerKm() { return extraPricePerKm; }
    public void setExtraPricePerKm(BigDecimal extraPricePerKm) { this.extraPricePerKm = extraPricePerKm; }
    public BigDecimal getPricePerKm() { return pricePerKm; }
    public void setPricePerKm(BigDecimal pricePerKm) { this.pricePerKm = pricePerKm; }
    public BigDecimal getPriceBase() { return priceBase; }
    public void setPriceBase(BigDecimal priceBase) { this.priceBase = priceBase; }
    public BigDecimal getBaseMileage() { return baseMileage; }
    public void setBaseMileage(BigDecimal baseMileage) { this.baseMileage = baseMileage; }
    public BigDecimal getInsuranceCoefficient() { return insuranceCoefficient; }
    public void setInsuranceCoefficient(BigDecimal insuranceCoefficient) { this.insuranceCoefficient = insuranceCoefficient; }

    // 直送运输系数的getter和setter
    public BigDecimal getKmCoefficient() { return kmCoefficient; }
    public void setKmCoefficient(BigDecimal kmCoefficient) { this.kmCoefficient = kmCoefficient; }
    public BigDecimal getPickPrice() { return pickPrice; }
    public void setPickPrice(BigDecimal pickPrice) { this.pickPrice = pickPrice; }
    public BigDecimal getDropPrice() { return dropPrice; }
    public void setDropPrice(BigDecimal dropPrice) { this.dropPrice = dropPrice; }
    public BigDecimal getCostCoefficient() { return costCoefficient; }
    public void setCostCoefficient(BigDecimal costCoefficient) { this.costCoefficient = costCoefficient; }
    public BigDecimal getStartPrice() { return startPrice; }
    public void setStartPrice(BigDecimal startPrice) { this.startPrice = startPrice; }
    public String getCustomerLevel() { return customerLevel; }
    public void setCustomerLevel(String customerLevel) { this.customerLevel = customerLevel; }
    public BigDecimal getLevelCoefficient() { return levelCoefficient; }
    public void setLevelCoefficient(BigDecimal levelCoefficient) { this.levelCoefficient = levelCoefficient; }
    public Double getActualDistance() { return actualDistance; }
    public void setActualDistance(Double actualDistance) { this.actualDistance = actualDistance; }
    public BigDecimal getLoadingMeterExtraPriceRatio() { return loadingMeterExtraPriceRatio; }
    public void setLoadingMeterExtraPriceRatio(BigDecimal loadingMeterExtraPriceRatio) { this.loadingMeterExtraPriceRatio = loadingMeterExtraPriceRatio; }
    public BigDecimal getWeightExtraPriceRatio() { return weightExtraPriceRatio; }
    public void setWeightExtraPriceRatio(BigDecimal weightExtraPriceRatio) { this.weightExtraPriceRatio = weightExtraPriceRatio; }

    // 直送运输新逻辑系数的getter和setter
    public String getCarType() { return carType; }
    public void setCarType(String carType) { this.carType = carType; }
    public BigDecimal getBasePrice() { return basePrice; }
    public void setBasePrice(BigDecimal basePrice) { this.basePrice = basePrice; }
    public Double getWeightThreshold() { return weightThreshold; }
    public void setWeightThreshold(Double weightThreshold) { this.weightThreshold = weightThreshold; }
    public BigDecimal getLoadingmeterThreshold() { return loadingmeterThreshold; }
    public void setLoadingmeterThreshold(BigDecimal loadingmeterThreshold) { this.loadingmeterThreshold = loadingmeterThreshold; }
    public BigDecimal getFirstDistanceRange() { return firstDistanceRange; }
    public void setFirstDistanceRange(BigDecimal firstDistanceRange) { this.firstDistanceRange = firstDistanceRange; }
    public BigDecimal getSecondDistanceRange() { return secondDistanceRange; }
    public void setSecondDistanceRange(BigDecimal secondDistanceRange) { this.secondDistanceRange = secondDistanceRange; }
    public BigDecimal getThirdDistanceRange() { return thirdDistanceRange; }
    public void setThirdDistanceRange(BigDecimal thirdDistanceRange) { this.thirdDistanceRange = thirdDistanceRange; }
    public BigDecimal getProfitCoefficient() { return profitCoefficient; }
    public void setProfitCoefficient(BigDecimal profitCoefficient) { this.profitCoefficient = profitCoefficient; }
}
