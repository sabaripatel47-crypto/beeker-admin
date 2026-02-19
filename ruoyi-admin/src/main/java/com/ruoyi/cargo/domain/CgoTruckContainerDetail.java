package com.ruoyi.cargo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集卡集装箱信息对象 cgo_truck_container_detail
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoTruckContainerDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 集卡订单id */
    @Excel(name = "集卡订单id")
    private String truckOrderId;

    /** 集装箱数量 */
    @Excel(name = "集装箱数量")
    private Long containerCount;

    /** 如果集装箱数量是多个，用户填写集装箱组名称 */
    @Excel(name = "集装箱组名称")
    private String groupName;

    /** 集装箱类型 */
    @Excel(name = "集装箱类型")
    private String containerType;

    /** 集装箱标准信息 */
    @Excel(name = "集装箱标准信息")
    private String isoType;

    /** 航运公司 */
    @Excel(name = "航运公司")
    private String shippingLine;

    /** 集装箱号码 */
    @Excel(name = "集装箱号码")
    private String containerNumber;

    /** 海关锁号码 */
    @Excel(name = "海关锁号码")
    private String seal;

    /** 是否删除，0：否，1：是 */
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

    public void setContainerCount(Long containerCount) 
    {
        this.containerCount = containerCount;
    }

    public Long getContainerCount() 
    {
        return containerCount;
    }

    public void setGroupName(String groupName) 
    {
        this.groupName = groupName;
    }

    public String getGroupName() 
    {
        return groupName;
    }

    public void setContainerType(String containerType) 
    {
        this.containerType = containerType;
    }

    public String getContainerType() 
    {
        return containerType;
    }

    public void setIsoType(String isoType) 
    {
        this.isoType = isoType;
    }

    public String getIsoType() 
    {
        return isoType;
    }

    public void setShippingLine(String shippingLine) 
    {
        this.shippingLine = shippingLine;
    }

    public String getShippingLine() 
    {
        return shippingLine;
    }

    public void setContainerNumber(String containerNumber) 
    {
        this.containerNumber = containerNumber;
    }

    public String getContainerNumber() 
    {
        return containerNumber;
    }

    public void setSeal(String seal) 
    {
        this.seal = seal;
    }

    public String getSeal() 
    {
        return seal;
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
            .append("containerCount", getContainerCount())
            .append("groupName", getGroupName())
            .append("containerType", getContainerType())
            .append("isoType", getIsoType())
            .append("shippingLine", getShippingLine())
            .append("containerNumber", getContainerNumber())
            .append("seal", getSeal())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
