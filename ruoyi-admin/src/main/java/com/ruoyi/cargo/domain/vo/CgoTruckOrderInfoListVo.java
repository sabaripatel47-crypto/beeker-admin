package com.ruoyi.cargo.domain.vo;

import com.ruoyi.cargo.domain.*;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

public class CgoTruckOrderInfoListVo extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 集卡订单号 */
    @Excel(name = "集卡订单号")
    private String truckOrderId;

    /** 客户个人邮箱 */
    @Excel(name = "客户个人邮箱")
    private String customerEmail;

    /** 客户姓名 */
    @Excel(name = "客户姓名")
    private String customerName;

    /** 客户所属企业 */
    @Excel(name = "客户所属企业")
    private String customerCompany;

    /** 下单用户ID */
    @Excel(name = "下单用户ID")
    private Long customerId;

    /** 进口1出口2中转3 */
    @Excel(name = "运输类型", readConverterExp = "1=进口,2=出口,3=中转")
    private Long transportType;

    /** 是否多个集装箱，0否，1是 */
    @Excel(name = "是否多个集装箱", readConverterExp = "0=否,1=是")
    private Long isMultiple;

    /** 已询价已下单正在运输运输完成等 */
    @Excel(name = "订单状态")
    private String truckOrderStatus;

    /** 订单状态备注信息 */
    @Excel(name = "订单状态备注信息")
    private String truckOrderStatusInfo;

    /** 订单备注信息 */
    @Excel(name = "订单备注信息")
    private String truckOrderRemark;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 是否删除：0未删除，1已删除 */
    private Long isDeleted;

    /** 额外费用列表 */
    private List<CgoTruckExtraPrice> extraFees;

    /** 客户额外需求列表 */
    private List<CgoTruckOrderRequirement> requirements;

    /** 价格详情 */
    private CgoTruckPriceDetailVo priceDetailVo;

    /** 路线详情列表 */
    private List<CgoTruckRouteDetail> routeDetails;

    /** 货物详情列表 */
    private List<CgoTruckCargoDetail> cargoDetails;

    /** 集装箱详情列表 */
    private List<CgoTruckContainerDetail> containerDetails;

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

    public void setCustomerId(Long customerId)
    {
        this.customerId = customerId;
    }

    public Long getCustomerId()
    {
        return customerId;
    }

    public void setTransportType(Long transportType)
    {
        this.transportType = transportType;
    }

    public Long getTransportType()
    {
        return transportType;
    }

    public void setIsMultiple(Long isMultiple)
    {
        this.isMultiple = isMultiple;
    }

    public Long getIsMultiple()
    {
        return isMultiple;
    }

    public void setTruckOrderStatus(String truckOrderStatus)
    {
        this.truckOrderStatus = truckOrderStatus;
    }

    public String getTruckOrderStatus()
    {
        return truckOrderStatus;
    }

    public void setTruckOrderStatusInfo(String truckOrderStatusInfo)
    {
        this.truckOrderStatusInfo = truckOrderStatusInfo;
    }

    public String getTruckOrderStatusInfo()
    {
        return truckOrderStatusInfo;
    }

    public void setTruckOrderRemark(String truckOrderRemark)
    {
        this.truckOrderRemark = truckOrderRemark;
    }

    public String getTruckOrderRemark()
    {
        return truckOrderRemark;
    }

    public void setCreator(String creator)
    {
        this.creator = creator;
    }

    public String getCreator()
    {
        return creator;
    }

    public void setIsDeleted(Long isDeleted)
    {
        this.isDeleted = isDeleted;
    }

    public Long getIsDeleted()
    {
        return isDeleted;
    }

    public void setExtraFees(List<CgoTruckExtraPrice> extraFees)
    {
        this.extraFees = extraFees;
    }

    public List<CgoTruckExtraPrice> getExtraFees()
    {
        return extraFees;
    }

    public void setRequirements(List<CgoTruckOrderRequirement> requirements)
    {
        this.requirements = requirements;
    }

    public List<CgoTruckOrderRequirement> getRequirements()
    {
        return requirements;
    }

    public void setPriceDetailVo(CgoTruckPriceDetailVo priceDetailVo)
    {
        this.priceDetailVo = priceDetailVo;
    }

    public CgoTruckPriceDetailVo getPriceDetailVo()
    {
        return priceDetailVo;
    }

    public void setRouteDetails(List<CgoTruckRouteDetail> routeDetails)
    {
        this.routeDetails = routeDetails;
    }

    public List<CgoTruckRouteDetail> getRouteDetails()
    {
        return routeDetails;
    }

    public void setCargoDetails(List<CgoTruckCargoDetail> cargoDetails)
    {
        this.cargoDetails = cargoDetails;
    }

    public List<CgoTruckCargoDetail> getCargoDetails()
    {
        return cargoDetails;
    }

    public void setContainerDetails(List<CgoTruckContainerDetail> containerDetails)
    {
        this.containerDetails = containerDetails;
    }

    public List<CgoTruckContainerDetail> getContainerDetails()
    {
        return containerDetails;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("truckOrderId", getTruckOrderId())
                .append("customerEmail", getCustomerEmail())
                .append("customerName", getCustomerName())
                .append("customerCompany", getCustomerCompany())
                .append("customerId", getCustomerId())
                .append("transportType", getTransportType())
                .append("isMultiple", getIsMultiple())
                .append("truckOrderStatus", getTruckOrderStatus())
                .append("truckOrderStatusInfo", getTruckOrderStatusInfo())
                .append("truckOrderRemark", getTruckOrderRemark())
                .append("creator", getCreator())
                .append("isDeleted", getIsDeleted())
                .append("createTime", getCreateTime())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
