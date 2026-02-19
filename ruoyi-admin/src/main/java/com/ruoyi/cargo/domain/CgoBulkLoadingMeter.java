package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货loadingmeter系数对应extra_price_ratio值对象 cgo_bulk_loading_meter
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkLoadingMeter extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** loadingmeter系数 */
    @Excel(name = "loadingmeter系数")
    private Double loadingMeter;

    /** 额外价格系数 */
    @Excel(name = "额外价格系数")
    private BigDecimal extraPriceRatio;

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

    public void setLoadingMeter(Double loadingMeter) 
    {
        this.loadingMeter = loadingMeter;
    }

    public Double getLoadingMeter() 
    {
        return loadingMeter;
    }

    public void setExtraPriceRatio(BigDecimal extraPriceRatio) 
    {
        this.extraPriceRatio = extraPriceRatio;
    }

    public BigDecimal getExtraPriceRatio() 
    {
        return extraPriceRatio;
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
            .append("loadingMeter", getLoadingMeter())
            .append("extraPriceRatio", getExtraPriceRatio())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
