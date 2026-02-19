package com.ruoyi.cargo.domain.dto;

import java.math.BigDecimal;

/**
 * 添加额外费用请求类
 */
public class AddTruckExtraFeeRequest {
    private String truckOrderId;
    private String feeType;
    private BigDecimal feeAmount;
    private String feeRemark;

    public String getTruckOrderId() { return truckOrderId; }
    public void setTruckOrderId(String truckOrderId) { this.truckOrderId = truckOrderId; }
    public String getFeeType() { return feeType; }
    public void setFeeType(String feeType) { this.feeType = feeType; }
    public BigDecimal getFeeAmount() { return feeAmount; }
    public void setFeeAmount(BigDecimal feeAmount) { this.feeAmount = feeAmount; }
    public String getFeeRemark() { return feeRemark; }
    public void setFeeRemark(String feeRemark) { this.feeRemark = feeRemark; }
}
