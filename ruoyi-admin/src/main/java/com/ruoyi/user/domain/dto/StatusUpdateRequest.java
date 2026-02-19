package com.ruoyi.user.domain.dto;

/**
 * 状态更新请求类
 */
public class StatusUpdateRequest {
    private Long status; // 0未激活 1激活 2禁用

    public Long getStatus() {
        return status;
    }

    public void setStatus(Long status) {
        this.status = status;
    }
}
