package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集卡国家成本系数与额外固定金额对象 cgo_bulk_country_coefficient
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkCountryCoefficient extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 国家代码 */
    @Excel(name = "国家代码")
    private String countryCode;

    /** 国家名称 */
    @Excel(name = "国家名称")
    private String countryName;

    /** 国家成本系数值 */
    @Excel(name = "国家成本系数值")
    private BigDecimal costCoefficient;

    /** 国家场站固定费用 */
    @Excel(name = "国家场站固定费用")
    private BigDecimal fixedFeeAmount;

    /** 国家运输起步价 */
    @Excel(name = "国家运输起步价")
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

    public void setCountryCode(String countryCode) 
    {
        this.countryCode = countryCode;
    }

    public String getCountryCode() 
    {
        return countryCode;
    }

    public void setCountryName(String countryName) 
    {
        this.countryName = countryName;
    }

    public String getCountryName() 
    {
        return countryName;
    }

    public void setCostCoefficient(BigDecimal costCoefficient) 
    {
        this.costCoefficient = costCoefficient;
    }

    public BigDecimal getCostCoefficient() 
    {
        return costCoefficient;
    }

    public void setFixedFeeAmount(BigDecimal fixedFeeAmount) 
    {
        this.fixedFeeAmount = fixedFeeAmount;
    }

    public BigDecimal getFixedFeeAmount() 
    {
        return fixedFeeAmount;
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
            .append("countryCode", getCountryCode())
            .append("countryName", getCountryName())
            .append("costCoefficient", getCostCoefficient())
            .append("fixedFeeAmount", getFixedFeeAmount())
            .append("startPrice", getStartPrice())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
