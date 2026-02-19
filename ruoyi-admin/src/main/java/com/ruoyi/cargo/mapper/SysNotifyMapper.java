package com.ruoyi.cargo.mapper;

import com.ruoyi.cargo.domain.SysNotify;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 系统通知Mapper接口
 * 
 * @author A1
 * @date 2025-01-27
 */
public interface SysNotifyMapper {

    /**
     * 插入通知
     * 
     * @param notify 通知信息
     * @return 结果
     */
    int insertNotify(SysNotify notify);

    /**
     * 根据用户ID查询通知列表
     * 
     * @param userId 用户ID
     * @return 通知列表
     */
    List<SysNotify> selectNotifyListByUserId(@Param("userId") Long userId);

    /**
     * 更新通知阅读状态
     * 
     * @param id 通知ID
     * @param read 阅读状态
     * @return 结果
     */
    int updateNotifyReadStatus(@Param("id") Long id, @Param("read") int read);

    /**
     * 根据通知ID查询通知详情
     * 
     * @param id 通知ID
     * @return 通知详情
     */
    SysNotify selectNotifyById(@Param("id") Long id);

    /**
     * 根据用户ID查询未读通知数量
     * 
     * @param userId 用户ID
     * @return 未读通知数量
     */
    int countUnreadByUserId(@Param("userId") Long userId);

    /**
     * 批量标记为已读
     * 
     * @param ids 通知ID列表
     * @return 结果
     */
    int batchMarkAsRead(@Param("ids") List<Long> ids);

    /**
     * 根据用户ID删除通知
     * 
     * @param userId 用户ID
     * @return 结果
     */
    int deleteByUserId(@Param("userId") Long userId);

    /**
     * 根据通知ID删除通知
     * 
     * @param id 通知ID
     * @return 结果
     */
    int deleteById(@Param("id") Long id);

    /**
     * 查询所有管理员用户ID
     * 
     * @return 管理员用户ID列表
     */
    List<Long> selectAdminUserIds();
}

