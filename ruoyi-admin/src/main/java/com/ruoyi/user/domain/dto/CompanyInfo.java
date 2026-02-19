package com.ruoyi.user.domain.dto;

/**
 * 企业信息类
 */
public class CompanyInfo {
    private String paymentDays; // 客户付款账期
    private java.math.BigDecimal creditLine; // 客户信用额度上限
    private java.math.BigDecimal utilizedCredit; // 已使用的信用额度
    private java.math.BigDecimal remainingCreditLine; // 剩余信用额度
    private java.math.BigDecimal fixedPrice; // 专属价格
    private String clientRating; // 等级评定
    private Long isApi; // 是否支持api对接

    public String getPaymentDays() {
        return paymentDays;
    }

    public void setPaymentDays(String paymentDays) {
        this.paymentDays = paymentDays;
    }

    public java.math.BigDecimal getCreditLine() {
        return creditLine;
    }

    public void setCreditLine(java.math.BigDecimal creditLine) {
        this.creditLine = creditLine;
    }

    public java.math.BigDecimal getUtilizedCredit() {
        return utilizedCredit;
    }

    public void setUtilizedCredit(java.math.BigDecimal utilizedCredit) {
        this.utilizedCredit = utilizedCredit;
    }

    public java.math.BigDecimal getRemainingCreditLine() {
        return remainingCreditLine;
    }

    public void setRemainingCreditLine(java.math.BigDecimal remainingCreditLine) {
        this.remainingCreditLine = remainingCreditLine;
    }

    public java.math.BigDecimal getFixedPrice() {
        return fixedPrice;
    }

    public void setFixedPrice(java.math.BigDecimal fixedPrice) {
        this.fixedPrice = fixedPrice;
    }

    public String getClientRating() {
        return clientRating;
    }

    public void setClientRating(String clientRating) {
        this.clientRating = clientRating;
    }

    public Long getIsApi() {
        return isApi;
    }

    public void setIsApi(Long isApi) {
        this.isApi = isApi;
    }
}
