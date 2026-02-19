package com.ruoyi.cargo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

/**
 * 项目订单信息对象 cgo_project_order_info
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoProjectOrderInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 客户id */
    @Excel(name = "客户id")
    private Long customerId;

    /** 项目订单号 */
    @Excel(name = "项目订单号")
    private String projectOrderNo;

    /** 客户姓名 */
    @Excel(name = "客户姓名")
    private String customerName;

    /** 客户邮箱 */
    @Excel(name = "客户邮箱")
    private String customerEmail;

    /** 客户所属企业 */
    @Excel(name = "客户所属企业")
    private String customerCompany;

    /** 项目类型集卡/散货 */
    @Excel(name = "项目类型", readConverterExp = "集卡=集卡,散货=散货")
    private String projectType;

    /** 始发地 */
    @Excel(name = "始发地")
    private String projectStartPlace;

    /** 目的地 */
    @Excel(name = "目的地")
    private String projectEndPlace;

    /** 还空地 */
    @Excel(name = "还空地")
    private String projectReturnPlace;

    /** 运输类型港-仓/仓-港 */
    @Excel(name = "运输类型", readConverterExp = "港-仓=港-仓,仓-港=仓-港")
    private String transportType;

    /** 预计项目开始时间 */
    @Excel(name = "预计项目开始时间")
    private String startTime;

    /** 集装箱数量 */
    @Excel(name = "集装箱数量")
    private Integer containerCount;

    /** 项目周期年/月/日 */
    @Excel(name = "项目周期", readConverterExp = "年=年,月=月,日=日")
    private String transportCycle;

    /** 集装箱类型 */
    @Excel(name = "集装箱类型")
    private String containerType;

    /** 货物总重量 */
    @Excel(name = "货物总重量")
    private Double cargoWeight;

    /** 托盘类型 */
    @Excel(name = "托盘类型")
    private String palletType;

    /** 托盘数量 */
    @Excel(name = "托盘数量")
    private Integer palletCount;

    /** 报价截至日期 */
    @Excel(name = "报价截至日期")
    private String quotationDeadline;

    /** 项目附件文件名 */
    @Excel(name = "项目附件文件名")
    private String fileName;

    /** 项目附件文件路径 */
    @Excel(name = "项目附件文件路径")
    private String projectAttachment;

    /** 项目附件文件大小 */
    @Excel(name = "项目附件文件大小")
    private Double fileSize;

    /** 项目附件文件格式 */
    @Excel(name = "项目附件文件格式")
    private String fileFormat;

    /** 项目附件文件备注 */
    @Excel(name = "项目附件文件备注")
    private String fileRemark;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 是否删除0否1是 */
    private Long isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setCustomerId(Long customerId) 
    {
        this.customerId = customerId;
    }

    public Long getCustomerId() 
    {
        return customerId;
    }

    public void setProjectOrderNo(String projectOrderNo) 
    {
        this.projectOrderNo = projectOrderNo;
    }

    public String getProjectOrderNo() 
    {
        return projectOrderNo;
    }
    public void setCustomerName(String customerName)
    {
        this.customerName = customerName;
    }

    public String getCustomerName()
    {
        return customerName;
    }

    public void setCustomerEmail(String customerEmail)
    {
        this.customerEmail = customerEmail;
    }

    public String getCustomerEmail()
    {
        return customerEmail;
    }

    public void setCustomerCompany(String customerCompany)
    {
        this.customerCompany = customerCompany;
    }

    public String getCustomerCompany()
    {
        return customerCompany;
    }

    public void setProjectType(String projectType) 
    {
        this.projectType = projectType;
    }

    public String getProjectType() 
    {
        return projectType;
    }

    public void setProjectStartPlace(String projectStartPlace) 
    {
        this.projectStartPlace = projectStartPlace;
    }

    public String getProjectStartPlace() 
    {
        return projectStartPlace;
    }

    public void setProjectEndPlace(String projectEndPlace) 
    {
        this.projectEndPlace = projectEndPlace;
    }

    public String getProjectEndPlace() 
    {
        return projectEndPlace;
    }

    public void setProjectReturnPlace(String projectReturnPlace) 
    {
        this.projectReturnPlace = projectReturnPlace;
    }

    public String getProjectReturnPlace() 
    {
        return projectReturnPlace;
    }

    public void setTransportType(String transportType) 
    {
        this.transportType = transportType;
    }

    public String getTransportType() 
    {
        return transportType;
    }

    public void setStartTime(String startTime)
    {
        this.startTime = startTime;
    }

    public String getStartTime()
    {
        return startTime;
    }

    public void setContainerCount(Integer containerCount) 
    {
        this.containerCount = containerCount;
    }

    public Integer getContainerCount() 
    {
        return containerCount;
    }

    public void setTransportCycle(String transportCycle) 
    {
        this.transportCycle = transportCycle;
    }

    public String getTransportCycle() 
    {
        return transportCycle;
    }

    public void setContainerType(String containerType) 
    {
        this.containerType = containerType;
    }

    public String getContainerType() 
    {
        return containerType;
    }

    public void setCargoWeight(Double cargoWeight) 
    {
        this.cargoWeight = cargoWeight;
    }

    public Double getCargoWeight() 
    {
        return cargoWeight;
    }

    public void setPalletType(String palletType) 
    {
        this.palletType = palletType;
    }

    public String getPalletType() 
    {
        return palletType;
    }

    public void setPalletCount(Integer palletCount) 
    {
        this.palletCount = palletCount;
    }

    public Integer getPalletCount() 
    {
        return palletCount;
    }

    public void setQuotationDeadline(String quotationDeadline)
    {
        this.quotationDeadline = quotationDeadline;
    }

    public String getQuotationDeadline()
    {
        return quotationDeadline;
    }

    public void setFileName(String fileName) 
    {
        this.fileName = fileName;
    }

    public String getFileName() 
    {
        return fileName;
    }

    public void setProjectAttachment(String projectAttachment) 
    {
        this.projectAttachment = projectAttachment;
    }

    public String getProjectAttachment() 
    {
        return projectAttachment;
    }

    public void setFileSize(Double fileSize) 
    {
        this.fileSize = fileSize;
    }

    public Double getFileSize() 
    {
        return fileSize;
    }

    public void setFileFormat(String fileFormat) 
    {
        this.fileFormat = fileFormat;
    }

    public String getFileFormat() 
    {
        return fileFormat;
    }

    public void setFileRemark(String fileRemark) 
    {
        this.fileRemark = fileRemark;
    }

    public String getFileRemark() 
    {
        return fileRemark;
    }

    public void setCreator(String creator) 
    {
        this.creator = creator;
    }

    public String getCreator() 
    {
        return creator;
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
            .append("customerId", getCustomerId())
            .append("projectOrderNo", getProjectOrderNo())
            .append("customerName", getCustomerName())
            .append("customerEmail", getCustomerEmail())
            .append("customerCompany", getCustomerCompany())
            .append("projectType", getProjectType())
            .append("projectStartPlace", getProjectStartPlace())
            .append("projectEndPlace", getProjectEndPlace())
            .append("projectReturnPlace", getProjectReturnPlace())
            .append("transportType", getTransportType())
            .append("startTime", getStartTime())
            .append("containerCount", getContainerCount())
            .append("transportCycle", getTransportCycle())
            .append("containerType", getContainerType())
            .append("cargoWeight", getCargoWeight())
            .append("palletType", getPalletType())
            .append("palletCount", getPalletCount())
            .append("quotationDeadline", getQuotationDeadline())
            .append("fileName", getFileName())
            .append("projectAttachment", getProjectAttachment())
            .append("fileSize", getFileSize())
            .append("fileFormat", getFileFormat())
            .append("fileRemark", getFileRemark())
            .append("creator", getCreator())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
