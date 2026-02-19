package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货需求对象 cgo_bulk_requirement
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkRequirement extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 需求名称 */
    @Excel(name = "需求名称")
    private String requirementName;

    /** 需求价格 */
    @Excel(name = "需求价格")
    private BigDecimal requirementPrice;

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

    public void setRequirementName(String requirementName) 
    {
        this.requirementName = requirementName;
    }

    public String getRequirementName() 
    {
        return requirementName;
    }

    public void setRequirementPrice(BigDecimal requirementPrice) 
    {
        this.requirementPrice = requirementPrice;
    }

    public BigDecimal getRequirementPrice() 
    {
        return requirementPrice;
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
            .append("requirementName", getRequirementName())
            .append("requirementPrice", getRequirementPrice())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
