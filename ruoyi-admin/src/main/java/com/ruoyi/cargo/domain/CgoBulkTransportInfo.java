package com.ruoyi.cargo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货运输详情信息对象 cgo_bulk_transport_info
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkTransportInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;


    /** 关联散货订单id */
    @Excel(name = "关联散货订单id")
    private String bulkOrderId;

    /** 取货城市 */
    @Excel(name = "取货城市")
    private String pickUpLocation;

    /** 送货城市 */
    @Excel(name = "送货城市")
    private String deliveryLocation;

    /** 取货日期（天） */
    @Excel(name = "取货日期（天）")
    private java.util.Date pickUpDate;


    /** 送货日期（天） */
    @Excel(name = "送货日期（天）")
    private java.util.Date deliveryDate;

    /** 提货公司名称 */
    @Excel(name = "提货公司名称")
    private String pickUpCompanyName;

    /** 提货公司街道 */
    @Excel(name = "提货公司街道")
    private String pickUpCompanyStreetNumber;

    /** 提货公司邮编 */
    @Excel(name = "提货公司邮编")
    private String pickUpCompanyPostalCode;

    /** 提货公司城市 */
    @Excel(name = "提货公司城市")
    private String pickUpCompanyCity;

    /** 提货公司国家 */
    @Excel(name = "提货公司国家")
    private String pickUpCompanyCountry;


    /** 提货联系人姓名 */
    @Excel(name = "提货联系人姓名")
    private String pickUpCustomerName;

    /** 提货联系人邮箱 */
    @Excel(name = "提货联系人邮箱")
    private String pickUpCustomerEmail;

    /** 提货联系人国家电话区号 */
    @Excel(name = "提货联系人国家电话区号")
    private String pickUpCustomerPhonePrefix;

    /** 提货联系人电话 */
    @Excel(name = "提货联系人电话")
    private String pickUpCustomerPhone;

    /** 提货联系人信息 */
    @Excel(name = "提货联系人信息")
    private String pickUpCustomerInformation;

    /** 提货凭证码 */
    @Excel(name = "提货凭证码")
    private String pickUpReference;

    /** 收货公司名称 */
    @Excel(name = "收货公司名称")
    private String deliveryCompanyName;

    /** 收货公司街道 */
    @Excel(name = "收货公司街道")
    private String deliveryCompanyStreetNumber;

    /** 收货公司邮编 */
    @Excel(name = "收货公司邮编")
    private String deliveryCompanyPostalCode;

    /** 收货公司城市 */
    @Excel(name = "收货公司城市")
    private String deliveryCompanyCity;

    /** 收货公司国家 */
    @Excel(name = "收货公司国家")
    private String deliveryCompanyCountry;

    /** 收货联系人姓名 */
    @Excel(name = "收货联系人姓名")
    private String deliveryCustomerName;

    /** 收货联系人邮箱 */
    @Excel(name = "收货联系人邮箱")
    private String deliveryCustomerEmail;

    /** 收货联系人国家电话区号 */
    @Excel(name = "收货联系人国家电话区号")
    private String deliveryCustomerPhonePrefix;

    /** 收货联系人电话 */
    @Excel(name = "收货联系人电话")
    private String deliveryCustomerPhone;

    /** 收货联系人信息 */
    @Excel(name = "收货联系人信息")
    private String deliveryCustomerInformation;

    /** 收货凭证码 */
    @Excel(name = "收货凭证码")
    private String deliveryReference;

    /** 是否删除0否1是 */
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

    public void setPickUpLocation(String pickUpLocation) 
    {
        this.pickUpLocation = pickUpLocation;
    }

    public String getPickUpLocation() 
    {
        return pickUpLocation;
    }

    public void setDeliveryLocation(String deliveryLocation) 
    {
        this.deliveryLocation = deliveryLocation;
    }

    public String getDeliveryLocation() 
    {
        return deliveryLocation;
    }

    public void setPickUpDate(java.util.Date pickUpDate) 
    {
        this.pickUpDate = pickUpDate;
    }

    public java.util.Date getPickUpDate() 
    {
        return pickUpDate;
    }


    public void setDeliveryDate(java.util.Date deliveryDate) 
    {
        this.deliveryDate = deliveryDate;
    }

    public java.util.Date getDeliveryDate() 
    {
        return deliveryDate;
    }

    public void setPickUpCompanyName(String pickUpCompanyName) 
    {
        this.pickUpCompanyName = pickUpCompanyName;
    }

    public String getPickUpCompanyName() 
    {
        return pickUpCompanyName;
    }

    public void setPickUpCompanyStreetNumber(String pickUpCompanyStreetNumber) 
    {
        this.pickUpCompanyStreetNumber = pickUpCompanyStreetNumber;
    }

    public String getPickUpCompanyStreetNumber() 
    {
        return pickUpCompanyStreetNumber;
    }

    public void setPickUpCompanyPostalCode(String pickUpCompanyPostalCode) 
    {
        this.pickUpCompanyPostalCode = pickUpCompanyPostalCode;
    }

    public String getPickUpCompanyPostalCode() 
    {
        return pickUpCompanyPostalCode;
    }

    public void setPickUpCompanyCity(String pickUpCompanyCity) 
    {
        this.pickUpCompanyCity = pickUpCompanyCity;
    }

    public String getPickUpCompanyCity() 
    {
        return pickUpCompanyCity;
    }

    public void setPickUpCompanyCountry(String pickUpCompanyCountry) 
    {
        this.pickUpCompanyCountry = pickUpCompanyCountry;
    }

    public String getPickUpCompanyCountry() 
    {
        return pickUpCompanyCountry;
    }


    public void setPickUpCustomerName(String pickUpCustomerName) 
    {
        this.pickUpCustomerName = pickUpCustomerName;
    }

    public String getPickUpCustomerName() 
    {
        return pickUpCustomerName;
    }

    public void setPickUpCustomerEmail(String pickUpCustomerEmail) 
    {
        this.pickUpCustomerEmail = pickUpCustomerEmail;
    }

    public String getPickUpCustomerEmail() 
    {
        return pickUpCustomerEmail;
    }

    public void setPickUpCustomerPhonePrefix(String pickUpCustomerPhonePrefix) 
    {
        this.pickUpCustomerPhonePrefix = pickUpCustomerPhonePrefix;
    }

    public String getPickUpCustomerPhonePrefix() 
    {
        return pickUpCustomerPhonePrefix;
    }

    public void setPickUpCustomerPhone(String pickUpCustomerPhone) 
    {
        this.pickUpCustomerPhone = pickUpCustomerPhone;
    }

    public String getPickUpCustomerPhone() 
    {
        return pickUpCustomerPhone;
    }

    public void setPickUpCustomerInformation(String pickUpCustomerInformation) 
    {
        this.pickUpCustomerInformation = pickUpCustomerInformation;
    }

    public String getPickUpCustomerInformation() 
    {
        return pickUpCustomerInformation;
    }

    public void setPickUpReference(String pickUpReference) 
    {
        this.pickUpReference = pickUpReference;
    }

    public String getPickUpReference() 
    {
        return pickUpReference;
    }

    public void setDeliveryCompanyName(String deliveryCompanyName) 
    {
        this.deliveryCompanyName = deliveryCompanyName;
    }

    public String getDeliveryCompanyName() 
    {
        return deliveryCompanyName;
    }

    public void setDeliveryCompanyStreetNumber(String deliveryCompanyStreetNumber) 
    {
        this.deliveryCompanyStreetNumber = deliveryCompanyStreetNumber;
    }

    public String getDeliveryCompanyStreetNumber() 
    {
        return deliveryCompanyStreetNumber;
    }

    public void setDeliveryCompanyPostalCode(String deliveryCompanyPostalCode) 
    {
        this.deliveryCompanyPostalCode = deliveryCompanyPostalCode;
    }

    public String getDeliveryCompanyPostalCode() 
    {
        return deliveryCompanyPostalCode;
    }

    public void setDeliveryCompanyCity(String deliveryCompanyCity) 
    {
        this.deliveryCompanyCity = deliveryCompanyCity;
    }

    public String getDeliveryCompanyCity() 
    {
        return deliveryCompanyCity;
    }

    public void setDeliveryCompanyCountry(String deliveryCompanyCountry) 
    {
        this.deliveryCompanyCountry = deliveryCompanyCountry;
    }

    public String getDeliveryCompanyCountry() 
    {
        return deliveryCompanyCountry;
    }

    public void setDeliveryCustomerName(String deliveryCustomerName) 
    {
        this.deliveryCustomerName = deliveryCustomerName;
    }

    public String getDeliveryCustomerName() 
    {
        return deliveryCustomerName;
    }

    public void setDeliveryCustomerEmail(String deliveryCustomerEmail) 
    {
        this.deliveryCustomerEmail = deliveryCustomerEmail;
    }

    public String getDeliveryCustomerEmail() 
    {
        return deliveryCustomerEmail;
    }

    public void setDeliveryCustomerPhonePrefix(String deliveryCustomerPhonePrefix) 
    {
        this.deliveryCustomerPhonePrefix = deliveryCustomerPhonePrefix;
    }

    public String getDeliveryCustomerPhonePrefix() 
    {
        return deliveryCustomerPhonePrefix;
    }

    public void setDeliveryCustomerPhone(String deliveryCustomerPhone) 
    {
        this.deliveryCustomerPhone = deliveryCustomerPhone;
    }

    public String getDeliveryCustomerPhone() 
    {
        return deliveryCustomerPhone;
    }

    public void setDeliveryCustomerInformation(String deliveryCustomerInformation) 
    {
        this.deliveryCustomerInformation = deliveryCustomerInformation;
    }

    public String getDeliveryCustomerInformation() 
    {
        return deliveryCustomerInformation;
    }

    public void setDeliveryReference(String deliveryReference) 
    {
        this.deliveryReference = deliveryReference;
    }

    public String getDeliveryReference() 
    {
        return deliveryReference;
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
            .append("pickUpLocation", getPickUpLocation())
            .append("deliveryLocation", getDeliveryLocation())
            .append("pickUpDate", getPickUpDate())
            .append("deliveryDate", getDeliveryDate())
            .append("pickUpCompanyName", getPickUpCompanyName())
            .append("pickUpCompanyStreetNumber", getPickUpCompanyStreetNumber())
            .append("pickUpCompanyPostalCode", getPickUpCompanyPostalCode())
            .append("pickUpCompanyCity", getPickUpCompanyCity())
            .append("pickUpCompanyCountry", getPickUpCompanyCountry())
            .append("pickUpCustomerName", getPickUpCustomerName())
            .append("pickUpCustomerEmail", getPickUpCustomerEmail())
            .append("pickUpCustomerPhonePrefix", getPickUpCustomerPhonePrefix())
            .append("pickUpCustomerPhone", getPickUpCustomerPhone())
            .append("pickUpCustomerInformation", getPickUpCustomerInformation())
            .append("pickUpReference", getPickUpReference())
            .append("deliveryCompanyName", getDeliveryCompanyName())
            .append("deliveryCompanyStreetNumber", getDeliveryCompanyStreetNumber())
            .append("deliveryCompanyPostalCode", getDeliveryCompanyPostalCode())
            .append("deliveryCompanyCity", getDeliveryCompanyCity())
            .append("deliveryCompanyCountry", getDeliveryCompanyCountry())
            .append("deliveryCustomerName", getDeliveryCustomerName())
            .append("deliveryCustomerEmail", getDeliveryCustomerEmail())
            .append("deliveryCustomerPhonePrefix", getDeliveryCustomerPhonePrefix())
            .append("deliveryCustomerPhone", getDeliveryCustomerPhone())
            .append("deliveryCustomerInformation", getDeliveryCustomerInformation())
            .append("deliveryReference", getDeliveryReference())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
