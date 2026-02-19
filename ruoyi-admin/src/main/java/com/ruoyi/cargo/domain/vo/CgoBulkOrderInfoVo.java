package com.ruoyi.cargo.domain.vo;

import com.ruoyi.cargo.domain.*;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.List;

public class CgoBulkOrderInfoVo extends BaseEntity {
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

    /** 货物总重量 */
    @Excel(name = "货物总重量")
    private Double totalCargoWeight;

    /** 客户所在企业等级 */
    @Excel(name = "客户所在企业等级")
    private String customerLevel;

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

    public void setTotalCargoWeight(Double totalCargoWeight)
    {
        this.totalCargoWeight = totalCargoWeight;
    }

    public Double getTotalCargoWeight()
    {
        return totalCargoWeight;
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

    public void setCustomerLevel(String customerLevel)
    {
        this.customerLevel = customerLevel;
    }

    public String getCustomerLevel()
    {
        return customerLevel;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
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
                .append("totalCargoWeight", getTotalCargoWeight())
                .append("createTime", getCreateTime())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
