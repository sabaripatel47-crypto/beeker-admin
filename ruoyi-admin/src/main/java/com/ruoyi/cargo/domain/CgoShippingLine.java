package com.ruoyi.cargo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 航运线对象 cgo_shipping_line
 * 
 * @author A1
 * @date 2025-09-18
 */
public class CgoShippingLine extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 航司编码 */
    @Excel(name = "航司编码")
    private String shippingLineCode;

    /** 航司名称 */
    @Excel(name = "航司名称")
    private String shippingLineName;

    /** 是否删除，0：否，1：是 */
    private Long isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setShippingLineCode(String shippingLineCode) 
    {
        this.shippingLineCode = shippingLineCode;
    }

    public String getShippingLineCode() 
    {
        return shippingLineCode;
    }

    public void setShippingLineName(String shippingLineName) 
    {
        this.shippingLineName = shippingLineName;
    }

    public String getShippingLineName() 
    {
        return shippingLineName;
    }

    public void setIsDeleted(Long isDeleted) 
    {
        this.isDeleted = isDeleted;
    }

    public Long getIsDeleted() 
    {
        return isDeleted;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("shippingLineCode", getShippingLineCode())
            .append("shippingLineName", getShippingLineName())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("isDeleted", getIsDeleted())
            .toString();
    }
}
