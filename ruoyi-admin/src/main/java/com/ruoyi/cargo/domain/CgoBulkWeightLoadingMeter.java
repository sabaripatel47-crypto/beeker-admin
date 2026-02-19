package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货weight与loading_meter对应值对象 cgo_bulk_weight_loading_meter
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkWeightLoadingMeter extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 散货货物重量 */
    @Excel(name = "散货货物重量")
    private Double weight;

    /** loadingmeter系数 */
    @Excel(name = "loadingmeter系数")
    private Double loadingMeter;

    /** 对应值 */
    @Excel(name = "对应值")
    private BigDecimal value;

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

    public void setWeight(Double weight) 
    {
        this.weight = weight;
    }

    public Double getWeight() 
    {
        return weight;
    }

    public void setLoadingMeter(Double loadingMeter) 
    {
        this.loadingMeter = loadingMeter;
    }

    public Double getLoadingMeter() 
    {
        return loadingMeter;
    }

    public void setValue(BigDecimal value) 
    {
        this.value = value;
    }

    public BigDecimal getValue() 
    {
        return value;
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
            .append("weight", getWeight())
            .append("loadingMeter", getLoadingMeter())
            .append("value", getValue())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
