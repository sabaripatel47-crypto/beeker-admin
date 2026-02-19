package com.ruoyi.cargo.domain.dto;

/**
 * 记录订单操作请求对象
 */
public class RecordOperationRequest {
    private String truckOrderId;
    private Long operatorId;
    private String operatorType;
    private String operateType;
    private String beforeOperate;
    private String afterOperate;
    private String operatorRemark;

    // Getters and Setters
    public String getTruckOrderId() { return truckOrderId; }
    public void setTruckOrderId(String truckOrderId) { this.truckOrderId = truckOrderId; }

    public Long getOperatorId() { return operatorId; }
    public void setOperatorId(Long operatorId) { this.operatorId = operatorId; }

    public String getOperatorType() { return operatorType; }
    public void setOperatorType(String operatorType) { this.operatorType = operatorType; }

    public String getOperateType() { return operateType; }
    public void setOperateType(String operateType) { this.operateType = operateType; }

    public String getBeforeOperate() { return beforeOperate; }
    public void setBeforeOperate(String beforeOperate) { this.beforeOperate = beforeOperate; }

    public String getAfterOperate() { return afterOperate; }
    public void setAfterOperate(String afterOperate) { this.afterOperate = afterOperate; }

    public String getOperatorRemark() { return operatorRemark; }
    public void setOperatorRemark(String operatorRemark) { this.operatorRemark = operatorRemark; }
}
