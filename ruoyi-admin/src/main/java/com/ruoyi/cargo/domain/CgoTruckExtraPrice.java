package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集卡额外费用对象 cgo_truck_extra_price
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoTruckExtraPrice extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 集卡订单ID */
    @Excel(name = "集卡订单ID")
    private String truckOrderId;

    /** 额外费用名称 */
    @Excel(name = "额外费用名称")
    private String extraFeeName;

    /** 额外费用金额 */
    @Excel(name = "额外费用金额")
    private BigDecimal extraFee;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /** 是否删除，0：否，1是 */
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
    public void setExtraFeeName(String extraFeeName) 
    {
        this.extraFeeName = extraFeeName;
    }

    public String getExtraFeeName() 
    {
        return extraFeeName;
    }
    public void setExtraFee(BigDecimal extraFee) 
    {
        this.extraFee = extraFee;
    }

    public BigDecimal getExtraFee() 
    {
        return extraFee;
    }
    public void setCreateTime(Date createTime) 
    {
        this.createTime = createTime;
    }

    public Date getCreateTime() 
    {
        return createTime;
    }
    public void setUpdateTime(Date updateTime) 
    {
        this.updateTime = updateTime;
    }

    public Date getUpdateTime() 
    {
        return updateTime;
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
            .append("extraFeeName", getExtraFeeName())
            .append("extraFee", getExtraFee())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("isDeleted", getIsDeleted())
            .toString();
    }
}
