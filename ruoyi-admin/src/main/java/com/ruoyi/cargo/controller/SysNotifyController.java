package com.ruoyi.cargo.controller;

import com.ruoyi.cargo.domain.SysNotify;
import com.ruoyi.cargo.service.ISysNotifyService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 系统通知控制器
 *
 * @author A1
 * @date 2025-01-27
 */
@Api(tags = "系统通知管理")
@RestController
@RequestMapping("/cargo/notify")
public class SysNotifyController extends BaseController {

    @Autowired
    private ISysNotifyService sysNotifyService;

    /**
     * 获取当前用户的通知列表
     */
    @ApiOperation("获取当前用户的通知列表")
    @GetMapping("/list")
    public AjaxResult list() {
        try {
            Long userId = SecurityUtils.getUserId();
            List<SysNotify> list = sysNotifyService.getNotifyList(userId);
            return success(getDataTable(list));
        } catch (Exception e) {
            return error("获取通知列表失败");
        }
    }

    /**
     * 获取未读通知数量
     */
    @ApiOperation("获取未读通知数量")
    @GetMapping("/unreadCount")
    public AjaxResult getUnreadCount() {
        try {
            Long userId = SecurityUtils.getUserId();
            int count = sysNotifyService.getUnreadCount(userId);
            return success(count);
        } catch (Exception e) {
            return error("获取未读通知数量失败");
        }
    }

    /**
     * 标记通知为已读
     */
    @ApiOperation("标记通知为已读")
    @Log(title = "标记通知已读", businessType = BusinessType.UPDATE)
    @PutMapping("/markRead/{id}")
    public AjaxResult markAsRead(@PathVariable Long id) {
        try {
            sysNotifyService.markAsRead(id);
            return success();
        } catch (Exception e) {
            return error("标记通知为已读失败");
        }
    }

    /**
     * 批量标记为已读
     */
    @ApiOperation("批量标记为已读")
    @Log(title = "批量标记通知已读", businessType = BusinessType.UPDATE)
    @PutMapping("/batchMarkRead")
    public AjaxResult batchMarkAsRead(@RequestBody List<Long> ids) {
        try {
            sysNotifyService.batchMarkAsRead(ids);
            return success();
        } catch (Exception e) {
            return error("批量标记为已读失败");
        }
    }

    /**
     * 删除通知
     */
    @ApiOperation("删除通知")
    @Log(title = "删除通知", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult delete(@PathVariable Long id) {
        try {
            sysNotifyService.deleteNotify(id);
            return success();
        } catch (Exception e) {
            return error("删除通知失败");
        }
    }

    /**
     * 获取通知详情
     */
    @ApiOperation("获取通知详情")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Long id) {
        try {
            SysNotify notify = sysNotifyService.getNotifyById(id);
            return success(notify);
        } catch (Exception e) {
            return error("获取通知详情失败");
        }
    }

    /**
     * 删除用户所有通知
     */
    @ApiOperation("删除用户所有通知")
    @Log(title = "删除用户所有通知", businessType = BusinessType.DELETE)
    @DeleteMapping("/clear")
    public AjaxResult clearAll() {
        try {
            Long userId = SecurityUtils.getUserId();
            sysNotifyService.deleteUserNotifies(userId);
            return success();
        } catch (Exception e) {
            return error("清空通知失败");
        }
    }
}
