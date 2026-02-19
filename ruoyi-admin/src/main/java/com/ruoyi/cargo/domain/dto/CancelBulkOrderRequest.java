package com.ruoyi.cargo.domain.dto;

/**
 * 取消散货订单请求DTO
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CancelBulkOrderRequest {
    
    /** 散货订单号 */
    private String bulkOrderId;
    
    /** 取消原因 */
    private String reason;
    
    public String getBulkOrderId() {
        return bulkOrderId;
    }
    
    public void setBulkOrderId(String bulkOrderId) {
        this.bulkOrderId = bulkOrderId;
    }
    
    public String getReason() {
        return reason;
    }
    
    public void setReason(String reason) {
        this.reason = reason;
    }
}
