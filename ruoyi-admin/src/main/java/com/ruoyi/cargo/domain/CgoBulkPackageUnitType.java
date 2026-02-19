package com.ruoyi.cargo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货货物包装单元信息对象 cgo_bulk_package_unit_type
 * 
 * @author A1
 * @date 2025-01-27
 */
public class CgoBulkPackageUnitType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 包装类型 */
    @Excel(name = "包装类型")
    private String packageType;

    /** 默认长度 */
    @Excel(name = "默认长度")
    private Double defaultLength;

    /** 默认宽度 */
    @Excel(name = "默认宽度")
    private Double defaultWidth;

    /** 默认高度 */
    @Excel(name = "默认高度")
    private Double defaultHeight;

    /** 默认单位重量 */
    @Excel(name = "默认单位重量")
    private Double defaultUnitWeight;

    /** 最大长度 */
    @Excel(name = "最大长度")
    private Double maxLength;

    /** 最大宽度 */
    @Excel(name = "最大宽度")
    private Double maxWidth;

    /** 最大高度 */
    @Excel(name = "最大高度")
    private Double maxHeight;

    /** 最大单位重量 */
    @Excel(name = "最大单位重量")
    private Double maxUnitWeight;

    /** 是否删除，0：否，1：是 */
    private Integer isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setPackageType(String packageType) 
    {
        this.packageType = packageType;
    }

    public String getPackageType() 
    {
        return packageType;
    }

    public void setDefaultLength(Double defaultLength)
    {
        this.defaultLength = defaultLength;
    }

    public Double getDefaultLength()
    {
        return defaultLength;
    }

    public void setDefaultWidth(Double defaultWidth)
    {
        this.defaultWidth = defaultWidth;
    }

    public Double getDefaultWidth()
    {
        return defaultWidth;
    }

    public void setDefaultHeight(Double defaultHeight) 
    {
        this.defaultHeight = defaultHeight;
    }

    public Double getDefaultHeight() 
    {
        return defaultHeight;
    }

    public void setDefaultUnitWeight(Double defaultUnitWeight) 
    {
        this.defaultUnitWeight = defaultUnitWeight;
    }

    public Double getDefaultUnitWeight() 
    {
        return defaultUnitWeight;
    }

    public void setMaxLength(Double maxLength)
    {
        this.maxLength = maxLength;
    }

    public Double getMaxLength()
    {
        return maxLength;
    }

    public void setMaxWidth(Double maxWidth)
    {
        this.maxWidth = maxWidth;
    }

    public Double getMaxWidth()
    {
        return maxWidth;
    }

    public void setMaxHeight(Double maxHeight)
    {
        this.maxHeight = maxHeight;
    }

    public Double getMaxHeight()
    {
        return maxHeight;
    }

    public void setMaxUnitWeight(Double maxUnitWeight)
    {
        this.maxUnitWeight = maxUnitWeight;
    }

    public Double getMaxUnitWeight()
    {
        return maxUnitWeight;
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
            .append("packageType", getPackageType())
            .append("defaultLength", getDefaultLength())
            .append("defaultWidth", getDefaultWidth())
            .append("defaultHeight", getDefaultHeight())
            .append("defaultUnitWeight", getDefaultUnitWeight())
            .append("maxLength", getMaxLength())
            .append("maxWidth", getMaxWidth())
            .append("maxHeight", getMaxHeight())
            .append("maxUnitWeight", getMaxUnitWeight())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
