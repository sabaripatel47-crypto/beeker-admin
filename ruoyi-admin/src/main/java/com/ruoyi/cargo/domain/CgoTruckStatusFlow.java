package com.ruoyi.cargo.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集卡订单状态流转对象 cgo_truck_status_flow
 *
 * @author
 * @date 2025-11-11
 */
public class CgoTruckStatusFlow extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Integer id;

    /** 现在状态 */
    @Excel(name = "现在状态")
    private String currentStatus;

    /** 允许的下一个状态 */
    @Excel(name = "允许的下一个状态")
    private String nextStatus;

    /** 允许操作人类型admin/finance/company */
    @Excel(name = "允许操作人类型")
    private String allowRoleKey;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /** 是否删除 */
    private Integer isDeleted;

    public Integer getId()
    {
        return id;
    }

    public void setId(Integer id)
    {
        this.id = id;
    }

    public String getCurrentStatus()
    {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus)
    {
        this.currentStatus = currentStatus;
    }

    public String getNextStatus()
    {
        return nextStatus;
    }

    public void setNextStatus(String nextStatus)
    {
        this.nextStatus = nextStatus;
    }

    public String getAllowRoleKey()
    {
        return allowRoleKey;
    }

    public void setAllowRoleKey(String allowRoleKey)
    {
        this.allowRoleKey = allowRoleKey;
    }

    public Date getCreateTime()
    {
        return createTime;
    }

    public void setCreateTime(Date createTime)
    {
        this.createTime = createTime;
    }

    public Date getUpdateTime()
    {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime)
    {
        this.updateTime = updateTime;
    }

    public Integer getIsDeleted()
    {
        return isDeleted;
    }

    public void setIsDeleted(Integer isDeleted)
    {
        this.isDeleted = isDeleted;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("currentStatus", getCurrentStatus())
            .append("nextStatus", getNextStatus())
            .append("allowRoleKey", getAllowRoleKey())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("isDeleted", getIsDeleted())
            .append("remark", getRemark())
            .toString();
    }
}

