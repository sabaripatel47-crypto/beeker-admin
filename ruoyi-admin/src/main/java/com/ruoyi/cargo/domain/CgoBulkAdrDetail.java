package com.ruoyi.cargo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货ADR信息对象 cgo_bulk_adr_detail
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoBulkAdrDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 关联散货订单唯一标识 */
    @Excel(name = "关联散货订单唯一标识")
    private String bulkOrderId;

    /** 关联散货订单唯一标识 */
    @Excel(name = "关联货物主键id")
    private Long bulkCargoId;

    /** 联合国编号 */
    @Excel(name = "联合国编号")
    private String unNumber;

    /** 数量 */
    @Excel(name = "数量")
    private Integer quantity;

    /** 每件净重 */
    @Excel(name = "每件净重")
    private Integer netWeightPerPiece;

    /** 每件毛重 */
    @Excel(name = "每件毛重")
    private Integer grossWeightPerPiece;

    /** 包装类型 */
    @Excel(name = "包装类型")
    private String typeOfPackaging;

    /** 豁免数量 */
    @Excel(name = "豁免数量")
    private Integer exemptedQuantity;

    /** 有限数量 */
    @Excel(name = "有限数量")
    private Integer limitedQuantity;

    /** 是否对环境有害，0否，1是 */
    @Excel(name = "是否对环境有害", readConverterExp = "0=否,1=是")
    private Integer environmentallyHazardous;

    /** 是否删除，0否，1是 */
    private Integer isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setBulkCargoId(Long bulkCargoId)
    {
        this.bulkCargoId = bulkCargoId;
    }

    public Long getBulkCargoId()
    {
        return bulkCargoId;
    }

    public void setBulkOrderId(String bulkOrderId)
    {
        this.bulkOrderId = bulkOrderId;
    }

    public String getBulkOrderId()
    {
        return bulkOrderId;
    }


    public void setUnNumber(String unNumber) 
    {
        this.unNumber = unNumber;
    }

    public String getUnNumber() 
    {
        return unNumber;
    }

    public void setQuantity(Integer quantity)
    {
        this.quantity = quantity;
    }

    public Integer getQuantity()
    {
        return quantity;
    }

    public void setNetWeightPerPiece(Integer netWeightPerPiece) 
    {
        this.netWeightPerPiece = netWeightPerPiece;
    }

    public Integer getNetWeightPerPiece() 
    {
        return netWeightPerPiece;
    }

    public void setGrossWeightPerPiece(Integer grossWeightPerPiece) 
    {
        this.grossWeightPerPiece = grossWeightPerPiece;
    }

    public Integer getGrossWeightPerPiece() 
    {
        return grossWeightPerPiece;
    }

    public void setTypeOfPackaging(String typeOfPackaging)
    {
        this.typeOfPackaging = typeOfPackaging;
    }

    public String getTypeOfPackaging()
    {
        return typeOfPackaging;
    }

    public void setExemptedQuantity(Integer exemptedQuantity) 
    {
        this.exemptedQuantity = exemptedQuantity;
    }

    public Integer getExemptedQuantity() 
    {
        return exemptedQuantity;
    }

    public void setLimitedQuantity(Integer limitedQuantity) 
    {
        this.limitedQuantity = limitedQuantity;
    }

    public Integer getLimitedQuantity() 
    {
        return limitedQuantity;
    }

    public void setEnvironmentallyHazardous(Integer environmentallyHazardous) 
    {
        this.environmentallyHazardous = environmentallyHazardous;
    }

    public Integer getEnvironmentallyHazardous() 
    {
        return environmentallyHazardous;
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
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("bulkOrderId", getBulkOrderId())
            .append("unNumber", getUnNumber())
            .append("quantity", getQuantity())
            .append("netWeightPerPiece", getNetWeightPerPiece())
            .append("grossWeightPerPiece", getGrossWeightPerPiece())
            .append("typeOfPackaging", getTypeOfPackaging())
            .append("exemptedQuantity", getExemptedQuantity())
            .append("limitedQuantity", getLimitedQuantity())
            .append("environmentallyHazardous", getEnvironmentallyHazardous())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
