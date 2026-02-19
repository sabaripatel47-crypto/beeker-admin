package com.ruoyi.common.mail;

import com.alibaba.fastjson2.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Microsoft Graph API 邮件发送服务
 * 使用 OAuth 2.0 access token 通过 Graph API 发送邮件
 * 
 * @author ruoyi
 * @date 2025-01-28
 */
@Service
public class GraphMailSenderService {
    
    private static final Logger log = LoggerFactory.getLogger(GraphMailSenderService.class);
    
    // Microsoft Graph API 发送邮件端点
    private static final String SEND_MAIL_URL = "https://graph.microsoft.com/v1.0/users/%s/sendMail";
    
    @Autowired
    private OutlookOAuth2Service oauth2Service;
    
    @Value("${outlook.oauth.username:YOUR_EMAIL}")
    private String fromEmail;
    
    /**
     * 发送简单文本邮件
     * 
     * @param to 收件人邮箱
     * @param subject 邮件主题
     * @param textContent 邮件内容（纯文本）
     * @return 是否发送成功
     */
    public boolean sendSimpleMail(String to, String subject, String textContent) {
        return sendMail(to, subject, textContent, null, false);
    }
    
    /**
     * 发送HTML邮件
     * 
     * @param to 收件人邮箱
     * @param subject 邮件主题
     * @param htmlContent 邮件内容（HTML）
     * @return 是否发送成功
     */
    public boolean sendHtmlMail(String to, String subject, String htmlContent) {
        return sendMail(to, subject, null, htmlContent, true);
    }
    
    /**
     * 发送邮件（通用方法）
     * 
     * @param to 收件人邮箱
     * @param subject 邮件主题
     * @param textContent 纯文本内容（可选）
     * @param htmlContent HTML内容（可选）
     * @param isHtml 是否为HTML邮件
     * @return 是否发送成功
     */
    public boolean sendMail(String to, String subject, String textContent, String htmlContent, boolean isHtml) {
        try {
            // 获取 access token
            String accessToken = oauth2Service.getAccessToken();
            if (accessToken == null || accessToken.isEmpty()) {
                log.error("无法获取OAuth access token，邮件发送失败");
                return false;
            }
            
            // 构建邮件消息
            JSONObject message = buildEmailMessage(to, subject, textContent, htmlContent, isHtml);
            
            // 调用 Graph API 发送邮件
            String sendMailUrl = String.format(SEND_MAIL_URL, fromEmail);
            boolean success = callGraphApi(sendMailUrl, accessToken, message);
            
            if (success) {
                log.info("邮件发送成功，收件人：{}，主题：{}", to, subject);
            } else {
                log.error("邮件发送失败，收件人：{}，主题：{}", to, subject);
            }
            
            return success;
        } catch (Exception e) {
            log.error("发送邮件时发生异常，收件人：{}，主题：{}", to, subject, e);
            return false;
        }
    }
    
    /**
     * 构建邮件消息 JSON
     */
    private JSONObject buildEmailMessage(String to, String subject, String textContent, String htmlContent, boolean isHtml) {
        JSONObject message = new JSONObject();
        
        // 邮件主题
        message.put("subject", subject);
        
        // 邮件正文
        JSONObject body = new JSONObject();
        if (isHtml && htmlContent != null) {
            body.put("contentType", "HTML");
            body.put("content", htmlContent);
        } else {
            body.put("contentType", "Text");
            body.put("content", textContent != null ? textContent : "");
        }
        message.put("body", body);
        
        // 收件人
        List<Map<String, Object>> toRecipients = new ArrayList<>();
        Map<String, Object> emailAddress = new HashMap<>();
        emailAddress.put("address", to);
        Map<String, Object> recipient = new HashMap<>();
        recipient.put("emailAddress", emailAddress);
        toRecipients.add(recipient);
        
        message.put("toRecipients", toRecipients);
        
        return message;
    }
    
    /**
     * 调用 Microsoft Graph API
     */
    private boolean callGraphApi(String apiUrl, String accessToken, JSONObject payload) {
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Authorization", "Bearer " + accessToken);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
            
            // 构建请求体（Graph API要求的格式）
            JSONObject requestBody = new JSONObject();
            requestBody.put("message", payload);
            
            String jsonPayload = requestBody.toJSONString();
            
            // 发送请求
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonPayload.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }
            
            // 读取响应
            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_ACCEPTED || responseCode == HttpURLConnection.HTTP_OK) {
                log.debug("Graph API调用成功，HTTP状态码：{}", responseCode);
                return true;
            } else {
                try (BufferedReader br = new BufferedReader(
                        new InputStreamReader(conn.getErrorStream(), StandardCharsets.UTF_8))) {
                    StringBuilder errorResponse = new StringBuilder();
                    String responseLine;
                    while ((responseLine = br.readLine()) != null) {
                        errorResponse.append(responseLine.trim());
                    }
                    log.error("Graph API调用失败，HTTP状态码：{}，错误响应：{}", responseCode, errorResponse.toString());
                }
                return false;
            }
        } catch (Exception e) {
            log.error("调用Graph API时发生异常", e);
            return false;
        }
    }
}

