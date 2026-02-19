package com.ruoyi.user.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 企业客户信息对象 cgo_company_info
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoCompanyInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 抬头 */
    @Excel(name = "抬头")
    private String header;

    /** 公司名称 */
    @Excel(name = "公司名称")
    private String companyName;

    /** 公司主要联系邮箱 */
    @Excel(name = "公司主要联系邮箱")
    private String contactEmail;

    /** 公司联系电话 */
    @Excel(name = "公司联系电话")
    private String companyPhoneNumber;

    /** 财务部门专用邮箱 */
    @Excel(name = "财务部门专用邮箱")
    private String financeEmail;

    /** 公司所在地区 */
    @Excel(name = "公司所在地区")
    private String companyLocation;

    /** 地区详细信息 */
    @Excel(name = "地区详细信息")
    private String locationDetail;

    /** 所属行业，对应行业类型编码 */
    @Excel(name = "所属行业")
    private String industryType;

    /** 如果选择其他行业，备注信息 */
    @Excel(name = "如果选择其他行业，备注信息")
    private String industryTypeInfo;

    /** 客户付款账期 */
    @Excel(name = "客户付款账期")
    private String paymentDays;

    /** 客户信用额度上限 */
    @Excel(name = "客户信用额度上限")
    private BigDecimal creditLine;

    /** 当前已使用的信用额度 */
    @Excel(name = "当前已使用的信用额度")
    private BigDecimal utilizedCreditLine;

    /** 剩余信用额度 */
    @Excel(name = "剩余信用额度")
    private BigDecimal remainingCreditLine;

    /** 客户专属价格 */
    @Excel(name = "客户专属价格")
    private BigDecimal fixedPrice;

    /** 客户等级评定 */
    @Excel(name = "客户等级评定")
    private String clientRating;

    /** 是否支持api对接0否1是 */
    @Excel(name = "是否支持api对接")
    private Long isApi;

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

    public void setHeader(String header) 
    {
        this.header = header;
    }

    public String getHeader() 
    {
        return header;
    }
    public void setCompanyName(String companyName) 
    {
        this.companyName = companyName;
    }

    public String getCompanyName() 
    {
        return companyName;
    }
    public void setContactEmail(String contactEmail) 
    {
        this.contactEmail = contactEmail;
    }

    public String getContactEmail() 
    {
        return contactEmail;
    }
    public void setCompanyPhoneNumber(String companyPhoneNumber) 
    {
        this.companyPhoneNumber = companyPhoneNumber;
    }

    public String getCompanyPhoneNumber() 
    {
        return companyPhoneNumber;
    }
    public void setFinanceEmail(String financeEmail) 
    {
        this.financeEmail = financeEmail;
    }

    public String getFinanceEmail() 
    {
        return financeEmail;
    }
    public void setCompanyLocation(String companyLocation) 
    {
        this.companyLocation = companyLocation;
    }

    public String getCompanyLocation() 
    {
        return companyLocation;
    }
    public void setLocationDetail(String locationDetail) 
    {
        this.locationDetail = locationDetail;
    }

    public String getLocationDetail() 
    {
        return locationDetail;
    }
    public void setIndustryType(String industryType) 
    {
        this.industryType = industryType;
    }

    public String getIndustryType() 
    {
        return industryType;
    }
    public void setIndustryTypeInfo(String industryTypeInfo)
    {
        this.industryTypeInfo = industryTypeInfo;
    }

    public String getIndustryTypeInfo()
    {
        return industryTypeInfo;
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
    public void setUtilizedCreditLine(BigDecimal utilizedCreditLine) 
    {
        this.utilizedCreditLine = utilizedCreditLine;
    }

    public BigDecimal getUtilizedCreditLine() 
    {
        return utilizedCreditLine;
    }
    public void setRemainingCreditLine(BigDecimal remainingCreditLine) 
    {
        this.remainingCreditLine = remainingCreditLine;
    }

    public BigDecimal getRemainingCreditLine() 
    {
        return remainingCreditLine;
    }
    public void setFixedPrice(BigDecimal fixedPrice) 
    {
        this.fixedPrice = fixedPrice;
    }

    public BigDecimal getFixedPrice() 
    {
        return fixedPrice;
    }
    public void setClientRating(String clientRating) 
    {
        this.clientRating = clientRating;
    }

    public String getClientRating() 
    {
        return clientRating;
    }
    public void setIsApi(Long isApi) 
    {
        this.isApi = isApi;
    }

    public Long getIsApi() 
    {
        return isApi;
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
            .append("header", getHeader())
            .append("companyName", getCompanyName())
            .append("contactEmail", getContactEmail())
            .append("companyPhoneNumber", getCompanyPhoneNumber())
            .append("financeEmail", getFinanceEmail())
            .append("companyLocation", getCompanyLocation())
            .append("locationDetail", getLocationDetail())
            .append("industryType", getIndustryType())
            .append("industryTypeInfo", getIndustryTypeInfo())
            .append("paymentDays", getPaymentDays())
            .append("creditLine", getCreditLine())
            .append("utilizedCreditLine", getUtilizedCreditLine())
            .append("remainingCreditLine", getRemainingCreditLine())
            .append("fixedPrice", getFixedPrice())
            .append("clientRating", getClientRating())
            .append("isApi", getIsApi())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
