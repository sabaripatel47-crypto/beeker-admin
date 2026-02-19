package com.ruoyi.cargo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 订单相关文件对象 cgo_file
 * 
 * @author ruoyi
 * @date 2025-11-07
 */
public class CgoFile extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 关联订单id */
    @Excel(name = "关联订单id")
    private String orderId;

    /** 文件类型cmr,release,redelivery,other */
    @Excel(name = "文件类型", readConverterExp = "cmr=CMR,release=放行单,redelivery=回单,other=其他")
    private String fileType;

    /** 文件名 */
    @Excel(name = "文件名")
    private String fileName;

    /** cos存储key */
    @Excel(name = "cos存储key")
    private String fileKey;

    /** 文件大小 */
    @Excel(name = "文件大小")
    private Long fileSize;

    /** 文件格式 */
    @Excel(name = "文件格式")
    private String fileFormat;

    /** 文件备注 */
    @Excel(name = "文件备注")
    private String fileRemark;

    /** 文件添加人id */
    @Excel(name = "文件添加人id")
    private String operatorId;

    /** 是否删除0否1是 */
    @Excel(name = "是否删除", readConverterExp = "0=否,1=是")
    private Integer isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setOrderId(String orderId) 
    {
        this.orderId = orderId;
    }

    public String getOrderId() 
    {
        return orderId;
    }
    public void setFileType(String fileType) 
    {
        this.fileType = fileType;
    }

    public String getFileType() 
    {
        return fileType;
    }
    public void setFileName(String fileName) 
    {
        this.fileName = fileName;
    }

    public String getFileName() 
    {
        return fileName;
    }
    public void setFileKey(String fileKey) 
    {
        this.fileKey = fileKey;
    }

    public String getFileKey() 
    {
        return fileKey;
    }
    public void setFileSize(Long fileSize) 
    {
        this.fileSize = fileSize;
    }

    public Long getFileSize() 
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
    public void setOperatorId(String operatorId) 
    {
        this.operatorId = operatorId;
    }

    public String getOperatorId() 
    {
        return operatorId;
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
            .append("orderId", getOrderId())
            .append("fileType", getFileType())
            .append("fileName", getFileName())
            .append("fileKey", getFileKey())
            .append("fileSize", getFileSize())
            .append("fileFormat", getFileFormat())
            .append("fileRemark", getFileRemark())
            .append("operatorId", getOperatorId())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("isDeleted", getIsDeleted())
            .toString();
    }
}

