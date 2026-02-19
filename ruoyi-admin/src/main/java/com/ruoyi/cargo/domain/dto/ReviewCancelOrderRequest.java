package com.ruoyi.cargo.domain.dto;

/**
 * 审核取消订单请求类
 */
public class ReviewCancelOrderRequest {
    private String truckOrderId;
    private boolean approved;
    private String reason;

    public String getTruckOrderId() { return truckOrderId; }
    public void setTruckOrderId(String truckOrderId) { this.truckOrderId = truckOrderId; }
    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
