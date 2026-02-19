package com.ruoyi.cargo.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/**
 * WebSocket通知处理器
 * 
 * @author A1
 * @date 2025-01-27
 */
@Component
public class NotificationWebSocketHandler extends TextWebSocketHandler {

    private static final Logger log = LoggerFactory.getLogger(NotificationWebSocketHandler.class);
    private static final Map<Long, WebSocketSession> onlineUsers = new ConcurrentHashMap<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
//        String userIdStr = (String) session.getAttributes().get("userId");
        Object userIdObj = session.getAttributes().get("userId");
        if (userIdObj != null) {
            try {
                Long userId = Long.valueOf(userIdObj.toString());
                onlineUsers.put(userId, session);
                log.info("用户[{}]已连接 WebSocket，当前在线用户数: {}", userId, onlineUsers.size());
            } catch (NumberFormatException e) {
                log.error("用户ID格式错误: {}", userIdObj, e);
                session.close();
            }
        } else {
            log.warn("WebSocket连接缺少用户ID参数，关闭连接");
            session.close();
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        // 移除断开的连接
        onlineUsers.entrySet().removeIf(entry -> entry.getValue().getId().equals(session.getId()));
        log.info("WebSocket连接已关闭，状态: {}，当前在线用户数: {}", status, onlineUsers.size());
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        log.error("WebSocket传输错误，会话ID: {}", session.getId(), exception);
        onlineUsers.entrySet().removeIf(entry -> entry.getValue().getId().equals(session.getId()));
    }

    /**
     * 发送消息给指定用户
     * 
     * @param userId 用户ID
     * @param message 消息内容
     */
    public static void sendToUser(Long userId, String message) {
        WebSocketSession session = onlineUsers.get(userId);
        if (session != null && session.isOpen()) {
            try {
                session.sendMessage(new TextMessage(message));
                log.debug("WebSocket消息已发送给用户[{}]: {}", userId, message);
            } catch (Exception e) {
                log.error("发送WebSocket消息给用户[{}]失败", userId, e);
                // 移除无效连接
                onlineUsers.remove(userId);
            }
        } else {
            // 用户不在线是正常情况，不需要记录为错误
            log.debug("用户[{}]不在线，WebSocket消息无法实时推送，但通知已保存到数据库", userId);
        }
    }

    /**
     * 发送消息给所有在线用户
     * 
     * @param message 消息内容
     */
    public static void sendToAll(String message) {
        int successCount = 0;
        for (Map.Entry<Long, WebSocketSession> entry : onlineUsers.entrySet()) {
            WebSocketSession session = entry.getValue();
            if (session.isOpen()) {
                try {
                    session.sendMessage(new TextMessage(message));
                    successCount++;
                } catch (Exception e) {
                    log.error("发送消息给用户[{}]失败", entry.getKey(), e);
                    // 移除无效连接
                    onlineUsers.remove(entry.getKey());
                }
            }
        }
        log.debug("广播消息发送完成，成功发送给{}个用户", successCount);
    }

    /**
     * 发送消息给所有管理员
     * 
     * @param message 消息内容
     * @param adminUserIds 管理员用户ID列表
     */
    public static void sendToAdmins(String message, java.util.List<Long> adminUserIds) {
        int successCount = 0;
        for (Long adminId : adminUserIds) {
            WebSocketSession session = onlineUsers.get(adminId);
            if (session != null && session.isOpen()) {
                try {
                    session.sendMessage(new TextMessage(message));
                    successCount++;
                } catch (Exception e) {
                    log.error("发送WebSocket消息给管理员[{}]失败", adminId, e);
                    onlineUsers.remove(adminId);
                }
            }
        }
        log.debug("WebSocket管理员消息发送完成，成功发送给{}个在线管理员，通知已保存到数据库", successCount);
    }

    /**
     * 获取在线用户数量
     * 
     * @return 在线用户数量
     */
    public static int getOnlineUserCount() {
        return onlineUsers.size();
    }

    /**
     * 检查用户是否在线
     * 
     * @param userId 用户ID
     * @return 是否在线
     */
    public static boolean isUserOnline(Long userId) {
        WebSocketSession session = onlineUsers.get(userId);
        return session != null && session.isOpen();
    }
}


