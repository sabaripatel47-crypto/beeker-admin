package com.ruoyi.common.mail;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.mail.internet.MimeMessage;

/**
 * 邮件发送适配器
 * 根据配置自动选择使用OAuth 2.0（Microsoft Graph API）或传统SMTP方式发送邮件
 * 
 * @author ruoyi
 * @date 2025-01-28
 */
@Service
public class MailSenderAdapter {
    
    private static final Logger log = LoggerFactory.getLogger(MailSenderAdapter.class);
    
    @Autowired(required = false)
    private JavaMailSender javaMailSender;
    
    @Autowired(required = false)
    private GraphMailSenderService graphMailSenderService;

    @Value("${spring.mail.username:}")
    private String smtpFrom;
    
    @Value("${outlook.oauth.enabled:false}")
    private boolean oauthEnabled;
    
    /**
     * 发送简单文本邮件
     * 
     * @param to 收件人邮箱
     * @param subject 邮件主题
     * @param text 邮件内容
     * @return 是否发送成功
     */
    public boolean sendSimpleMail(String to, String subject, String text) {
        if (oauthEnabled && graphMailSenderService != null) {
            log.debug("使用OAuth 2.0 (Graph API)发送邮件");
            return graphMailSenderService.sendSimpleMail(to, subject, text);
        } else if (javaMailSender != null) {
            log.debug("使用传统SMTP方式发送邮件");
            try {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setTo(to);
                if (StringUtils.hasText(smtpFrom)) {
                    message.setFrom(smtpFrom);
                }
                message.setSubject(subject);
                message.setText(text);
                javaMailSender.send(message);
                return true;
            } catch (Exception e) {
                log.error("传统SMTP方式发送邮件失败", e);
                return false;
            }
        } else {
            log.error("未找到可用的邮件发送服务");
            return false;
        }
    }
    
    /**
     * 发送HTML邮件
     * 
     * @param to 收件人邮箱
     * @param subject 邮件主题
     * @param html 邮件HTML内容
     * @return 是否发送成功
     */
    public boolean sendHtmlMail(String to, String subject, String html) {
        if (oauthEnabled && graphMailSenderService != null) {
            log.debug("使用OAuth 2.0 (Graph API)发送HTML邮件");
            return graphMailSenderService.sendHtmlMail(to, subject, html);
        } else if (javaMailSender != null) {
            log.debug("使用传统SMTP方式发送HTML邮件");
            try {
                MimeMessage mimeMessage = javaMailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
                helper.setTo(to);
                if (StringUtils.hasText(smtpFrom)) {
                    helper.setFrom(smtpFrom);
                }
                helper.setSubject(subject);
                helper.setText(html, true);
                javaMailSender.send(mimeMessage);
                return true;
            } catch (Exception e) {
                log.error("传统SMTP方式发送HTML邮件失败", e);
                return false;
            }
        } else {
            log.error("未找到可用的邮件发送服务");
            return false;
        }
    }
}

