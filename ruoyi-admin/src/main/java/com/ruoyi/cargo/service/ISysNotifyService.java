package com.ruoyi.cargo.service;

import com.ruoyi.cargo.domain.SysNotify;
import java.util.List;

/**
 * 系统通知服务接口
 * 
 * @author A1
 * @date 2025-01-27
 */
public interface ISysNotifyService {
    
    /**
     * 发送通知
     * 
     * @param notify 通知信息
     */
    void sendNotify(SysNotify notify);

    /**
     * 发送通知给指定用户
     * 
     * @param userId 用户ID
     * @param title 通知标题
     * @param content 通知内容
     * @param type 通知类型
     */
    void sendNotifyToUser(Long userId, String title, String content, String type);

    /**
     * 发送通知给所有管理员
     * 
     * @param title 通知标题
     * @param content 通知内容
     * @param type 通知类型
     */
    void sendNotifyToAdmins(String title, String content, String type);

    /**
     * 获取用户通知列表
     * 
     * @param userId 用户ID
     * @return 通知列表
     */
    List<SysNotify> getNotifyList(Long userId);

    /**
     * 标记通知为已读
     * 
     * @param id 通知ID
     */
    void markAsRead(Long id);

    /**
     * 批量标记为已读
     * 
     * @param ids 通知ID列表
     */
    void batchMarkAsRead(List<Long> ids);

    /**
     * 获取未读通知数量
     * 
     * @param userId 用户ID
     * @return 未读通知数量
     */
    int getUnreadCount(Long userId);

    /**
     * 删除通知
     * 
     * @param id 通知ID
     */
    void deleteNotify(Long id);

    /**
     * 删除用户所有通知
     * 
     * @param userId 用户ID
     */
    void deleteUserNotifies(Long userId);

    /**
     * 获取通知详情
     * 
     * @param id 通知ID
     * @return 通知详情
     */
    SysNotify getNotifyById(Long id);
}
