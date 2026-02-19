package com.ruoyi.cargo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集卡订单操作记录对象 cgo_truck_order_record
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoTruckOrderRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 集卡订单号，关联集卡订单表 */
    @Excel(name = "集卡订单号")
    private String truckOrderId;

    /** 操作人id */
    @Excel(name = "操作人id")
    private Long operatorId;

    /** 操作人类型 */
    @Excel(name = "操作人类型")
    private String operatorType;

    /** 操作字段 */
    @Excel(name = "操作字段")
    private String operateType;

    /** 操作前状态 */
    @Excel(name = "操作前状态")
    private String beforeOperate;

    /** 操作后状态 */
    @Excel(name = "操作后状态")
    private String afterOperate;

    /** 操作备注 */
    @Excel(name = "操作备注")
    private String operatorRemark;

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

    public void setTruckOrderId(String truckOrderId) 
    {
        this.truckOrderId = truckOrderId;
    }

    public String getTruckOrderId() 
    {
        return truckOrderId;
    }

    public void setOperatorId(Long operatorId) 
    {
        this.operatorId = operatorId;
    }

    public Long getOperatorId() 
    {
        return operatorId;
    }

    public void setOperatorType(String operatorType) 
    {
        this.operatorType = operatorType;
    }

    public String getOperatorType() 
    {
        return operatorType;
    }

    public void setOperateType(String operateType) 
    {
        this.operateType = operateType;
    }

    public String getOperateType() 
    {
        return operateType;
    }

    public void setBeforeOperate(String beforeOperate) 
    {
        this.beforeOperate = beforeOperate;
    }

    public String getBeforeOperate() 
    {
        return beforeOperate;
    }

    public void setAfterOperate(String afterOperate) 
    {
        this.afterOperate = afterOperate;
    }

    public String getAfterOperate() 
    {
        return afterOperate;
    }

    public void setOperatorRemark(String operatorRemark) 
    {
        this.operatorRemark = operatorRemark;
    }

    public String getOperatorRemark() 
    {
        return operatorRemark;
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
            .append("truckOrderId", getTruckOrderId())
            .append("operatorId", getOperatorId())
            .append("operatorType", getOperatorType())
            .append("operateType", getOperateType())
            .append("beforeOperate", getBeforeOperate())
            .append("afterOperate", getAfterOperate())
            .append("operatorRemark", getOperatorRemark())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
