package com.ruoyi.user.domain.dto;

/**
 * 审核请求类
 */
public class AuditRequest {
    private Long isPass; // 1通过 0拒绝
    private String auditRemark; // 审核备注
    private CompanyInfo companyInfo; // 企业信息

    public Long getIsPass() {
        return isPass;
    }

    public void setIsPass(Long isPass) {
        this.isPass = isPass;
    }

    public String getAuditRemark() {
        return auditRemark;
    }

    public void setAuditRemark(String auditRemark) {
        this.auditRemark = auditRemark;
    }

    public CompanyInfo getCompanyInfo() {
        return companyInfo;
    }

    public void setCompanyInfo(CompanyInfo companyInfo) {
        this.companyInfo = companyInfo;
    }
}
