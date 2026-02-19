package com.ruoyi.cargo.domain.vo;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

public class CgoTruckPriceDetailVo extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 集卡订单id */
    @Excel(name = "集卡订单id")
    private String truckOrderId;

    /** 路程费用 */
    @Excel(name = "路程费用")
    private BigDecimal routePrice;

    /** 总费用 */
    @Excel(name = "总费用")
    private BigDecimal totalPrice;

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

    public void setRoutePrice(BigDecimal routePrice)
    {
        this.routePrice = routePrice;
    }

    public BigDecimal getRoutePrice()
    {
        return routePrice;
    }

    public void setTotalPrice(BigDecimal totalPrice)
    {
        this.totalPrice = totalPrice;
    }

    public BigDecimal getTotalPrice()
    {
        return totalPrice;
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
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("truckOrderId", getTruckOrderId())
                .append("routePrice", getRoutePrice())
                .append("totalPrice", getTotalPrice())
                .append("isDeleted", getIsDeleted())
                .append("createTime", getCreateTime())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
