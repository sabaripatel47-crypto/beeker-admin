package com.ruoyi.cargo.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 世界国家电话号码前缀对象 cgo_country_phone_prefix
 * 
 * @author ruoyi
 * @date 2025-01-28
 */
public class CgoCountryPhonePrefix extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Integer id;

    /** 国家地区代码 */
    @Excel(name = "国家地区代码")
    private String countryCode;

    /** 电话号码前缀含+号 */
    @Excel(name = "电话号码前缀含+号")
    private String phonePrefix;

    /** 纯数字前缀不含+号 */
    @Excel(name = "纯数字前缀不含+号")
    private String prefixNumeric;

    /** 国家地区中文名称 */
    @Excel(name = "国家地区中文名称")
    private String countryNameCn;

    /** 国家地区英文名称 */
    @Excel(name = "国家地区英文名称")
    private String countryNameEn;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /** 是否删除0否1是 */
    private Integer isDeleted;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setCountryCode(String countryCode) 
    {
        this.countryCode = countryCode;
    }

    public String getCountryCode() 
    {
        return countryCode;
    }
    public void setPhonePrefix(String phonePrefix) 
    {
        this.phonePrefix = phonePrefix;
    }

    public String getPhonePrefix() 
    {
        return phonePrefix;
    }
    public void setPrefixNumeric(String prefixNumeric) 
    {
        this.prefixNumeric = prefixNumeric;
    }

    public String getPrefixNumeric() 
    {
        return prefixNumeric;
    }
    public void setCountryNameCn(String countryNameCn) 
    {
        this.countryNameCn = countryNameCn;
    }

    public String getCountryNameCn() 
    {
        return countryNameCn;
    }
    public void setCountryNameEn(String countryNameEn) 
    {
        this.countryNameEn = countryNameEn;
    }

    public String getCountryNameEn() 
    {
        return countryNameEn;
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
            .append("countryCode", getCountryCode())
            .append("phonePrefix", getPhonePrefix())
            .append("prefixNumeric", getPrefixNumeric())
            .append("countryNameCn", getCountryNameCn())
            .append("countryNameEn", getCountryNameEn())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("isDeleted", getIsDeleted())
            .append("remark", getRemark())
            .toString();
    }
}

