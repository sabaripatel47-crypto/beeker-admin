package com.ruoyi.cargo.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集卡路线信息对象 cgo_truck_route_detail
 *
 * @author A1
 * @date 2025-01-24
 */
public class CgoTruckRouteDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 集卡订单id */
    @Excel(name = "集卡订单id")
    private String truckOrderId;

    /** 提箱地址 */
    @Excel(name = "提箱地址")
    private String pickUpLocation;


    /** 提箱起止时间 */
    @Excel(name = "提箱起止时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date pickUpFrom;

    /** 提箱截至时间 */
    @Excel(name = "提箱截至时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date pickUpUntil;

    /** 提箱凭证码 */
    @Excel(name = "提箱凭证码")
    private String pickUpReference;

    /** 提箱备注 */
    @Excel(name = "提箱备注")
    private String pickUpRemarks;

    /** 送货点客户名称 */
    @Excel(name = "送货点客户名称")
    private String deliveryCustomerName;

    /** 经停点地址 */
    @Excel(name = "经停点地址")
    private String loadLocation;


    /** 经停点客户名称 */
    @Excel(name = "经停点客户名称")
    private String loadCustomerName;

    /** 经停点起始时间 */
    @Excel(name = "经停点起始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date loadFrom;

    /** 经停点截至时间 */
    @Excel(name = "经停点截至时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date loadUntil;

    /** 经停点凭证码 */
    @Excel(name = "经停点凭证码")
    private String loadReference;


    /** 经停点备注 */
    @Excel(name = "经停点备注")
    private String loadRemarks;

    /** 送货地址 */
    @Excel(name = "送货地址")
    private String deliveryLocation;


    /** 送货起始日期 */
    @Excel(name = "送货起始日期", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date deliveryFrom;

    /** 送货结束日期 */
    @Excel(name = "送货结束日期", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date deliveryUntil;

    /** 送货凭证码 */
    @Excel(name = "送货凭证码")
    private String deliveryReference;

    /** 送货备注 */
    @Excel(name = "送货备注")
    private String deliveryRemarks;

    /** 还箱地址 */
    @Excel(name = "还箱地址")
    private String dropLocation;


    /** 还箱起止时间 */
    @Excel(name = "还箱起止时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date dropFrom;

    /** 还箱截至时间 */
    @Excel(name = "还箱截至时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date dropUntil;

    /** 还箱凭证码 */
    @Excel(name = "还箱凭证码")
    private String dropReference;

    /** 还箱备注 */
    @Excel(name = "还箱备注")
    private String dropRemarks;


    /** 是否删除，0否，1是 */
    private Long isDeleted;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setTruckOrderId(String truckOrderId)
    {
        this.truckOrderId = truckOrderId;
    }

    public String getTruckOrderId()
    {
        return truckOrderId;
    }

    public void setPickUpLocation(String pickUpLocation)
    {
        this.pickUpLocation = pickUpLocation;
    }

    public String getPickUpLocation()
    {
        return pickUpLocation;
    }


    public void setPickUpFrom(Date pickUpFrom)
    {
        this.pickUpFrom = pickUpFrom;
    }

    public Date getPickUpFrom()
    {
        return pickUpFrom;
    }

    public void setPickUpUntil(Date pickUpUntil)
    {
        this.pickUpUntil = pickUpUntil;
    }

    public Date getPickUpUntil()
    {
        return pickUpUntil;
    }

    public void setPickUpReference(String pickUpReference)
    {
        this.pickUpReference = pickUpReference;
    }

    public String getPickUpReference()
    {
        return pickUpReference;
    }

    public void setPickUpRemarks(String pickUpRemarks)
    {
        this.pickUpRemarks = pickUpRemarks;
    }

    public String getPickUpRemarks()
    {
        return pickUpRemarks;
    }

    public void setDeliveryCustomerName(String deliveryCustomerName)
    {
        this.deliveryCustomerName = deliveryCustomerName;
    }

    public String getDeliveryCustomerName()
    {
        return deliveryCustomerName;
    }

    public void setLoadLocation(String loadLocation)
    {
        this.loadLocation = loadLocation;
    }

    public String getLoadLocation()
    {
        return loadLocation;
    }


    public void setLoadCustomerName(String loadCustomerName)
    {
        this.loadCustomerName = loadCustomerName;
    }

    public String getLoadCustomerName()
    {
        return loadCustomerName;
    }

    public void setLoadFrom(Date loadFrom)
    {
        this.loadFrom = loadFrom;
    }

    public Date getLoadFrom()
    {
        return loadFrom;
    }

    public void setLoadUntil(Date loadUntil)
    {
        this.loadUntil = loadUntil;
    }

    public Date getLoadUntil()
    {
        return loadUntil;
    }

    public void setLoadReference(String loadReference)
    {
        this.loadReference = loadReference;
    }

    public String getLoadReference()
    {
        return loadReference;
    }


    public void setLoadRemarks(String loadRemarks)
    {
        this.loadRemarks = loadRemarks;
    }

    public String getLoadRemarks()
    {
        return loadRemarks;
    }

    public void setDeliveryLocation(String deliveryLocation)
    {
        this.deliveryLocation = deliveryLocation;
    }

    public String getDeliveryLocation()
    {
        return deliveryLocation;
    }


    public void setDeliveryFrom(Date deliveryFrom)
    {
        this.deliveryFrom = deliveryFrom;
    }

    public Date getDeliveryFrom()
    {
        return deliveryFrom;
    }

    public void setDeliveryUntil(Date deliveryUntil)
    {
        this.deliveryUntil = deliveryUntil;
    }

    public Date getDeliveryUntil()
    {
        return deliveryUntil;
    }

    public void setDeliveryReference(String deliveryReference)
    {
        this.deliveryReference = deliveryReference;
    }

    public String getDeliveryReference()
    {
        return deliveryReference;
    }

    public void setDeliveryRemarks(String deliveryRemarks)
    {
        this.deliveryRemarks = deliveryRemarks;
    }

    public String getDeliveryRemarks()
    {
        return deliveryRemarks;
    }

    public void setDropLocation(String dropLocation)
    {
        this.dropLocation = dropLocation;
    }

    public String getDropLocation()
    {
        return dropLocation;
    }


    public void setDropFrom(Date dropFrom)
    {
        this.dropFrom = dropFrom;
    }

    public Date getDropFrom()
    {
        return dropFrom;
    }

    public void setDropUntil(Date dropUntil)
    {
        this.dropUntil = dropUntil;
    }

    public Date getDropUntil()
    {
        return dropUntil;
    }

    public void setDropReference(String dropReference)
    {
        this.dropReference = dropReference;
    }

    public String getDropReference()
    {
        return dropReference;
    }

    public void setDropRemarks(String dropRemarks)
    {
        this.dropRemarks = dropRemarks;
    }

    public String getDropRemarks()
    {
        return dropRemarks;
    }


    public void setIsDeleted(Long isDeleted)
    {
        this.isDeleted = isDeleted;
    }

    public Long getIsDeleted()
    {
        return isDeleted;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("truckOrderId", getTruckOrderId())
            .append("pickUpLocation", getPickUpLocation())
            .append("pickUpFrom", getPickUpFrom())
            .append("pickUpUntil", getPickUpUntil())
            .append("pickUpReference", getPickUpReference())
            .append("pickUpRemarks", getPickUpRemarks())
            .append("deliveryCustomerName", getDeliveryCustomerName())
            .append("loadLocation", getLoadLocation())
            .append("loadCustomerName", getLoadCustomerName())
            .append("loadFrom", getLoadFrom())
            .append("loadUntil", getLoadUntil())
            .append("loadReference", getLoadReference())
            .append("loadRemarks", getLoadRemarks())
            .append("deliveryLocation", getDeliveryLocation())
            .append("deliveryFrom", getDeliveryFrom())
            .append("deliveryUntil", getDeliveryUntil())
            .append("deliveryReference", getDeliveryReference())
            .append("deliveryRemarks", getDeliveryRemarks())
            .append("dropLocation", getDropLocation())
            .append("dropFrom", getDropFrom())
            .append("dropUntil", getDropUntil())
            .append("dropReference", getDropReference())
            .append("dropRemarks", getDropRemarks())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
