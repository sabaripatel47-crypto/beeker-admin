package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货直送路程区间货车系数对象 cgo_bulk_cargo_distance_range
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkCargoDistanceRange extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 区间值1 */
    @Excel(name = "区间值1")
    private Double intervalValueFirst;

    /** 区间值2 */
    @Excel(name = "区间值2")
    private Double intervalValueSecond;

    /** 起步价 */
    @Excel(name = "起步价")
    private BigDecimal startPrice;

    /** 是否删除，0否1是 */
    private Integer isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setIntervalValueFirst(Double intervalValueFirst) 
    {
        this.intervalValueFirst = intervalValueFirst;
    }

    public Double getIntervalValueFirst() 
    {
        return intervalValueFirst;
    }

    public void setIntervalValueSecond(Double intervalValueSecond) 
    {
        this.intervalValueSecond = intervalValueSecond;
    }

    public Double getIntervalValueSecond() 
    {
        return intervalValueSecond;
    }

    public void setStartPrice(BigDecimal startPrice) 
    {
        this.startPrice = startPrice;
    }

    public BigDecimal getStartPrice() 
    {
        return startPrice;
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
            .append("intervalValueFirst", getIntervalValueFirst())
            .append("intervalValueSecond", getIntervalValueSecond())
            .append("startPrice", getStartPrice())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}

