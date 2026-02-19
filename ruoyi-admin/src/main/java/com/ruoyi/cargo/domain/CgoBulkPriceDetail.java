package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货价格详情对象 cgo_bulk_price_detail
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkPriceDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;


    /** 关联散货订单id */
    @Excel(name = "关联散货订单id")
    private String bulkOrderId;

    /** 预约取货费用 */
    @Excel(name = "预约取货费用")
    private BigDecimal appointmentCollection;

    /** 预约送货费用 */
    @Excel(name = "预约送货费用")
    private BigDecimal appointmentDelivery;

    /** 保险系数 */
    @Excel(name = "保险系数")
    private BigDecimal insuranceCoefficient;

    /** 保险费用 */
    @Excel(name = "保险费用")
    private BigDecimal insurancePrice;

    /** 环境保护费用 */
    @Excel(name = "环境保护费用")
    private BigDecimal climateProtectionContributionPrice;

    /** 托盘置换总费用 */
    @Excel(name = "托盘置换总费用")
    private BigDecimal palletExchangePrice;

    /** 托盘置换费用单价 */
    @Excel(name = "托盘置换费用单价")
    private BigDecimal perPalletExchangePrice;

    /** 危险品费用 */
    @Excel(name = "危险品费用")
    private BigDecimal adrPrice;

    /** 送货前电话通知费用 */
    @Excel(name = "送货前电话通知费用")
    private BigDecimal callBeforeDeliveryPrice;

    /** 今日取货费用 */
    @Excel(name = "今日取货费用")
    private BigDecimal pickUpTodayPrice;

    /** 私人个体收货费用 */
    @Excel(name = "私人个体收货费用")
    private BigDecimal privateConsigneePrice;

    /** 路线费用 */
    @Excel(name = "路线费用")
    private BigDecimal transportPrice;

    /** 总价格 */
    @Excel(name = "总价格")
    private BigDecimal totalPrice;

    /** 是否删除。0：否，1：是 */
    private Integer isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }


    public void setBulkOrderId(String bulkOrderId) 
    {
        this.bulkOrderId = bulkOrderId;
    }

    public String getBulkOrderId() 
    {
        return bulkOrderId;
    }


    public void setAppointmentCollection(BigDecimal appointmentCollection) 
    {
        this.appointmentCollection = appointmentCollection;
    }

    public BigDecimal getAppointmentCollection() 
    {
        return appointmentCollection;
    }

    public void setAppointmentDelivery(BigDecimal appointmentDelivery) 
    {
        this.appointmentDelivery = appointmentDelivery;
    }

    public BigDecimal getAppointmentDelivery() 
    {
        return appointmentDelivery;
    }


    public void setInsuranceCoefficient(BigDecimal insuranceCoefficient) 
    {
        this.insuranceCoefficient = insuranceCoefficient;
    }

    public BigDecimal getInsuranceCoefficient() 
    {
        return insuranceCoefficient;
    }

    public void setInsurancePrice(BigDecimal insurancePrice) 
    {
        this.insurancePrice = insurancePrice;
    }

    public BigDecimal getInsurancePrice() 
    {
        return insurancePrice;
    }

    public void setClimateProtectionContributionPrice(BigDecimal climateProtectionContributionPrice) 
    {
        this.climateProtectionContributionPrice = climateProtectionContributionPrice;
    }

    public BigDecimal getClimateProtectionContributionPrice() 
    {
        return climateProtectionContributionPrice;
    }

    public void setPalletExchangePrice(BigDecimal palletExchangePrice) 
    {
        this.palletExchangePrice = palletExchangePrice;
    }

    public BigDecimal getPalletExchangePrice() 
    {
        return palletExchangePrice;
    }

    public void setPerPalletExchangePrice(BigDecimal perPalletExchangePrice) 
    {
        this.perPalletExchangePrice = perPalletExchangePrice;
    }

    public BigDecimal getPerPalletExchangePrice() 
    {
        return perPalletExchangePrice;
    }

    public void setAdrPrice(BigDecimal adrPrice) 
    {
        this.adrPrice = adrPrice;
    }

    public BigDecimal getAdrPrice() 
    {
        return adrPrice;
    }

    public void setCallBeforeDeliveryPrice(BigDecimal callBeforeDeliveryPrice) 
    {
        this.callBeforeDeliveryPrice = callBeforeDeliveryPrice;
    }

    public BigDecimal getCallBeforeDeliveryPrice() 
    {
        return callBeforeDeliveryPrice;
    }

    public void setPickUpTodayPrice(BigDecimal pickUpTodayPrice) 
    {
        this.pickUpTodayPrice = pickUpTodayPrice;
    }

    public BigDecimal getPickUpTodayPrice() 
    {
        return pickUpTodayPrice;
    }

    public void setPrivateConsigneePrice(BigDecimal privateConsigneePrice) 
    {
        this.privateConsigneePrice = privateConsigneePrice;
    }

    public BigDecimal getPrivateConsigneePrice() 
    {
        return privateConsigneePrice;
    }

    public void setTransportPrice(BigDecimal transportPrice) 
    {
        this.transportPrice = transportPrice;
    }

    public BigDecimal getTransportPrice() 
    {
        return transportPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) 
    {
        this.totalPrice = totalPrice;
    }

    public BigDecimal getTotalPrice() 
    {
        return totalPrice;
    }


    public void setIsDeleted(Integer isDeleted) 
    {
        this.isDeleted = isDeleted;
    }

    public Integer getIsDeleted() 
    {
        return isDeleted;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("bulkOrderId", getBulkOrderId())
            .append("transportPrice", getTransportPrice())
            .append("appointmentCollection", getAppointmentCollection())
            .append("appointmentDelivery", getAppointmentDelivery())
            .append("insuranceCoefficient", getInsuranceCoefficient())
            .append("insurancePrice", getInsurancePrice())
            .append("climateProtectionContributionPrice", getClimateProtectionContributionPrice())
            .append("palletExchangePrice", getPalletExchangePrice())
            .append("perPalletExchangePrice", getPerPalletExchangePrice())
            .append("adrPrice", getAdrPrice())
            .append("callBeforeDeliveryPrice", getCallBeforeDeliveryPrice())
            .append("pickUpTodayPrice", getPickUpTodayPrice())
            .append("privateConsigneePrice", getPrivateConsigneePrice())
            .append("transportPrice", getTransportPrice())
            .append("totalPrice", getTotalPrice())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
