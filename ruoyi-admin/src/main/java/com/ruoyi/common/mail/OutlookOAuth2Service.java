package com.ruoyi.common.mail;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.net.ssl.SSLException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Outlook OAuth 2.0 认证服务
 * 用于获取和管理 access token
 * 
 * @author ruoyi
 * @date 2025-01-28
 */
@Service
public class OutlookOAuth2Service {
    
    private static final Logger log = LoggerFactory.getLogger(OutlookOAuth2Service.class);
    
    // OAuth 2.0 端点
    private static final String TOKEN_URL = "https://login.microsoftonline.com/%s/oauth2/v2.0/token";
    
    // Scope for sending email via Microsoft Graph API
    private static final String SCOPE = "https://graph.microsoft.com/.default";
    
    @Value("${outlook.oauth.client-id:YOUR_CLIENT_ID}")
    private String clientId;
    
    @Value("${outlook.oauth.tenant-id:YOUR_TENANT_ID}")
    private String tenantId;
    
    @Value("${outlook.oauth.client-secret:YOUR_CLIENT_SECRET}")
    private String clientSecret;
    
    @Value("${outlook.oauth.username:YOUR_EMAIL}")
    private String username;
    
    @Value("${outlook.oauth.user-object-id:YOUR_USER_OBJECT_ID}")
    private String userObjectId;
    
    // 缓存的access token
    private volatile String cachedAccessToken;
    private volatile long tokenExpiresAt = 0;
    private final ReentrantLock lock = new ReentrantLock();
    
    /**
     * 获取有效的 access token
     * 如果缓存的 token 未过期，直接返回；否则重新获取
     * 
     * @return access token
     */
    public String getAccessToken() throws InterruptedException {
        // 检查缓存的token是否还有效（提前5分钟过期，确保安全）
        long currentTime = System.currentTimeMillis();
        if (cachedAccessToken != null && currentTime < (tokenExpiresAt - TimeUnit.MINUTES.toMillis(5))) {
            log.debug("使用缓存的access token");
            return cachedAccessToken;
        }
        
        // 需要获取新token
        lock.lock();
        try {
            // 再次检查（双重检查锁定）
            if (cachedAccessToken != null && currentTime < (tokenExpiresAt - TimeUnit.MINUTES.toMillis(5))) {
                return cachedAccessToken;
            }
            
            log.info("开始获取新的access token");
            String newToken = acquireAccessToken();

//            int retryCount = 3;
//            while (retryCount > 0) {
//                try {
//                    // 获取token的逻辑
//                    newToken = acquireAccessToken();
//                } catch (Exception e) {
//                    retryCount--;
//                    if (retryCount == 0) throw e;
//                    // 等待后重试
//                    Thread.sleep(1000);
//                }
//            }

            if (newToken != null && !newToken.isEmpty()) {
                System.out.println("获取到的access token：" + newToken);
                cachedAccessToken = newToken;
                // 假设token有效期是3600秒（1小时）
                tokenExpiresAt = currentTime + TimeUnit.SECONDS.toMillis(3600);
                log.info("成功获取access token");
            return newToken;
            } else {
                log.error("获取access token失败");
                throw new RuntimeException("无法获取Outlook OAuth access token");
            }
        } finally {
            lock.unlock();
        }
    }
    
    /**
     * 从Microsoft Identity Platform获取access token
     * 
     * @return access token
     */
    private String acquireAccessToken() {
        try {
            String tokenEndpoint = String.format(TOKEN_URL, tenantId);
            
            // 构建请求参数
            String params = "client_id=" + java.net.URLEncoder.encode(clientId, StandardCharsets.UTF_8.toString())
                    + "&scope=" + java.net.URLEncoder.encode(SCOPE, StandardCharsets.UTF_8.toString())
                    + "&client_secret=" + java.net.URLEncoder.encode(clientSecret, StandardCharsets.UTF_8.toString())
                    + "&grant_type=client_credentials";
            
            // 发送HTTP请求
            URL url = new URL(tokenEndpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            conn.setDoOutput(true);
            
            // 发送请求体
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = params.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }
            
            // 读取响应
            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                try (BufferedReader br = new BufferedReader(
                        new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                    StringBuilder response = new StringBuilder();
                    String responseLine;
                    while ((responseLine = br.readLine()) != null) {
                        response.append(responseLine.trim());
                    }
                    
                    JSONObject jsonResponse = JSON.parseObject(response.toString());
                    String accessToken = jsonResponse.getString("access_token");
                    Integer expiresIn = jsonResponse.getInteger("expires_in");
                    
                    if (accessToken != null && expiresIn != null) {
                        // 更新过期时间
                        tokenExpiresAt = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(expiresIn);
                        log.info("成功获取access token，有效期：{}秒", expiresIn);
                        return accessToken;
                    } else {
                        log.error("响应中缺少access_token或expires_in字段：{}", response.toString());
                        return null;
                    }
                }
            } else {
                try (BufferedReader br = new BufferedReader(
                        new InputStreamReader(conn.getErrorStream(), StandardCharsets.UTF_8))) {
                    StringBuilder errorResponse = new StringBuilder();
                    String responseLine;
                    while ((responseLine = br.readLine()) != null) {
                        errorResponse.append(responseLine.trim());
                    }
                    log.error("获取access token失败，HTTP状态码：{}，错误响应：{}", responseCode, errorResponse.toString());
                }
                return null;
            }
        } catch (Exception e) {
            log.error("获取access token时发生异常", e);
            return null;
        }
    }
    
    /**
     * 清除缓存的token（用于强制刷新）
     */
    public void clearCache() {
        lock.lock();
        try {
            cachedAccessToken = null;
            tokenExpiresAt = 0;
            log.info("已清除缓存的access token");
        } finally {
            lock.unlock();
        }
    }
}

