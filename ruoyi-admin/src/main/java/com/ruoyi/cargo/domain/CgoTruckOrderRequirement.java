package com.ruoyi.cargo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集卡订单客户额外需求对象 cgo_truck_order_requirement
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoTruckOrderRequirement extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 对应集卡订单id */
    @Excel(name = "对应集卡订单id")
    private String truckOrderId;

    /** 额外需求名称 */
    @Excel(name = "额外需求名称")
    private String requirementName;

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

    public void setTruckOrderId(String truckOrderId) 
    {
        this.truckOrderId = truckOrderId;
    }

    public String getTruckOrderId() 
    {
        return truckOrderId;
    }

    public void setRequirementName(String requirementName) 
    {
        this.requirementName = requirementName;
    }

    public String getRequirementName() 
    {
        return requirementName;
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
            .append("truckOrderId", getTruckOrderId())
            .append("requirementName", getRequirementName())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("isDeleted", getIsDeleted())
            .toString();
    }
}

