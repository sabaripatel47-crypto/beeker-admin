package com.ruoyi.cargo.domain.dto;

/**
 * 审核取消散货订单请求DTO
 * 
 * @author A1
 * @date 2025-01-24
 */
public class ReviewCancelBulkOrderRequest {
    
    /** 散货订单号 */
    private String bulkOrderId;
    
    /** 是否通过审核 */
    private boolean approved;
    
    /** 审核原因 */
    private String reason;
    
    public String getBulkOrderId() {
        return bulkOrderId;
    }
    
    public void setBulkOrderId(String bulkOrderId) {
        this.bulkOrderId = bulkOrderId;
    }
    
    public boolean isApproved() {
        return approved;
    }
    
    public void setApproved(boolean approved) {
        this.approved = approved;
    }
    
    public String getReason() {
        return reason;
    }
    
    public void setReason(String reason) {
        this.reason = reason;
    }
}
