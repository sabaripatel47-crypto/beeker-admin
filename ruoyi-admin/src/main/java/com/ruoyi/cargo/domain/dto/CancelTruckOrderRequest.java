package com.ruoyi.cargo.domain.dto;

/**
 * 取消订单请求类
 */
public class CancelTruckOrderRequest {
    private String truckOrderId;
    private String reason;

    public String getTruckOrderId() { return truckOrderId; }
    public void setTruckOrderId(String truckOrderId) { this.truckOrderId = truckOrderId; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
