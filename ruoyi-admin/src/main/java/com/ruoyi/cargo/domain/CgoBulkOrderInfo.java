package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货订单信息对象 cgo_bulk_order_info
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkOrderInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 客户id */
    @Excel(name = "客户id")
    private Long customerId;

    /** 散货订单号 */
    @Excel(name = "散货订单号")
    private String bulkOrderId;

    /** 客户个人邮箱 */
    @Excel(name = "客户个人邮箱")
    private String customerEmail;

    /** 客户姓名 */
    @Excel(name = "客户姓名")
    private String customerName;

    /** 客户所属企业 */
    @Excel(name = "客户所属企业")
    private String customerCompany;

    /** 散货订单状态，已询价，已下单，正在运输，已完成等 */
    @Excel(name = "散货订单状态")
    private String bulkOrderStatus;

    /** 散货订单状态备注信息 */
    @Excel(name = "散货订单状态备注信息")
    private String bulkOrderStatusInfo;

    /** 订单备注信息 */
    @Excel(name = "订单备注信息")
    private String bulkOrderRemark;

    /** 0标准1加快2直送 */
    @Excel(name = "运输类型", readConverterExp = "0=标准,1=加快,2=直送")
    private Integer transportType;

    /** 是否今天取件0否1是 */
    @Excel(name = "是否今天取件", readConverterExp = "0=否,1=是")
    private Integer isPickUpToday;

    /** 收件人是否私人个体0否1是 */
    @Excel(name = "收件人是否私人个体", readConverterExp = "0=否,1=是")
    private Integer isPrivateConsignee;

    /** 是否需要预约取件0否1是 */
    @Excel(name = "是否需要预约取件", readConverterExp = "0=否,1=是")
    private Integer isAppointmentCollection;

    /** 是否预约配送0否1是 */
    @Excel(name = "是否预约配送", readConverterExp = "0=否,1=是")
    private Integer isAppointmentDelivery;

    /** 是否需要送货前致电0否1是 */
    @Excel(name = "是否需要送货前致电", readConverterExp = "0=否,1=是")
    private Integer isCallBeforeDelivery;

    /** 是否发放卸货许可0否1是 */
    @Excel(name = "是否发放卸货许可", readConverterExp = "0=否,1=是")
    private Integer isIssuePermission;

    /** 是否有保险0否1是 */
    @Excel(name = "是否有保险", readConverterExp = "0=否,1=是")
    private Integer isInsurance;

    /** 货物保险价值 */
    @Excel(name = "货物保险价值")
    private BigDecimal insuranceValue;

    /** 是否支持环境保护0否1是 */
    @Excel(name = "是否支持环境保护", readConverterExp = "0=否,1=是")
    private Integer isClimateProtectionContribution;

    /** 是否危险品0否1是 */
    @Excel(name = "是否危险品", readConverterExp = "0=否,1=是")
    private Integer isAdr;

    /** 是否需要托盘置换0否1是 */
    @Excel(name = "是否需要托盘置换", readConverterExp = "0=否,1=是")
    private Integer isPalletExchange;

    /** 托盘置换数量 */
    @Excel(name = "托盘置换数量")
    private Integer palletExchangeCount;

    /** 是否中性收货人0否1是 */
    @Excel(name = "是否中性收货人", readConverterExp = "0=否,1=是")
    private Integer isNeutralShipping;

    /** 运输类型为标准或加快时计算价格时的基础额外价格 */
    @Excel(name = "基础额外价格")
    private BigDecimal baseExtraPrice;

    /** 运输类型为标准或加快时计算价格时的最低价格门槛 */
    @Excel(name = "最低价格门槛")
    private BigDecimal lowestPriceThreshold;

    /** 运输类型为标准或加快时计算价格时的高级额外价格 */
    @Excel(name = "高级额外价格")
    private BigDecimal premiumExtraPrice;

    /** 运输类型为标准或加快时计算价格时的每7.2km额外价格 */
    @Excel(name = "每7.2km额外价格")
    private BigDecimal extraPricePerKm;

    /** 运输类型为标准或加快时计算价格时的每km价格 */
    @Excel(name = "每km价格")
    private BigDecimal pricePerKm;

    /** 运输类型为标准或加快时计算价格时的基础价格 */
    @Excel(name = "基础价格")
    private BigDecimal priceBase;

    /** 运输类型为标准或加快时计算价格时的基础里程 */
    @Excel(name = "基础里程")
    private BigDecimal baseMileage;

    /** 计算价格时的goole路程距离 */
    @Excel(name = "Google路程距离")
    private Double googleDistance;

    /** 运输类型为标准或加快时计算价格时的货物loading_meter总值 */
    @Excel(name = "货物Loading Meter总值")
    private Double totalLoadingMeter;

    /** 运输类型为标准或加快时计算价格时的货物总重量 */
    @Excel(name = "货物总重量")
    private Double totalCargoWeight;

    /** 运输类型为直送时计算价格时的实际的路程距离 */
    @Excel(name = "实际路程距离")
    private Double actualDistance;

    /** 运输类型为直送时计算价格时的公里系数取值 */
    @Excel(name = "公里系数取值")
    private BigDecimal kmCoefficient;

    /** 运输类型为直送时计算价格时的取货国家场站的固定费用 */
    @Excel(name = "取货国家场站固定费用")
    private BigDecimal pickPrice;

    /** 运输类型为直送时计算价格时的卸货国家场站的固定费用 */
    @Excel(name = "卸货国家场站固定费用")
    private BigDecimal dropPrice;

    /** 运输类型为直送时计算价格时的取货国家成本系数 */
    @Excel(name = "取货国家成本系数")
    private BigDecimal costCoefficient;

    /** 运输类型为直送时计算价格时的取货国家起步价 */
    @Excel(name = "取货国家起步价")
    private BigDecimal startPrice;

    /** 运输类型为直送时计算价格时的客户所在企业等级 */
    @Excel(name = "客户所在企业等级")
    private String customerLevel;

    /** 运输类型为直送时计算价格时的客户所在企业等级对应的利润系数 */
    @Excel(name = "客户所在企业等级对应的利润系数")
    private BigDecimal levelCoefficient;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 运输类型为标准或加快时计算价格时的loading_meter额外价格系数 */
    @Excel(name = "Loading Meter额外价格系数")
    private BigDecimal loadingMeterExtraPriceRatio;

    /** 运输类型为标准或加快时计算价格时的weight额外价格系数 */
    @Excel(name = "Weight额外价格系数")
    private BigDecimal weightExtraPriceRatio;

    /** 运输类型为直送时计算价格时的货车类型 */
    @Excel(name = "货车类型")
    private String carType;

    /** 运输类型为直送时计算价格时的货车基础价格 */
    @Excel(name = "货车基础价格")
    private BigDecimal basePrice;

    /** 运输类型为直送时计算价格时的货车重量阈值 */
    @Excel(name = "货车重量阈值")
    private Double weightThreshold;

    /** 运输类型为直送时计算价格时的货车loadingmeter阈值 */
    @Excel(name = "货车loadingmeter阈值")
    private BigDecimal loadingmeterThreshold;

    /** 运输类型为直送时计算价格时的货车第一区间的系数值 */
    @Excel(name = "第一区间系数值")
    private BigDecimal firstDistanceRange;

    /** 运输类型为直送时计算价格时的货车第二区间的系数值 */
    @Excel(name = "第二区间系数值")
    private BigDecimal secondDistanceRange;

    /** 运输类型为直送时计算价格时的货车第三区间的系数值 */
    @Excel(name = "第三区间系数值")
    private BigDecimal thirdDistanceRange;

    /** 运输类型为直送时计算价格时的路程区间利润系数 */
    @Excel(name = "路程区间利润系数")
    private BigDecimal profitCoefficient;

    /** 是否删除0否1是 */
    private Integer isDeleted;

    /** 额外费用列表 */
    private List<CgoBulkExtraPrice> extraFees;

    /** 价格详情 */
    private CgoBulkPriceDetail priceDetail;

    /** 货物详情列表 */
    private List<CgoBulkCargoDetail> cargoDetails;

    /** ADR危险品详情列表 */
    private List<CgoBulkAdrDetail> adrDetails;

    /** 运输详情 */
    private CgoBulkTransportInfo transportInfo;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setCustomerId(Long customerId) 
    {
        this.customerId = customerId;
    }

    public Long getCustomerId() 
    {
        return customerId;
    }

    public void setBulkOrderId(String bulkOrderId) 
    {
        this.bulkOrderId = bulkOrderId;
    }

    public String getBulkOrderId() 
    {
        return bulkOrderId;
    }

    public void setCustomerEmail(String customerEmail) 
    {
        this.customerEmail = customerEmail;
    }

    public String getCustomerEmail() 
    {
        return customerEmail;
    }

    public void setCustomerName(String customerName) 
    {
        this.customerName = customerName;
    }

    public String getCustomerName() 
    {
        return customerName;
    }

    public void setCustomerCompany(String customerCompany) 
    {
        this.customerCompany = customerCompany;
    }

    public String getCustomerCompany() 
    {
        return customerCompany;
    }

    public void setBulkOrderStatus(String bulkOrderStatus) 
    {
        this.bulkOrderStatus = bulkOrderStatus;
    }

    public String getBulkOrderStatus() 
    {
        return bulkOrderStatus;
    }

    public void setBulkOrderStatusInfo(String bulkOrderStatusInfo) 
    {
        this.bulkOrderStatusInfo = bulkOrderStatusInfo;
    }

    public String getBulkOrderStatusInfo() 
    {
        return bulkOrderStatusInfo;
    }

    public void setBulkOrderRemark(String bulkOrderRemark) 
    {
        this.bulkOrderRemark = bulkOrderRemark;
    }

    public String getBulkOrderRemark() 
    {
        return bulkOrderRemark;
    }

    public void setTransportType(Integer transportType) 
    {
        this.transportType = transportType;
    }

    public Integer getTransportType() 
    {
        return transportType;
    }

    public void setIsPickUpToday(Integer isPickUpToday) 
    {
        this.isPickUpToday = isPickUpToday;
    }

    public Integer getIsPickUpToday() 
    {
        return isPickUpToday;
    }

    public void setIsAppointmentCollection(Integer isAppointmentCollection) 
    {
        this.isAppointmentCollection = isAppointmentCollection;
    }

    public Integer getIsAppointmentCollection() 
    {
        return isAppointmentCollection;
    }

    public void setIsPrivateConsignee(Integer isPrivateConsignee) 
    {
        this.isPrivateConsignee = isPrivateConsignee;
    }

    public Integer getIsPrivateConsignee() 
    {
        return isPrivateConsignee;
    }

    public void setIsAppointmentDelivery(Integer isAppointmentDelivery) 
    {
        this.isAppointmentDelivery = isAppointmentDelivery;
    }

    public Integer getIsAppointmentDelivery() 
    {
        return isAppointmentDelivery;
    }

    public void setIsCallBeforeDelivery(Integer isCallBeforeDelivery) 
    {
        this.isCallBeforeDelivery = isCallBeforeDelivery;
    }

    public Integer getIsCallBeforeDelivery() 
    {
        return isCallBeforeDelivery;
    }

    public void setIsIssuePermission(Integer isIssuePermission) 
    {
        this.isIssuePermission = isIssuePermission;
    }

    public Integer getIsIssuePermission() 
    {
        return isIssuePermission;
    }

    public void setIsInsurance(Integer isInsurance) 
    {
        this.isInsurance = isInsurance;
    }

    public Integer getIsInsurance() 
    {
        return isInsurance;
    }

    public void setInsuranceValue(BigDecimal insuranceValue) 
    {
        this.insuranceValue = insuranceValue;
    }

    public BigDecimal getInsuranceValue() 
    {
        return insuranceValue;
    }

    public void setIsClimateProtectionContribution(Integer isClimateProtectionContribution) 
    {
        this.isClimateProtectionContribution = isClimateProtectionContribution;
    }

    public Integer getIsClimateProtectionContribution() 
    {
        return isClimateProtectionContribution;
    }

    public void setIsAdr(Integer isAdr) 
    {
        this.isAdr = isAdr;
    }

    public Integer getIsAdr() 
    {
        return isAdr;
    }

    public void setIsPalletExchange(Integer isPalletExchange) 
    {
        this.isPalletExchange = isPalletExchange;
    }

    public Integer getIsPalletExchange() 
    {
        return isPalletExchange;
    }

    public void setPalletExchangeCount(Integer palletExchangeCount) 
    {
        this.palletExchangeCount = palletExchangeCount;
    }

    public Integer getPalletExchangeCount() 
    {
        return palletExchangeCount;
    }

    public void setIsNeutralShipping(Integer isNeutralShipping) 
    {
        this.isNeutralShipping = isNeutralShipping;
    }

    public Integer getIsNeutralShipping() 
    {
        return isNeutralShipping;
    }

    public void setBaseExtraPrice(BigDecimal baseExtraPrice) 
    {
        this.baseExtraPrice = baseExtraPrice;
    }

    public BigDecimal getBaseExtraPrice() 
    {
        return baseExtraPrice;
    }

    public void setLowestPriceThreshold(BigDecimal lowestPriceThreshold) 
    {
        this.lowestPriceThreshold = lowestPriceThreshold;
    }

    public BigDecimal getLowestPriceThreshold() 
    {
        return lowestPriceThreshold;
    }

    public void setPremiumExtraPrice(BigDecimal premiumExtraPrice) 
    {
        this.premiumExtraPrice = premiumExtraPrice;
    }

    public BigDecimal getPremiumExtraPrice() 
    {
        return premiumExtraPrice;
    }

    public void setExtraPricePerKm(BigDecimal extraPricePerKm) 
    {
        this.extraPricePerKm = extraPricePerKm;
    }

    public BigDecimal getExtraPricePerKm() 
    {
        return extraPricePerKm;
    }

    public void setPricePerKm(BigDecimal pricePerKm) 
    {
        this.pricePerKm = pricePerKm;
    }

    public BigDecimal getPricePerKm() 
    {
        return pricePerKm;
    }

    public void setPriceBase(BigDecimal priceBase) 
    {
        this.priceBase = priceBase;
    }

    public BigDecimal getPriceBase() 
    {
        return priceBase;
    }

    public void setBaseMileage(BigDecimal baseMileage) 
    {
        this.baseMileage = baseMileage;
    }

    public BigDecimal getBaseMileage() 
    {
        return baseMileage;
    }

    public void setGoogleDistance(Double googleDistance) 
    {
        this.googleDistance = googleDistance;
    }

    public Double getGoogleDistance() 
    {
        return googleDistance;
    }

    public void setTotalLoadingMeter(Double totalLoadingMeter) 
    {
        this.totalLoadingMeter = totalLoadingMeter;
    }

    public Double getTotalLoadingMeter() 
    {
        return totalLoadingMeter;
    }

    public void setTotalCargoWeight(Double totalCargoWeight) 
    {
        this.totalCargoWeight = totalCargoWeight;
    }

    public Double getTotalCargoWeight() 
    {
        return totalCargoWeight;
    }

    public void setActualDistance(Double actualDistance) 
    {
        this.actualDistance = actualDistance;
    }

    public Double getActualDistance() 
    {
        return actualDistance;
    }

    public void setKmCoefficient(BigDecimal kmCoefficient) 
    {
        this.kmCoefficient = kmCoefficient;
    }

    public BigDecimal getKmCoefficient() 
    {
        return kmCoefficient;
    }

    public void setPickPrice(BigDecimal pickPrice) 
    {
        this.pickPrice = pickPrice;
    }

    public BigDecimal getPickPrice() 
    {
        return pickPrice;
    }

    public void setDropPrice(BigDecimal dropPrice) 
    {
        this.dropPrice = dropPrice;
    }

    public BigDecimal getDropPrice() 
    {
        return dropPrice;
    }

    public void setCostCoefficient(BigDecimal costCoefficient) 
    {
        this.costCoefficient = costCoefficient;
    }

    public BigDecimal getCostCoefficient() 
    {
        return costCoefficient;
    }

    public void setStartPrice(BigDecimal startPrice) 
    {
        this.startPrice = startPrice;
    }

    public BigDecimal getStartPrice() 
    {
        return startPrice;
    }

    public void setCustomerLevel(String customerLevel) 
    {
        this.customerLevel = customerLevel;
    }

    public String getCustomerLevel() 
    {
        return customerLevel;
    }

    public void setLevelCoefficient(BigDecimal levelCoefficient) 
    {
        this.levelCoefficient = levelCoefficient;
    }

    public BigDecimal getLevelCoefficient() 
    {
        return levelCoefficient;
    }

    public void setCreator(String creator) 
    {
        this.creator = creator;
    }

    public String getCreator() 
    {
        return creator;
    }

    public void setLoadingMeterExtraPriceRatio(BigDecimal loadingMeterExtraPriceRatio) 
    {
        this.loadingMeterExtraPriceRatio = loadingMeterExtraPriceRatio;
    }

    public BigDecimal getLoadingMeterExtraPriceRatio() 
    {
        return loadingMeterExtraPriceRatio;
    }

    public void setWeightExtraPriceRatio(BigDecimal weightExtraPriceRatio) 
    {
        this.weightExtraPriceRatio = weightExtraPriceRatio;
    }

    public BigDecimal getWeightExtraPriceRatio() 
    {
        return weightExtraPriceRatio;
    }

    public void setIsDeleted(Integer isDeleted) 
    {
        this.isDeleted = isDeleted;
    }

    public Integer getIsDeleted() 
    {
        return isDeleted;
    }

    public void setCarType(String carType) 
    {
        this.carType = carType;
    }

    public String getCarType() 
    {
        return carType;
    }

    public void setBasePrice(BigDecimal basePrice) 
    {
        this.basePrice = basePrice;
    }

    public BigDecimal getBasePrice() 
    {
        return basePrice;
    }

    public void setWeightThreshold(Double weightThreshold) 
    {
        this.weightThreshold = weightThreshold;
    }

    public Double getWeightThreshold() 
    {
        return weightThreshold;
    }

    public void setLoadingmeterThreshold(BigDecimal loadingmeterThreshold) 
    {
        this.loadingmeterThreshold = loadingmeterThreshold;
    }

    public BigDecimal getLoadingmeterThreshold() 
    {
        return loadingmeterThreshold;
    }

    public void setFirstDistanceRange(BigDecimal firstDistanceRange) 
    {
        this.firstDistanceRange = firstDistanceRange;
    }

    public BigDecimal getFirstDistanceRange() 
    {
        return firstDistanceRange;
    }

    public void setSecondDistanceRange(BigDecimal secondDistanceRange) 
    {
        this.secondDistanceRange = secondDistanceRange;
    }

    public BigDecimal getSecondDistanceRange() 
    {
        return secondDistanceRange;
    }

    public void setThirdDistanceRange(BigDecimal thirdDistanceRange) 
    {
        this.thirdDistanceRange = thirdDistanceRange;
    }

    public BigDecimal getThirdDistanceRange() 
    {
        return thirdDistanceRange;
    }

    public void setProfitCoefficient(BigDecimal profitCoefficient) 
    {
        this.profitCoefficient = profitCoefficient;
    }

    public BigDecimal getProfitCoefficient() 
    {
        return profitCoefficient;
    }

    public void setExtraFees(List<CgoBulkExtraPrice> extraFees) 
    {
        this.extraFees = extraFees;
    }

    public List<CgoBulkExtraPrice> getExtraFees() 
    {
        return extraFees;
    }

    public void setPriceDetail(CgoBulkPriceDetail priceDetail) 
    {
        this.priceDetail = priceDetail;
    }

    public CgoBulkPriceDetail getPriceDetail() 
    {
        return priceDetail;
    }

    public void setCargoDetails(List<CgoBulkCargoDetail> cargoDetails) 
    {
        this.cargoDetails = cargoDetails;
    }

    public List<CgoBulkCargoDetail> getCargoDetails() 
    {
        return cargoDetails;
    }

    public void setAdrDetails(List<CgoBulkAdrDetail> adrDetails) 
    {
        this.adrDetails = adrDetails;
    }

    public List<CgoBulkAdrDetail> getAdrDetails() 
    {
        return adrDetails;
    }

    public void setTransportInfo(CgoBulkTransportInfo transportInfo) 
    {
        this.transportInfo = transportInfo;
    }

    public CgoBulkTransportInfo getTransportInfo() 
    {
        return transportInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("customerId", getCustomerId())
            .append("bulkOrderId", getBulkOrderId())
            .append("customerEmail", getCustomerEmail())
            .append("customerName", getCustomerName())
            .append("customerCompany", getCustomerCompany())
            .append("bulkOrderStatus", getBulkOrderStatus())
            .append("bulkOrderStatusInfo", getBulkOrderStatusInfo())
            .append("bulkOrderRemark", getBulkOrderRemark())
            .append("transportType", getTransportType())
            .append("isPickUpToday", getIsPickUpToday())
            .append("isAppointmentCollection", getIsAppointmentCollection())
            .append("isPrivateConsignee", getIsPrivateConsignee())
            .append("isAppointmentDelivery", getIsAppointmentDelivery())
            .append("isCallBeforeDelivery", getIsCallBeforeDelivery())
            .append("isIssuePermission", getIsIssuePermission())
            .append("isInsurance", getIsInsurance())
            .append("insuranceValue", getInsuranceValue())
            .append("isClimateProtectionContribution", getIsClimateProtectionContribution())
            .append("isAdr", getIsAdr())
            .append("isPalletExchange", getIsPalletExchange())
            .append("palletExchangeCount", getPalletExchangeCount())
            .append("isNeutralShipping", getIsNeutralShipping())
            .append("baseExtraPrice", getBaseExtraPrice())
            .append("lowestPriceThreshold", getLowestPriceThreshold())
            .append("premiumExtraPrice", getPremiumExtraPrice())
            .append("extraPricePerKm", getExtraPricePerKm())
            .append("pricePerKm", getPricePerKm())
            .append("priceBase", getPriceBase())
            .append("baseMileage", getBaseMileage())
            .append("googleDistance", getGoogleDistance())
            .append("totalLoadingMeter", getTotalLoadingMeter())
            .append("totalCargoWeight", getTotalCargoWeight())
            .append("actualDistance", getActualDistance())
            .append("kmCoefficient", getKmCoefficient())
            .append("pickPrice", getPickPrice())
            .append("dropPrice", getDropPrice())
            .append("costCoefficient", getCostCoefficient())
            .append("startPrice", getStartPrice())
            .append("customerLevel", getCustomerLevel())
            .append("levelCoefficient", getLevelCoefficient())
            .append("loadingMeterExtraPriceRatio", getLoadingMeterExtraPriceRatio())
            .append("weightExtraPriceRatio", getWeightExtraPriceRatio())
            .append("creator", getCreator())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
