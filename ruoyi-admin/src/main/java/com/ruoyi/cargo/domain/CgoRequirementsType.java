package com.ruoyi.cargo.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 订单额外需求类型对象 cgo_requirements_type
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoRequirementsType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 英文名称 */
    @Excel(name = "英文名称")
    private String requirementEnglish;

    /** 需求名称 */
    @Excel(name = "需求名称")
    private String requirementName;

    /** 需求解释 */
    @Excel(name = "需求解释")
    private String requirementExplain;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /** 是否删除0否1是 */
    private Integer isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setRequirementEnglish(String requirementEnglish) 
    {
        this.requirementEnglish = requirementEnglish;
    }

    public String getRequirementEnglish() 
    {
        return requirementEnglish;
    }
    public void setRequirementName(String requirementName) 
    {
        this.requirementName = requirementName;
    }

    public String getRequirementName() 
    {
        return requirementName;
    }
    public void setRequirementExplain(String requirementExplain) 
    {
        this.requirementExplain = requirementExplain;
    }

    public String getRequirementExplain() 
    {
        return requirementExplain;
    }
    public void setCreateTime(Date createTime) 
    {
        this.createTime = createTime;
    }

    public Date getCreateTime() 
    {
        return createTime;
    }
    public void setUpdateTime(Date updateTime) 
    {
        this.updateTime = updateTime;
    }

    public Date getUpdateTime() 
    {
        return updateTime;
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
            .append("requirementEnglish", getRequirementEnglish())
            .append("requirementName", getRequirementName())
            .append("requirementExplain", getRequirementExplain())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("isDeleted", getIsDeleted())
            .toString();
    }
}
