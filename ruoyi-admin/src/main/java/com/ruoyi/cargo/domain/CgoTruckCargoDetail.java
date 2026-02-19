package com.ruoyi.cargo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集卡货物信息对象 cgo_truck_cargo_detail
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoTruckCargoDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 集卡订单id */
    @Excel(name = "集卡订单id")
    private String truckOrderId;

    /** 货物总重量 */
    @Excel(name = "货物总重量")
    private Double cargoGrossWeight;

    /** 1：是，0：否 */
    @Excel(name = "是否危险品", readConverterExp = "1=是,0=否")
    private Long isAdr;

    /** 危险品号码 */
    @Excel(name = "危险品号码")
    private String unCode;

    /** 货物描述信息 */
    @Excel(name = "货物描述信息")
    private String description;


    /** 其他信息 */
    @Excel(name = "其他信息")
    private String addtionalInformation;

    /** 是否删除，0否，1是 */
    private Long isDeleted;


    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setTruckOrderId(String truckOrderId) 
    {
        this.truckOrderId = truckOrderId;
    }

    public String getTruckOrderId() 
    {
        return truckOrderId;
    }

    public void setCargoGrossWeight(Double cargoGrossWeight) 
    {
        this.cargoGrossWeight = cargoGrossWeight;
    }

    public Double getCargoGrossWeight() 
    {
        return cargoGrossWeight;
    }

    public void setIsAdr(Long isAdr) 
    {
        this.isAdr = isAdr;
    }

    public Long getIsAdr() 
    {
        return isAdr;
    }

    public void setUnCode(String unCode) 
    {
        this.unCode = unCode;
    }

    public String getUnCode() 
    {
        return unCode;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }


    public void setAddtionalInformation(String addtionalInformation) 
    {
        this.addtionalInformation = addtionalInformation;
    }

    public String getAddtionalInformation() 
    {
        return addtionalInformation;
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
            .append("truckOrderId", getTruckOrderId())
            .append("cargoGrossWeight", getCargoGrossWeight())
            .append("isAdr", getIsAdr())
            .append("unCode", getUnCode())
            .append("description", getDescription())
            .append("addtionalInformation", getAddtionalInformation())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
