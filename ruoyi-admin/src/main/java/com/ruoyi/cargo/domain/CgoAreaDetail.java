package com.ruoyi.cargo.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 地区详情对象 cgo_area_detail
 * 
 * @author ruoyi
 * @date 2025-01-21
 */
@ApiModel("地区详情")
public class CgoAreaDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    @ApiModelProperty("自增主键")
    private Long id;

    /** 地域类型;1-省,2-市,3-区/县 */
    @Excel(name = "地域类型;1-省,2-市,3-区/县")
    @ApiModelProperty("地域类型;1-省,2-市,3-区/县")
    private String level;

    /** 地域代码 */
    @Excel(name = "地域代码")
    @ApiModelProperty("地域代码")
    private String code;

    /** 地域名称 */
    @Excel(name = "地域名称")
    @ApiModelProperty("地域名称")
    private String name;

    /** 上级地域代码;省级无上级地域代码 市的上级代码为所在省代码 县/区的上级代码为所在市代码 */
    @Excel(name = "上级地域代码")
    @ApiModelProperty("上级地域代码")
    private String parentCode;

    /** 邮编 */
    @Excel(name = "邮编")
    @ApiModelProperty("邮编")
    private String postalCode;

    /** 是否删除 */
    @ApiModelProperty("是否删除")
    private String isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setLevel(String level) 
    {
        this.level = level;
    }

    public String getLevel() 
    {
        return level;
    }

    public void setCode(String code) 
    {
        this.code = code;
    }

    public String getCode() 
    {
        return code;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setParentCode(String parentCode) 
    {
        this.parentCode = parentCode;
    }

    public String getParentCode() 
    {
        return parentCode;
    }

    public void setPostalCode(String postalCode) 
    {
        this.postalCode = postalCode;
    }

    public String getPostalCode() 
    {
        return postalCode;
    }

    public void setIsDeleted(String isDeleted) 
    {
        this.isDeleted = isDeleted;
    }

    public String getIsDeleted() 
    {
        return isDeleted;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("level", getLevel())
            .append("code", getCode())
            .append("name", getName())
            .append("parentCode", getParentCode())
            .append("postalCode", getPostalCode())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}

