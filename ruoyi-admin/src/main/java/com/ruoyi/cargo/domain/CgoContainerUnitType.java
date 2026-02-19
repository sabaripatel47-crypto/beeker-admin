package com.ruoyi.cargo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 装运单元类型对象 cgo_container_unit_type
 * 
 * @author A1
 * @date 2025-09-18
 */
public class CgoContainerUnitType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 单位编码 */
    @Excel(name = "单位编码")
    private String containerCode;

    /** 单位名称 */
    @Excel(name = "单位名称")
    private String containerName;

    /** 是否删除，0：否，1是 */
    private Long isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setContainerCode(String containerCode) 
    {
        this.containerCode = containerCode;
    }

    public String getContainerCode() 
    {
        return containerCode;
    }

    public void setContainerName(String containerName) 
    {
        this.containerName = containerName;
    }

    public String getContainerName() 
    {
        return containerName;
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
            .append("containerCode", getContainerCode())
            .append("containerName", getContainerName())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("isDeleted", getIsDeleted())
            .toString();
    }
}
