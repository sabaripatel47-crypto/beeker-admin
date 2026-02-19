package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货基础价格系数对象 cgo_bulk_base_coefficient
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkBaseCoefficient extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 基础额外价格 */
    @Excel(name = "基础额外价格")
    private BigDecimal baseExtraPrice;

    /** 最低价格门槛 */
    @Excel(name = "最低价格门槛")
    private BigDecimal lowestPriceThreshold;

    /** 高级额外价格 */
    @Excel(name = "高级额外价格")
    private BigDecimal premiumExtraPrice;

    /** 每7.2km额外价格 */
    @Excel(name = "每7.2km额外价格")
    private BigDecimal extraPricePerKm;

    /** 每km价格 */
    @Excel(name = "每km价格")
    private BigDecimal pricePerKm;

    /** 基础价格 */
    @Excel(name = "基础价格")
    private BigDecimal priceBase;

    /** 基础里程 */
    @Excel(name = "基础里程")
    private BigDecimal baseMileage;

    /** 保险价格系数 */
    @Excel(name = "保险价格系数")
    private BigDecimal insuranceCoefficient;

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

    public void setBaseExtraPrice(BigDecimal baseExtraPrice) 
    {
        this.baseExtraPrice = baseExtraPrice;
    }

    public BigDecimal getBaseExtraPrice() 
    {
        return baseExtraPrice;
    }

    public void setLowestPriceThreshold(BigDecimal lowestPriceThreshold) 
    {
        this.lowestPriceThreshold = lowestPriceThreshold;
    }

    public BigDecimal getLowestPriceThreshold() 
    {
        return lowestPriceThreshold;
    }

    public void setPremiumExtraPrice(BigDecimal premiumExtraPrice) 
    {
        this.premiumExtraPrice = premiumExtraPrice;
    }

    public BigDecimal getPremiumExtraPrice() 
    {
        return premiumExtraPrice;
    }

    public void setExtraPricePerKm(BigDecimal extraPricePerKm) 
    {
        this.extraPricePerKm = extraPricePerKm;
    }

    public BigDecimal getExtraPricePerKm() 
    {
        return extraPricePerKm;
    }

    public void setPricePerKm(BigDecimal pricePerKm) 
    {
        this.pricePerKm = pricePerKm;
    }

    public BigDecimal getPricePerKm() 
    {
        return pricePerKm;
    }

    public void setPriceBase(BigDecimal priceBase) 
    {
        this.priceBase = priceBase;
    }

    public BigDecimal getPriceBase() 
    {
        return priceBase;
    }

    public void setBaseMileage(BigDecimal baseMileage) 
    {
        this.baseMileage = baseMileage;
    }

    public BigDecimal getBaseMileage() 
    {
        return baseMileage;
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
            .append("baseExtraPrice", getBaseExtraPrice())
            .append("lowestPriceThreshold", getLowestPriceThreshold())
            .append("premiumExtraPrice", getPremiumExtraPrice())
            .append("extraPricePerKm", getExtraPricePerKm())
            .append("pricePerKm", getPricePerKm())
            .append("priceBase", getPriceBase())
            .append("baseMileage", getBaseMileage())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
