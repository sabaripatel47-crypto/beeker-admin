package com.ruoyi.cargo.service.impl;

import com.ruoyi.user.domain.CgoCompanyInfo;
import com.ruoyi.user.domain.CgoCompanyUserInfo;
import com.ruoyi.cargo.service.INotificationService;
import com.ruoyi.cargo.service.ISysNotifyService;
import com.ruoyi.system.service.ISysNoticeService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.mail.MailSenderAdapter;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.StreamUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;

/**
 * 通知服务实现类
 * 
 * @author A1
 * @date 2025-01-27
 */
@Service
public class NotificationServiceImpl implements INotificationService 
{
    private static final Logger log = LoggerFactory.getLogger(NotificationServiceImpl.class);

    @Autowired
    private MailSenderAdapter mailSenderAdapter;

    @Autowired
    private ISysNoticeService noticeService;

    @Autowired
    private ISysNotifyService sysNotifyService;

//    @Value("${spring.mail.username}")
//    private String fromEmail;

    /**
     * 发送企业注册审核通知给管理员
     * 
     * @param companyInfo 企业信息
     * @param userInfo 用户信息
     */
    @Override
    public void sendCompanyRegistrationNotificationToAdmin(CgoCompanyInfo companyInfo, CgoCompanyUserInfo userInfo)
    {
        try {
            // 构建通知内容
            StringBuilder content = new StringBuilder();
            content.append("有新的企业用户注册申请，请及时审核：\n\n");
            content.append("企业信息：\n");
            content.append("公司名称：\t").append(companyInfo.getCompanyName()).append("\n");
            content.append("抬头：    \t").append(companyInfo.getHeader()).append("\n");
            content.append("联系邮箱：\t").append(companyInfo.getContactEmail()).append("\n");
            content.append("联系电话：\t").append(companyInfo.getCompanyPhoneNumber()).append("\n");
            content.append("公司地址：\t").append(companyInfo.getCompanyLocation()).append(" ").append(companyInfo.getLocationDetail()).append("\n");
            // 获取行业类型名称
            String industryTypeName = companyInfo.getIndustryType();
            content.append("所属行业：\t").append(industryTypeName).append("\n");
            if (companyInfo.getIndustryTypeInfo() != null) {
                content.append("行业备注：\t").append(companyInfo.getIndustryTypeInfo()).append("\n");
            }

            content.append("\n用户信息：\n");
            content.append("用户姓名：\t").append(userInfo.getName()).append("\n");
            content.append("用户名：  \t").append(userInfo.getUserName()).append("\n");
            content.append("个人邮箱：\t").append(userInfo.getEmail()).append("\n");
            content.append("联系电话：\t").append(userInfo.getPhone()).append("\n");
            content.append("部门：    \t").append(userInfo.getApartment()).append("\n");
            content.append("职位：    \t").append(userInfo.getPosition()).append("\n");
//            content.append("注册时间：\t").append((new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss").format(userInfo.getCreateTime())).append("\n");
            content.append("注册时间：\t").append(new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss").format(userInfo.getCreateTime())).append("\n");
            
            // 使用新的通知服务发送给所有管理员
            String title = "新企业用户注册申请：" + companyInfo.getCompanyName();
            sysNotifyService.sendNotifyToAdmins(title, content.toString(), "system");
            
            log.info("企业注册通知已通过新通知服务发送给管理员");
        } catch (Exception e) {
            log.error("发送企业注册通知失败", e);
        }
    }

    /**
     * 发送审核结果通知给用户
     * 
     * @param userInfo 用户信息
     * @param companyInfo 企业信息
     * @param approved 是否通过审核
     * @param reason 审核未通过原因（可选）
     */
    @Override
    public void sendAuditResultNotificationToUser(CgoCompanyUserInfo userInfo, CgoCompanyInfo companyInfo, 
                                                 boolean approved, String reason)
    {
        if (approved) {
            sendCompanyApprovedNotificationToUser(userInfo, companyInfo);
        } else {
            sendCompanyRejectedNotificationToUser(userInfo, companyInfo, reason);
        }
    }

    /**
     * 发送企业审核通过通知给用户
     * 
     * @param userInfo 用户信息
     * @param companyInfo 企业信息
     */
    @Override
    public void sendCompanyApprovedNotificationToUser(CgoCompanyUserInfo userInfo, CgoCompanyInfo companyInfo)
    {
        try {
            String subject = "企业注册审核通过通知 - " + companyInfo.getCompanyName();

            Map<String, String> vars = new HashMap<>();
            vars.put("name", defaultString(userInfo.getName()));
            vars.put("companyName", defaultString(companyInfo.getCompanyName()));
            vars.put("companyLocation", defaultString(companyInfo.getCompanyLocation()));
            vars.put("companyEmail", defaultString(companyInfo.getContactEmail()));
            vars.put("email", defaultString(userInfo.getEmail()));
            vars.put("apartment", defaultString(userInfo.getApartment()));
            vars.put("position", defaultString(userInfo.getPosition()));

            String html = buildHtmlFromTemplate("html/checkAgree.html", vars);
            mailSenderAdapter.sendHtmlMail(userInfo.getEmail(), subject, html);
            
            log.info("企业审核通过通知邮件已发送给用户: {}", userInfo.getEmail());
        } catch (Exception e) {
            log.error("发送企业审核通过通知邮件失败", e);
        }
    }

    /**
     * 发送企业审核未通过通知给用户
     * 
     * @param userInfo 用户信息
     * @param companyInfo 企业信息
     * @param reason 未通过原因
     */
    @Override
    public void sendCompanyRejectedNotificationToUser(CgoCompanyUserInfo userInfo, CgoCompanyInfo companyInfo, String reason)
    {
        try {
            String subject = "企业用户注册审核未通过通知 - " + companyInfo.getCompanyName();
            
            Map<String, String> vars = new HashMap<>();
            vars.put("name", defaultString(userInfo.getName()));
            vars.put("reason", defaultString(reason));
            vars.put("companyName", defaultString(companyInfo.getCompanyName()));
            vars.put("companyLocation", defaultString(companyInfo.getCompanyLocation()));
            vars.put("companyEmail", defaultString(companyInfo.getContactEmail()));
            vars.put("email", defaultString(userInfo.getEmail()));
            vars.put("apartment", defaultString(userInfo.getApartment()));
            vars.put("position", defaultString(userInfo.getPosition()));

            String html = buildHtmlFromTemplate("html/checkReject.html", vars);
            mailSenderAdapter.sendHtmlMail(userInfo.getEmail(), subject, html);
            
            log.info("企业审核未通过通知邮件已发送给用户: {}", userInfo.getEmail());
        } catch (Exception e) {
            log.error("发送企业审核未通过通知邮件失败", e);
        }
    }

    /**
     * 发送用户审核结果通知
     * 
     * @param companyInfo 企业信息
     * @param userInfo 用户信息
     * @param isPass 是否通过 1通过 0拒绝
     */
    @Override
    public void sendAuditResultNotificationToUser(CgoCompanyInfo companyInfo, CgoCompanyUserInfo userInfo, 
                                                 Long isPass)
    {
        try {
            String subject;
            String html;
            
            if (isPass == 1L) {
                subject = "用户注册审核通过通知 - " + companyInfo.getCompanyName();

                Map<String, String> vars = new HashMap<>();
                vars.put("name", defaultString(userInfo.getName()));
                vars.put("companyName", defaultString(companyInfo.getCompanyName()));
                vars.put("companyLocation", defaultString(companyInfo.getCompanyLocation()));
                vars.put("companyEmail", defaultString(companyInfo.getContactEmail()));
                vars.put("email", defaultString(userInfo.getEmail()));
                vars.put("apartment", defaultString(userInfo.getApartment()));
                vars.put("position", defaultString(userInfo.getPosition()));
                vars.put("待更改", "现在您可以使用上述信息登录系统。如有任何问题，请联系客服。");

                html = buildHtmlFromTemplate("html/checkAgree.html", vars);
            } else {
                subject = "用户注册审核未通过通知 - " + companyInfo.getCompanyName();

                Map<String, String> vars = new HashMap<>();
                vars.put("name", defaultString(userInfo.getName()));
                vars.put("reason", "请联系管理员了解详情");
                vars.put("companyName", defaultString(companyInfo.getCompanyName()));
                vars.put("companyLocation", defaultString(companyInfo.getCompanyLocation()));
                vars.put("companyEmail", defaultString(companyInfo.getContactEmail()));
                vars.put("email", defaultString(userInfo.getEmail()));
                vars.put("apartment", defaultString(userInfo.getApartment()));
                vars.put("position", defaultString(userInfo.getPosition()));

                html = buildHtmlFromTemplate("html/checkReject.html", vars);
            }
            
            mailSenderAdapter.sendHtmlMail(userInfo.getEmail(), subject, html);
            
            String status = isPass == 1L ? "通过" : "未通过";
            log.info("用户审核{}通知邮件已发送给用户: {}", status, userInfo.getEmail());
        } catch (Exception e) {
            log.error("发送用户审核结果通知邮件失败", e);
        }
    }

    /**
     * 发送企业审核结果通知
     * 
     * @param companyInfo 企业信息
     * @param isPass 是否通过 1通过 0拒绝
     */
    @Override
    public void sendCompanyAuditResultNotification(CgoCompanyInfo companyInfo, Long isPass)
    {
        try {
            String subject;
            String html;
            
            if (isPass == 1L) {
                subject = "企业审核通过通知 - " + companyInfo.getCompanyName();
                
                Map<String, String> vars = new HashMap<>();
                vars.put("name", "企业管理员");
                vars.put("companyName", defaultString(companyInfo.getCompanyName()));
                vars.put("companyLocation", defaultString(companyInfo.getCompanyLocation()));
                vars.put("companyEmail", defaultString(companyInfo.getContactEmail()));
                vars.put("email", defaultString(companyInfo.getContactEmail()));
                vars.put("apartment", "");
                vars.put("position", "");
                vars.put("待更改", "现在您的企业用户可以正常使用系统功能。如有任何问题，请联系客服。");

                html = buildHtmlFromTemplate("html/checkAgree.html", vars);
            } else {
                subject = "企业审核未通过通知 - " + companyInfo.getCompanyName();
                
                Map<String, String> vars = new HashMap<>();
                vars.put("name", "企业管理员");
                vars.put("reason", "请联系管理员了解详情");
                vars.put("companyName", defaultString(companyInfo.getCompanyName()));
                vars.put("companyLocation", defaultString(companyInfo.getCompanyLocation()));
                vars.put("companyEmail", defaultString(companyInfo.getContactEmail()));
                vars.put("email", defaultString(companyInfo.getContactEmail()));
                vars.put("apartment", "");
                vars.put("position", "");

                html = buildHtmlFromTemplate("html/checkReject.html", vars);
            }
            
            mailSenderAdapter.sendHtmlMail(companyInfo.getContactEmail(), subject, html);
            
            String status = isPass == 1L ? "通过" : "未通过";
            log.info("企业审核{}通知邮件已发送给企业: {}", status, companyInfo.getContactEmail());
        } catch (Exception e) {
            log.error("发送企业审核结果通知邮件失败", e);
        }
    }

    /**
     * 发送订单额外费用变更 HTML 邮件（集卡/散货通用）
     */
    public void sendExtraFeeEmail(String customerEmail,
                                  String orderType,
                                  String operatorType,
                                  String orderId,
                                  String feeType,
                                  String feeAmount) {
        try {
            String subject = orderType + "订单费用变更通知 - " + orderId;
            Map<String, String> vars = new HashMap<>();
            vars.put("orderType", defaultString(orderType));
            vars.put("operatorType", defaultString(operatorType));
            vars.put("orderId", defaultString(orderId));
            vars.put("summary", operatorType + "额外费用");
            vars.put("feeType", defaultString(feeType));
            vars.put("feeAmount", defaultString(feeAmount));
            vars.put("time", new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss").format(DateUtils.getNowDate()));

            String html = buildHtmlFromTemplate("html/extraFee.html", vars);
            mailSenderAdapter.sendHtmlMail(customerEmail, subject, html);
        } catch (Exception e) {
            log.error("发送额外费用HTML邮件失败，订单：{}", orderId, e);
        }
    }

    /**
     * 发送新订单通知给管理员（已弃用，使用新的系统通知）
     * 
     * @param orderId 订单号
     * @param customerName 客户姓名
     * @param customerCompany 客户企业
     * @deprecated 使用新的系统通知服务
     */
    @Override
    @Deprecated
    public void sendNewOrderNotification(String orderId, String customerName, String customerCompany)
    {
        // 已弃用，使用新的系统通知服务
        log.debug("sendNewOrderNotification已弃用，订单号：{}", orderId);
    }

    /**
     * 发送集卡订单状态变更通知给客户
     * 
     * @param customerEmail 客户邮箱
     * @param orderId 订单号
     * @param status 新状态
     * @param statusInfo 状态备注信息
     */
    @Override
    public void sendOrderStatusChangeNotification(String customerEmail, String orderId, String status, String statusInfo)
    {
        try {
            String subject = "集卡订单信息变更通知 - " + orderId;
            
            StringBuilder content = new StringBuilder();
            content.append("尊敬的客户：\n\n");
            content.append("您的订单信息已发生变更，详情如下：\n\n");
            content.append("订单号：").append(orderId).append("\n");
            content.append("摘要：").append(status).append("\n");
            if (statusInfo != null && !statusInfo.isEmpty()) {
                content.append("详细信息如下：").append(statusInfo).append("\n");
            }
            content.append("更新时间：").append(DateUtils.getNowDate()).append("\n\n");
            
            // 根据状态添加不同的说明
            switch (status) {
                case "订单已取消":
                    content.append("您的集卡订单已被取消。如有疑问，请联系客服。\n\n");
                    break;
                case "订单取消失败":
                    content.append("您的集卡订单取消失败。如有疑问，请联系客服。\n\n");
                    break;
                case "订单审核通过":
                    content.append("您的集卡订单已通过审核，我们将尽快安排运输。\n\n");
                    break;
                case "订单审核拒绝":
                    content.append("很抱歉，您的集卡订单未通过审核。如有疑问，请联系客服。\n\n");
                    break;
                case "订单正在运输":
                    content.append("您的集卡订单已开始运输，请保持联系方式畅通。\n\n");
                    break;
                case "订单已开票":
                    content.append("您的集卡订单已开票，感谢您的信任！\n\n");
                    break;
                case "额外费用添加":
                    content.append("您的散货订单已添加额外费用，请查看订单详情。\n\n");
                    break;
                case "额外费用删除":
                    content.append("您的散货订单已删除额外费用，请查看订单详情。\n\n");
                    break;
                default:
                    content.append("如有疑问，请联系客服。\n\n");
                    break;
            }
            
            content.append("此致\n");
            content.append("Beeker团队");
            
            mailSenderAdapter.sendSimpleMail(customerEmail, subject, content.toString());
            
            log.info("集卡订单状态变更邮件已发送给客户：{}，订单号：{}", customerEmail, orderId);
        } catch (Exception e) {
            log.error("发送集卡订单状态变更邮件失败，订单号：{}，客户邮箱：{}", orderId, customerEmail, e);
        }
    }

    /**
     * 发送订单取消申请通知给管理员（已弃用，使用新的系统通知）
     * 
     * @param orderId 订单号
     * @param reason 取消原因
     * @deprecated 使用新的系统通知服务
     */
    @Override
    @Deprecated
    public void sendOrderCancelRequestNotification(String orderId, String reason)
    {
        // 已弃用，使用新的系统通知服务
        log.debug("sendOrderCancelRequestNotification已弃用，订单号：{}", orderId);
    }

    /**
     * 发送散货新订单通知给管理员（已弃用，使用新的系统通知）
     * 
     * @param bulkOrderId 散货订单号
     * @deprecated 使用新的系统通知服务
     */
    @Override
    @Deprecated
    public void sendBulkNewOrderNotification(String bulkOrderId)
    {
        // 已弃用，使用新的系统通知服务
        log.debug("sendBulkNewOrderNotification已弃用，订单号：{}", bulkOrderId);
    }

    /**
     * 发送散货订单状态变更邮件通知给客户
     * 
     * @param bulkOrderInfo 散货订单信息
     * @param status 新状态
     * @param statusInfo 状态备注信息
     */
    @Override
    public void sendBulkOrderStatusChangeEmail(com.ruoyi.cargo.domain.CgoBulkOrderInfo bulkOrderInfo, String status, String statusInfo)
    {
        try {
            String subject = "散货订单信息变更通知 - " + bulkOrderInfo.getBulkOrderId();
            
            StringBuilder content = new StringBuilder();
            content.append("尊敬的客户：\n\n");
            content.append("您的散货订单状态已发生变更，详情如下：\n\n");
            content.append("订单号：").append(bulkOrderInfo.getBulkOrderId()).append("\n");
//            content.append("客户姓名：").append(bulkOrderInfo.getCustomerName()).append("\n");
//            content.append("客户企业：").append(bulkOrderInfo.getCustomerCompany()).append("\n");
            content.append("摘要：").append(status).append("\n");
            if (statusInfo != null && !statusInfo.isEmpty()) {
                content.append("详细信息如下：").append(statusInfo).append("\n");
            }
            content.append("更新时间：").append(DateUtils.getNowDate()).append("\n\n");
            
            // 根据状态添加不同的说明
            switch (status) {
                case "订单已取消":
                    content.append("您的散货订单已被取消。如有疑问，请联系客服。\n\n");
                    break;
                case "订单取消失败":
                    content.append("您的散货订单取消失败。如有疑问，请联系客服。\n\n");
                    break;
                case "订单审核通过":
                    content.append("您的散货订单已通过审核，我们将尽快安排运输。\n\n");
                    break;
                case "订单审核拒绝":
                    content.append("很抱歉，您的散货订单未通过审核。如有疑问，请联系客服。\n\n");
                    break;
                case "订单正在运输":
                    content.append("您的散货订单已开始运输，请保持联系方式畅通。\n\n");
                    break;
                case "订单已开票":
                    content.append("您的散货订单已开票，感谢您的信任！\n\n");
                    break;
                case "额外费用添加":
                    content.append("您的散货订单已添加额外费用，请查看订单详情。\n\n");
                    break;
                case "额外费用删除":
                    content.append("您的散货订单已删除额外费用，请查看订单详情。\n\n");
                    break;
                default:
                    content.append("如有疑问，请联系客服。\n\n");
                    break;
            }
            
            content.append("此致\n");
            content.append("Beeker团队");
            
            mailSenderAdapter.sendSimpleMail(bulkOrderInfo.getCustomerEmail(), subject, content.toString());
            
            log.info("散货订单状态变更邮件已发送给客户：{}，订单号：{}", bulkOrderInfo.getCustomerEmail(), bulkOrderInfo.getBulkOrderId());
        } catch (Exception e) {
            log.error("发送散货订单状态变更邮件失败，订单号：{}，客户邮箱：{}", bulkOrderInfo.getBulkOrderId(), bulkOrderInfo.getCustomerEmail(), e);
        }
    }

    private String buildHtmlFromTemplate(String classpathLocation, Map<String, String> variables) {
        try {
            ClassPathResource resource = new ClassPathResource(classpathLocation);
            String template = StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);
            if (variables != null) {
                for (Map.Entry<String, String> entry : variables.entrySet()) {
                    String placeholder = "{{" + entry.getKey() + "}}";
                    template = template.replace(placeholder, entry.getValue() == null ? "" : entry.getValue());
                }
            }
            return template;
        } catch (Exception e) {
            log.error("读取HTML模板失败: {}", classpathLocation, e);
            return "";
        }
    }

    private String defaultString(String value) {
        return value == null ? "" : value;
    }
}
