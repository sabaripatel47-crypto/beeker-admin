package com.ruoyi.cargo.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 散货adr包装类型对象 cgo_bulk_adr_package_type
 * 
 * @author A1
 * @date 2025-01-27
 */
public class CgoBulkAdrPackageType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 包装类型英文 */
    @Excel(name = "包装类型英文")
    private String packageTypeEnglish;

    /** 包装类型中文 */
    @Excel(name = "包装类型中文")
    private String packageTypeChinese;

    /** 包装类型说明 */
    @Excel(name = "包装类型说明")
    private String packageTypeInfo;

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
    public void setPackageTypeEnglish(String packageTypeEnglish) 
    {
        this.packageTypeEnglish = packageTypeEnglish;
    }

    public String getPackageTypeEnglish() 
    {
        return packageTypeEnglish;
    }
    public void setPackageTypeChinese(String packageTypeChinese) 
    {
        this.packageTypeChinese = packageTypeChinese;
    }

    public String getPackageTypeChinese() 
    {
        return packageTypeChinese;
    }
    public void setPackageTypeInfo(String packageTypeInfo) 
    {
        this.packageTypeInfo = packageTypeInfo;
    }

    public String getPackageTypeInfo() 
    {
        return packageTypeInfo;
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
            .append("packageTypeEnglish", getPackageTypeEnglish())
            .append("packageTypeChinese", getPackageTypeChinese())
            .append("packageTypeInfo", getPackageTypeInfo())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("isDeleted", getIsDeleted())
            .toString();
    }
}
