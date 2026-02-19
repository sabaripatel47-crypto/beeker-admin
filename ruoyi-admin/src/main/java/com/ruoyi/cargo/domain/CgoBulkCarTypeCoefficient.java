package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货直送车型系数对象 cgo_bulk_car_type_coefficient
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkCarTypeCoefficient extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 货车类型 */
    @Excel(name = "货车类型")
    private String carType;

    /** 基础价格 */
    @Excel(name = "基础价格")
    private BigDecimal basePrice;

    /** 重量阈值 */
    @Excel(name = "重量阈值")
    private Double weightThreshold;

    /** loadingmeter阈值 */
    @Excel(name = "loadingmeter阈值")
    private BigDecimal loadingmeterThreshold;

    /** 第一段路程价格区间系数 */
    @Excel(name = "第一段路程价格区间系数")
    private BigDecimal firstDistanceRange;

    /** 第二段路程价格区间系数 */
    @Excel(name = "第二段路程价格区间系数")
    private BigDecimal secondDistanceRange;

    /** 第三段路程价格区间系数 */
    @Excel(name = "第三段路程价格区间系数")
    private BigDecimal thirdDistanceRange;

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

    public void setCarType(String carType) 
    {
        this.carType = carType;
    }

    public String getCarType() 
    {
        return carType;
    }

    public void setBasePrice(BigDecimal basePrice) 
    {
        this.basePrice = basePrice;
    }

    public BigDecimal getBasePrice() 
    {
        return basePrice;
    }

    public void setWeightThreshold(Double weightThreshold) 
    {
        this.weightThreshold = weightThreshold;
    }

    public Double getWeightThreshold() 
    {
        return weightThreshold;
    }

    public void setLoadingmeterThreshold(BigDecimal loadingmeterThreshold) 
    {
        this.loadingmeterThreshold = loadingmeterThreshold;
    }

    public BigDecimal getLoadingmeterThreshold() 
    {
        return loadingmeterThreshold;
    }

    public void setFirstDistanceRange(BigDecimal firstDistanceRange) 
    {
        this.firstDistanceRange = firstDistanceRange;
    }

    public BigDecimal getFirstDistanceRange() 
    {
        return firstDistanceRange;
    }

    public void setSecondDistanceRange(BigDecimal secondDistanceRange) 
    {
        this.secondDistanceRange = secondDistanceRange;
    }

    public BigDecimal getSecondDistanceRange() 
    {
        return secondDistanceRange;
    }

    public void setThirdDistanceRange(BigDecimal thirdDistanceRange) 
    {
        this.thirdDistanceRange = thirdDistanceRange;
    }

    public BigDecimal getThirdDistanceRange() 
    {
        return thirdDistanceRange;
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
            .append("carType", getCarType())
            .append("basePrice", getBasePrice())
            .append("weightThreshold", getWeightThreshold())
            .append("loadingmeterThreshold", getLoadingmeterThreshold())
            .append("firstDistanceRange", getFirstDistanceRange())
            .append("secondDistanceRange", getSecondDistanceRange())
            .append("thirdDistanceRange", getThirdDistanceRange())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}

