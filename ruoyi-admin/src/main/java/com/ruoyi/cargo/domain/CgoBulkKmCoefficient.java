package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货公里系数对象 cgo_bulk_km_coefficient
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkKmCoefficient extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 系数区间起始值 */
    @Excel(name = "系数区间起始值")
    private BigDecimal coefficientRangeStart;

    /** 系数区间结束值 */
    @Excel(name = "系数区间结束值")
    private BigDecimal coefficientRangeEnd;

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

    public void setCoefficientRangeStart(BigDecimal coefficientRangeStart) 
    {
        this.coefficientRangeStart = coefficientRangeStart;
    }

    public BigDecimal getCoefficientRangeStart() 
    {
        return coefficientRangeStart;
    }

    public void setCoefficientRangeEnd(BigDecimal coefficientRangeEnd) 
    {
        this.coefficientRangeEnd = coefficientRangeEnd;
    }

    public BigDecimal getCoefficientRangeEnd() 
    {
        return coefficientRangeEnd;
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
            .append("coefficientRangeStart", getCoefficientRangeStart())
            .append("coefficientRangeEnd", getCoefficientRangeEnd())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
