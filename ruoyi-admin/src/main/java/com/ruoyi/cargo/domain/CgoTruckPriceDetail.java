package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集卡价格信息对象 cgo_truck_price_detail
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoTruckPriceDetail extends BaseEntity
{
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

    /** 该笔订单计算价格时的google路程距离 */
    @Excel(name = "Google路程距离")
    private Double googleDistance;

    /** 该笔订单计算价格时的实际路程距离 */
    @Excel(name = "实际路程距离")
    private Double actualDistance;

    /** 该笔订单计算价格时的公里系数 */
    @Excel(name = "公里系数")
    private BigDecimal kmCoefficient;

    /** 是否有经停点0否1是 */
    @Excel(name = "是否有经停点", readConverterExp = "0=否,1=是")
    private Long isLoading;

    /** 提柜国家场站固定费用 */
    @Excel(name = "提柜国家场站固定费用")
    private BigDecimal pickPrice;

    /** 还柜国家场站固定费用 */
    @Excel(name = "还柜国家场站固定费用")
    private BigDecimal dropPrice;

    /** 提柜国家成本系数 */
    @Excel(name = "提柜国家成本系数")
    private BigDecimal costCoefficient;

    /** 提柜国家起步价 */
    @Excel(name = "提柜国家起步价")
    private BigDecimal startPrice;

    /** 客户所在企业等级 */
    @Excel(name = "客户所在企业等级")
    private String customerLevel;

    /** 客户所在企业等级的利润系数 */
    @Excel(name = "客户所在企业等级的利润系数")
    private BigDecimal levelCoefficient;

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

    public void setGoogleDistance(Double googleDistance) 
    {
        this.googleDistance = googleDistance;
    }

    public Double getGoogleDistance() 
    {
        return googleDistance;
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

    public void setIsLoading(Long isLoading) 
    {
        this.isLoading = isLoading;
    }

    public Long getIsLoading() 
    {
        return isLoading;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("truckOrderId", getTruckOrderId())
            .append("routePrice", getRoutePrice())
            .append("totalPrice", getTotalPrice())
            .append("googleDistance", getGoogleDistance())
            .append("actualDistance", getActualDistance())
            .append("kmCoefficient", getKmCoefficient())
            .append("isLoading", getIsLoading())
            .append("pickPrice", getPickPrice())
            .append("dropPrice", getDropPrice())
            .append("costCoefficient", getCostCoefficient())
            .append("startPrice", getStartPrice())
            .append("customerLevel", getCustomerLevel())
            .append("levelCoefficient", getLevelCoefficient())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
