package com.ruoyi.cargo.domain.dto;

import java.math.BigDecimal;

public class AddBulkExtraFeeRequest {
    private String bulkOrderId;
    private String feeType;
    private BigDecimal feeAmount;
    private String feeRemark;

    public String getBulkOrderId() { return bulkOrderId; }
    public void setBulkOrderId(String bulkOrderId) { this.bulkOrderId = bulkOrderId; }
    public String getFeeType() { return feeType; }
    public void setFeeType(String feeType) { this.feeType = feeType; }
    public BigDecimal getFeeAmount() { return feeAmount; }
    public void setFeeAmount(BigDecimal feeAmount) { this.feeAmount = feeAmount; }
    public String getFeeRemark() { return feeRemark; }
    public void setFeeRemark(String feeRemark) { this.feeRemark = feeRemark; }
}
