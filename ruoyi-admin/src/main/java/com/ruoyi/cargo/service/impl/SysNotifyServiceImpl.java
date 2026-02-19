package com.ruoyi.cargo.service.impl;

import com.ruoyi.cargo.domain.SysNotify;
import com.ruoyi.cargo.handler.NotificationWebSocketHandler;
import com.ruoyi.cargo.mapper.SysNotifyMapper;
import com.ruoyi.cargo.service.ISysNotifyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 系统通知服务实现类
 * 
 * @author A1
 * @date 2025-01-27
 */
@Service
public class SysNotifyServiceImpl implements ISysNotifyService {

    private static final Logger log = LoggerFactory.getLogger(SysNotifyServiceImpl.class);

    @Autowired
    private SysNotifyMapper notifyMapper;

    @Override
    public void sendNotify(SysNotify notify) {
        try {
            // 先保存通知到数据库，确保离线用户也能接收到通知
            notifyMapper.insertNotify(notify);
            log.info("通知已保存到数据库，用户ID: {}, 标题: {}", notify.getUserId(), notify.getTitle());
            
            // 尝试发送WebSocket实时通知（如果用户在线）
            try {
                NotificationWebSocketHandler.sendToUser(notify.getUserId(),
                        "📩 " + notify.getTitle() + "：" + notify.getContent());
                log.debug("WebSocket实时通知发送成功，用户ID: {}", notify.getUserId());
            } catch (Exception wsException) {
                // WebSocket发送失败不影响通知的保存，用户上线后仍能看到通知
                log.debug("用户[{}]不在线，WebSocket通知发送失败，但通知已保存到数据库", notify.getUserId());
            }
        } catch (Exception e) {
            log.error("发送通知失败", e);
            throw e; // 重新抛出异常，确保调用方知道发送失败
        }
    }

    @Override
    public void sendNotifyToUser(Long userId, String title, String content, String type) {
        SysNotify notify = new SysNotify(userId, title, content, type);
        sendNotify(notify);
    }

    @Override
    public void sendNotifyToAdmins(String title, String content, String type) {
        try {
            List<Long> adminUserIds = notifyMapper.selectAdminUserIds();
            if (adminUserIds != null && !adminUserIds.isEmpty()) {
                // 先保存通知到数据库，确保离线管理员也能接收到通知
                for (Long adminId : adminUserIds) {
                    SysNotify notify = new SysNotify(adminId, title, content, type);
                    notifyMapper.insertNotify(notify);
                }
                log.info("管理员通知已保存到数据库，管理员数量: {}, 标题: {}", adminUserIds.size(), title);
                
                // 尝试发送WebSocket实时通知给在线管理员
                try {
                    NotificationWebSocketHandler.sendToAdmins("📩 " + title + "：" + content, adminUserIds);
                    log.debug("WebSocket实时通知发送给管理员完成");
                } catch (Exception wsException) {
                    // WebSocket发送失败不影响通知的保存，管理员上线后仍能看到通知
                    log.debug("部分管理员不在线，WebSocket通知发送失败，但通知已保存到数据库");
                }
            } else {
                log.warn("未找到管理员用户，无法发送通知");
            }
        } catch (Exception e) {
            log.error("发送管理员通知失败", e);
            throw e; // 重新抛出异常，确保调用方知道发送失败
        }
    }

    @Override
    public List<SysNotify> getNotifyList(Long userId) {
        return notifyMapper.selectNotifyListByUserId(userId);
    }

    @Override
    public void markAsRead(Long id) {
        try {
            notifyMapper.updateNotifyReadStatus(id, 1);
            log.debug("通知标记为已读，ID: {}", id);
        } catch (Exception e) {
            log.error("标记通知为已读失败，ID: {}", id, e);
        }
    }

    @Override
    public void batchMarkAsRead(List<Long> ids) {
        try {
            if (ids != null && !ids.isEmpty()) {
                notifyMapper.batchMarkAsRead(ids);
                log.debug("批量标记通知为已读，数量: {}", ids.size());
            }
        } catch (Exception e) {
            log.error("批量标记通知为已读失败", e);
        }
    }

    @Override
    public int getUnreadCount(Long userId) {
        return notifyMapper.countUnreadByUserId(userId);
    }

    @Override
    public void deleteNotify(Long id) {
        try {
            notifyMapper.deleteById(id);
            log.debug("通知删除成功，ID: {}", id);
        } catch (Exception e) {
            log.error("删除通知失败，ID: {}", id, e);
        }
    }

    @Override
    public void deleteUserNotifies(Long userId) {
        try {
            notifyMapper.deleteByUserId(userId);
            log.debug("用户通知删除成功，用户ID: {}", userId);
        } catch (Exception e) {
            log.error("删除用户通知失败，用户ID: {}", userId, e);
        }
    }

    @Override
    public SysNotify getNotifyById(Long id) {
        return notifyMapper.selectNotifyById(id);
    }
}
