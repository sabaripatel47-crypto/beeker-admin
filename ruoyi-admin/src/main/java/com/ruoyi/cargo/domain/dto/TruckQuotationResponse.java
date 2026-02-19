package com.ruoyi.cargo.domain.dto;

import java.math.BigDecimal;

/**
 * 集卡询价响应DTO
 * 
 * @author A1
 * @date 2025-01-24
 */
public class TruckQuotationResponse
{
    /** 询价ID */
    private String quotationId;

    /** 订单号（如果已下单） */
    private String orderId;

    /** 总价格 */
    private BigDecimal totalPrice;

    /** 路程费用 */
    private BigDecimal routePrice;

    /** 额外路程费用 */
    private BigDecimal extraPrice;

    /** 距离（公里） */
    private Double distance;

    /** 实际行驶距离（公里） */
    private Double actualDistance;

    /** 成本系数 */
    private BigDecimal costCoefficient;

    /** 起步价 */
    private BigDecimal startPrice;

    /** 利润系数 */
    private BigDecimal profitCoefficient;

    /** 路程系数 */
    private BigDecimal kmCoefficient;

    /** 提柜国家场站固定费用 */
    private BigDecimal pickPrice;

    /** 还柜国家场站固定费用 */
    private BigDecimal dropPrice;

    /** 固定费用 */
    private BigDecimal fixedFee;

    /** 订单状态 */
    private String orderStatus;

    /** 状态描述 */
    private String statusDescription;

    /** 是否成功 */
    private Boolean success;

    /** 错误信息 */
    private String errorMessage;

    // Getters and Setters
    public String getQuotationId() { return quotationId; }
    public void setQuotationId(String quotationId) { this.quotationId = quotationId; }
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
    public BigDecimal getRoutePrice() { return routePrice; }
    public void setRoutePrice(BigDecimal routePrice) { this.routePrice = routePrice; }
    public BigDecimal getExtraPrice() { return extraPrice; }
    public void setExtraPrice(BigDecimal extraPrice) { this.extraPrice = extraPrice; }
    public Double getDistance() { return distance; }
    public void setDistance(Double distance) { this.distance = distance; }
    public Double getActualDistance() { return actualDistance; }
    public void setActualDistance(Double actualDistance) { this.actualDistance = actualDistance; }
    public BigDecimal getCostCoefficient() { return costCoefficient; }
    public void setCostCoefficient(BigDecimal costCoefficient) { this.costCoefficient = costCoefficient; }
    public BigDecimal getStartPrice() { return startPrice; }
    public void setStartPrice(BigDecimal startPrice) { this.startPrice = startPrice; }
    public BigDecimal getProfitCoefficient() { return profitCoefficient; }
    public void setProfitCoefficient(BigDecimal profitCoefficient) { this.profitCoefficient = profitCoefficient; }
    public BigDecimal getKmCoefficient() { return kmCoefficient; }
    public void setKmCoefficient(BigDecimal kmCoefficient) { this.kmCoefficient = kmCoefficient; }
    public BigDecimal getPickPrice() { return pickPrice; }
    public void setPickPrice(BigDecimal pickPrice) { this.pickPrice = pickPrice; }
    public BigDecimal getDropPrice() { return dropPrice; }
    public void setDropPrice(BigDecimal dropPrice) { this.dropPrice = dropPrice; }
    public BigDecimal getFixedFee() { return fixedFee; }
    public void setFixedFee(BigDecimal fixedFee) { this.fixedFee = fixedFee; }
    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }
    public String getStatusDescription() { return statusDescription; }
    public void setStatusDescription(String statusDescription) { this.statusDescription = statusDescription; }
    public Boolean getSuccess() { return success; }
    public void setSuccess(Boolean success) { this.success = success; }
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
}
