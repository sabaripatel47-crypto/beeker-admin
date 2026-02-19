package com.ruoyi.cargo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 供应商服务地区信息对象 cgo_supplier_area_info
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public class CgoSupplierAreaInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 供应商主键id */
    @Excel(name = "供应商主键id")
    private Long supplierId;

    /** 供应商服务地区 */
    @Excel(name = "供应商服务地区")
    private String supplierArea;

    /** 是否删除0否1是 */
    @Excel(name = "是否删除0否1是")
    private Integer isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setSupplierId(Long supplierId) 
    {
        this.supplierId = supplierId;
    }

    public Long getSupplierId() 
    {
        return supplierId;
    }
    public void setSupplierArea(String supplierArea) 
    {
        this.supplierArea = supplierArea;
    }

    public String getSupplierArea() 
    {
        return supplierArea;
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
            .append("supplierId", getSupplierId())
            .append("supplierArea", getSupplierArea())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
