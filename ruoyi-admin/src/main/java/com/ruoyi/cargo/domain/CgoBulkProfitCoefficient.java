package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货直送路程区间与利润系数关系对象 cgo_bulk_profit_coefficient
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkProfitCoefficient extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 左区间值 */
    @Excel(name = "左区间值")
    private Double leftIntervalValue;

    /** 右区间值 */
    @Excel(name = "右区间值")
    private Double rightIntervalValue;

    /** 利润系数 */
    @Excel(name = "利润系数")
    private BigDecimal profitCoefficient;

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

    public void setLeftIntervalValue(Double leftIntervalValue) 
    {
        this.leftIntervalValue = leftIntervalValue;
    }

    public Double getLeftIntervalValue() 
    {
        return leftIntervalValue;
    }

    public void setRightIntervalValue(Double rightIntervalValue) 
    {
        this.rightIntervalValue = rightIntervalValue;
    }

    public Double getRightIntervalValue() 
    {
        return rightIntervalValue;
    }

    public void setProfitCoefficient(BigDecimal profitCoefficient) 
    {
        this.profitCoefficient = profitCoefficient;
    }

    public BigDecimal getProfitCoefficient() 
    {
        return profitCoefficient;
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
            .append("leftIntervalValue", getLeftIntervalValue())
            .append("rightIntervalValue", getRightIntervalValue())
            .append("profitCoefficient", getProfitCoefficient())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}

