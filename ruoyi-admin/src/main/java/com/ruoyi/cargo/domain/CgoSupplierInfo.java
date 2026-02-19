package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import cn.hutool.core.date.DateTime;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 供应商信息对象 cgo_supplier_info
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public class CgoSupplierInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 供应商公司抬头 */
    @Excel(name = "供应商公司抬头")
    private String header;

    /** 供应商公司全称 */
    @Excel(name = "供应商公司全称")
    private String supplierName;

    /** 供应商公司主要联系邮箱 */
    @Excel(name = "供应商公司主要联系邮箱")
    private String contactEmail;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String supplierPhone;

    /** 财务部门专用邮箱 */
    @Excel(name = "财务部门专用邮箱")
    private String financeEmail;

    /** 供应商付款账期 */
    @Excel(name = "供应商付款账期")
    private String paymentDays;

    /** 供应商信用额度 */
    @Excel(name = "供应商信用额度")
    private BigDecimal creditLine;

    /** 供应商的优势路线起点 */
    @Excel(name = "供应商的优势路线起点")
    private String perferedRouteStart;

    /** 供应商的优势路线终点 */
    @Excel(name = "供应商的优势路线终点")
    private String perferedRouteEnd;

    /** 供应商专属价格 */
    @Excel(name = "供应商专属价格")
    private BigDecimal fixedPrice;

    /** 供应商合作时间 */
    @Excel(name = "供应商合作时间")
    private Date cooperationTime;

    /** 供应商等级评定ABCDEF,A常用，F黑名单 */
    @Excel(name = "供应商等级评定", readConverterExp = "A=常用,B=一般,C=普通,D=较差,E=很差,F=黑名单")
    private String supplierRating;

    /** 是否支持api对接0否1是 */
    @Excel(name = "是否支持api对接", readConverterExp = "0=否,1=是")
    private Integer isApi;

    /** 供应商资质审核状态0未审核1通过2不通过 */
    @Excel(name = "供应商资质审核状态", readConverterExp = "0=未审核,1=通过,2=不通过")
    private Integer isPass;

    /** 是否删除 */
    @Excel(name = "是否删除")
    private Integer isDeleted;

    /** 添加供应商操作员id */
    private Long operatorId;

    /** 供应商服务类型信息列表 */
    private List<CgoSupplierServiceTypeInfo> serviceTypes;

    /** 供应商服务地区信息列表 */
    private List<CgoSupplierAreaInfo> serviceAreas;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setHeader(String header) 
    {
        this.header = header;
    }

    public String getHeader() 
    {
        return header;
    }
    public void setSupplierName(String supplierName) 
    {
        this.supplierName = supplierName;
    }

    public String getSupplierName() 
    {
        return supplierName;
    }
    public void setContactEmail(String contactEmail) 
    {
        this.contactEmail = contactEmail;
    }

    public String getContactEmail() 
    {
        return contactEmail;
    }
    public void setSupplierPhone(String supplierPhone) 
    {
        this.supplierPhone = supplierPhone;
    }

    public String getSupplierPhone() 
    {
        return supplierPhone;
    }
    public void setFinanceEmail(String financeEmail) 
    {
        this.financeEmail = financeEmail;
    }

    public String getFinanceEmail() 
    {
        return financeEmail;
    }
    public void setPaymentDays(String paymentDays) 
    {
        this.paymentDays = paymentDays;
    }

    public String getPaymentDays() 
    {
        return paymentDays;
    }
    public void setCreditLine(BigDecimal creditLine) 
    {
        this.creditLine = creditLine;
    }

    public BigDecimal getCreditLine() 
    {
        return creditLine;
    }
    public void setPerferedRouteStart(String perferedRouteStart) 
    {
        this.perferedRouteStart = perferedRouteStart;
    }

    public String getPerferedRouteStart() 
    {
        return perferedRouteStart;
    }
    public void setPerferedRouteEnd(String perferedRouteEnd) 
    {
        this.perferedRouteEnd = perferedRouteEnd;
    }

    public String getPerferedRouteEnd() 
    {
        return perferedRouteEnd;
    }

    public void setCooperationTime(Date cooperationTime)
    {
        this.cooperationTime = cooperationTime;
    }

    public Date getCooperationTime()
    {
        return cooperationTime;
    }

    public void setFixedPrice(BigDecimal fixedPrice) 
    {
        this.fixedPrice = fixedPrice;
    }

    public BigDecimal getFixedPrice() 
    {
        return fixedPrice;
    }

    public void setSupplierRating(String supplierRating) 
    {
        this.supplierRating = supplierRating;
    }

    public String getSupplierRating() 
    {
        return supplierRating;
    }

    public void setIsApi(Integer isApi) 
    {
        this.isApi = isApi;
    }

    public Integer getIsApi() 
    {
        return isApi;
    }

    public void setIsPass(Integer isPass)
    {
        this.isPass = isPass;
    }

    public Integer getIsPass()
    {
        return isPass;
    }

    public void setIsDeleted(Integer isDeleted)
    {
        this.isDeleted = isDeleted;
    }

    public Integer getIsDeleted()
    {
        return isDeleted;
    }

    public void setOperatorId(Long operatorId)
    {
        this.operatorId = operatorId;
    }

    public Long getOperatorId()
    {
        return operatorId;
    }

    public List<CgoSupplierServiceTypeInfo> getServiceTypes() 
    {
        return serviceTypes;
    }

    public void setServiceTypes(List<CgoSupplierServiceTypeInfo> serviceTypes) 
    {
        this.serviceTypes = serviceTypes;
    }

    public List<CgoSupplierAreaInfo> getServiceAreas() 
    {
        return serviceAreas;
    }

    public void setServiceAreas(List<CgoSupplierAreaInfo> serviceAreas) 
    {
        this.serviceAreas = serviceAreas;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("header", getHeader())
            .append("supplierName", getSupplierName())
            .append("contactEmail", getContactEmail())
            .append("supplierPhone", getSupplierPhone())
            .append("financeEmail", getFinanceEmail())
            .append("paymentDays", getPaymentDays())
            .append("creditLine", getCreditLine())
            .append("perferedRouteStart", getPerferedRouteStart())
            .append("perferedRouteEnd", getPerferedRouteEnd())
            .append("fixedPrice", getFixedPrice())
            .append("supplierRating", getSupplierRating())
            .append("isApi", getIsApi())
            .append("isPass", getIsPass())
            .append("isDeleted", getIsDeleted())
            .append("operatorId", getOperatorId())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
