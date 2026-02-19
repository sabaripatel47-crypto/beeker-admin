package com.ruoyi.cargo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货货物信息对象 cgo_bulk_cargo_detail
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkCargoDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 关联散货订单id */
    @Excel(name = "关联散货订单id")
    private String bulkOrderId;


    /** 货物件数 */
    @Excel(name = "货物件数")
    private Integer cargoCount;

    /** 包装类型 */
    @Excel(name = "包装类型")
    private String packageType;

    /** 货物长度 */
    @Excel(name = "货物长度")
    private Double cargoLength;

    /** 货物宽度 */
    @Excel(name = "货物宽度")
    private Double cargoWidth;

    /** 货物高度 */
    @Excel(name = "货物高度")
    private Double cargoHeight;

    /** 单个货物重量 */
    @Excel(name = "单个货物重量")
    private Double cargoUnitWeight;

    /** 是否堆叠，否：0，是：1 */
    @Excel(name = "是否堆叠", readConverterExp = "0=否,1=是")
    private Integer isStack;

    /** 是否删除。0：否，1：是 */
    private Integer isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setBulkOrderId(String bulkOrderId) 
    {
        this.bulkOrderId = bulkOrderId;
    }

    public String getBulkOrderId() 
    {
        return bulkOrderId;
    }


    public void setCargoCount(Integer cargoCount) 
    {
        this.cargoCount = cargoCount;
    }

    public Integer getCargoCount() 
    {
        return cargoCount;
    }

    public void setPackageType(String packageType) 
    {
        this.packageType = packageType;
    }

    public String getPackageType() 
    {
        return packageType;
    }

    public void setCargoLength(Double cargoLength) 
    {
        this.cargoLength = cargoLength;
    }

    public Double getCargoLength() 
    {
        return cargoLength;
    }

    public void setCargoWidth(Double cargoWidth) 
    {
        this.cargoWidth = cargoWidth;
    }

    public Double getCargoWidth() 
    {
        return cargoWidth;
    }

    public void setCargoHeight(Double cargoHeight) 
    {
        this.cargoHeight = cargoHeight;
    }

    public Double getCargoHeight() 
    {
        return cargoHeight;
    }

    public void setCargoUnitWeight(Double cargoUnitWeight) 
    {
        this.cargoUnitWeight = cargoUnitWeight;
    }

    public Double getCargoUnitWeight() 
    {
        return cargoUnitWeight;
    }

    public void setIsStack(Integer isStack) 
    {
        this.isStack = isStack;
    }

    public Integer getIsStack() 
    {
        return isStack;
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
            .append("bulkOrderId", getBulkOrderId())
            .append("cargoCount", getCargoCount())
            .append("packageType", getPackageType())
            .append("cargoLength", getCargoLength())
            .append("cargoWidth", getCargoWidth())
            .append("cargoHeight", getCargoHeight())
            .append("cargoUnitWeight", getCargoUnitWeight())
            .append("isStack", getIsStack())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
