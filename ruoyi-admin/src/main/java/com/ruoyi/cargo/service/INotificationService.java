package com.ruoyi.cargo.service;

import com.ruoyi.user.domain.CgoCompanyInfo;
import com.ruoyi.user.domain.CgoCompanyUserInfo;

/**
 * 通知服务接口
 * 
 * @author A1
 * @date 2025-01-27
 */
public interface INotificationService 
{
    /**
     * 发送企业注册审核通知给管理员
     * 
     * @param companyInfo 企业信息
     * @param userInfo 用户信息
     */
    void sendCompanyRegistrationNotificationToAdmin(CgoCompanyInfo companyInfo, CgoCompanyUserInfo userInfo);

    /**
     * 发送审核结果通知给用户
     * 
     * @param userInfo 用户信息
     * @param companyInfo 企业信息
     * @param approved 是否通过审核
     * @param reason 审核未通过原因（可选）
     */
    void sendAuditResultNotificationToUser(CgoCompanyUserInfo userInfo, CgoCompanyInfo companyInfo, 
                                          boolean approved, String reason);

    /**
     * 发送企业审核通过通知给用户
     * 
     * @param userInfo 用户信息
     * @param companyInfo 企业信息
     */
    void sendCompanyApprovedNotificationToUser(CgoCompanyUserInfo userInfo, CgoCompanyInfo companyInfo);

    /**
     * 发送企业审核未通过通知给用户
     * 
     * @param userInfo 用户信息
     * @param companyInfo 企业信息
     * @param reason 未通过原因
     */
    void sendCompanyRejectedNotificationToUser(CgoCompanyUserInfo userInfo, CgoCompanyInfo companyInfo, String reason);

    /**
     * 发送用户审核结果通知
     * 
     * @param companyInfo 企业信息
     * @param userInfo 用户信息
     * @param isPass 是否通过 1通过 0拒绝
     */
    void sendAuditResultNotificationToUser(CgoCompanyInfo companyInfo, CgoCompanyUserInfo userInfo, 
                                          Long isPass);

    /**
     * 发送企业审核结果通知
     * 
     * @param companyInfo 企业信息
     * @param isPass 是否通过 1通过 0拒绝
     */
    void sendCompanyAuditResultNotification(CgoCompanyInfo companyInfo, Long isPass);

    /**
     * 发送新订单通知给管理员
     * 
     * @param orderId 订单号
     * @param customerName 客户姓名
     * @param customerCompany 客户企业
     */
    void sendNewOrderNotification(String orderId, String customerName, String customerCompany);

    /**
     * 发送订单状态变更通知给客户
     * 
     * @param customerEmail 客户邮箱
     * @param orderId 订单号
     * @param status 新状态
     * @param statusInfo 状态备注信息
     */
    void sendOrderStatusChangeNotification(String customerEmail, String orderId, String status, String statusInfo);

    /**
     * 发送订单取消申请通知给管理员
     * 
     * @param orderId 订单号
     * @param reason 取消原因
     */
    void sendOrderCancelRequestNotification(String orderId, String reason);

    /**
     * 发送散货新订单通知给管理员
     * 
     * @param bulkOrderId 散货订单号
     */
    void sendBulkNewOrderNotification(String bulkOrderId);

    /**
     * 发送散货订单状态变更邮件通知给客户
     * 
     * @param bulkOrderInfo 散货订单信息
     * @param status 新状态
     * @param statusInfo 状态备注信息
     */
    void sendBulkOrderStatusChangeEmail(com.ruoyi.cargo.domain.CgoBulkOrderInfo bulkOrderInfo, String status, String statusInfo);

    /**
     * 发送订单额外费用变更 HTML 邮件（集卡/散货通用）
     *
     * @param customerEmail 客户邮箱
     * @param orderType 订单类型（集卡/散货）
     * @param operatorType 操作类型（添加/删除）
     * @param orderId 订单号
     * @param feeType 费用类型
     * @param feeAmount 费用金额（字符串）
     */
    void sendExtraFeeEmail(String customerEmail,
                           String orderType,
                           String operatorType,
                           String orderId,
                           String feeType,
                           String feeAmount);
}
