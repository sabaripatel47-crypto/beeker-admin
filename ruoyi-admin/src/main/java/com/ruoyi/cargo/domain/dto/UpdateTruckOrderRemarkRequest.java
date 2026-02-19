package com.ruoyi.cargo.domain.dto;

public class UpdateTruckOrderRemarkRequest {
    private String truckOrderId;
    private String remark;

    public String getTruckOrderId() { return truckOrderId; }
    public void setTruckOrderId(String truckOrderId) { this.truckOrderId = truckOrderId; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}
