package com.ruoyi.cargo.domain.dto;

/**
 * 更新订单状态请求类
 */
public class UpdateTruckOrderStatusRequest {
    private String truckOrderId;
    private String status;
    private String statusInfo;

    public String getTruckOrderId() { return truckOrderId; }
    public void setTruckOrderId(String truckOrderId) { this.truckOrderId = truckOrderId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getStatusInfo() { return statusInfo; }
    public void setStatusInfo(String statusInfo) { this.statusInfo = statusInfo; }
}
