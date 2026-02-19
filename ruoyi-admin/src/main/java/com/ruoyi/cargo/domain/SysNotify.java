package com.ruoyi.cargo.domain;

import java.util.Date;

/**
 * 系统通知实体类
 * 
 * @author A1
 * @date 2025-01-27
 */
public class SysNotify {

    /** 主键ID */
    private Long id;
    
    /** 接收用户ID */
    private Long userId;
    
    /** 通知标题 */
    private String title;
    
    /** 通知内容 */
    private String content;
    
    /** 通知类型（system/order/message） */
    private String type;
    
    /** 是否已读（0未读 1已读） */
    private Integer isRead;
    
    /** 创建时间 */
    private Date createTime;
    
    /** 读取时间 */
    private Date readTime;
    
    /** 是否删除（0否 1是） */
    private Integer isDeleted;

    // 构造函数
    public SysNotify() {}

    public SysNotify(Long userId, String title, String content, String type) {
        this.userId = userId;
        this.title = title;
        this.content = content;
        this.type = type;
        this.isRead = 0; // 默认未读
        this.isDeleted = 0; // 默认未删除
        this.createTime = new Date();
    }

    // getters & setters
    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }
    
    public Long getUserId() { 
        return userId; 
    }
    
    public void setUserId(Long userId) { 
        this.userId = userId; 
    }
    
    public String getTitle() { 
        return title; 
    }
    
    public void setTitle(String title) { 
        this.title = title; 
    }
    
    public String getContent() { 
        return content; 
    }
    
    public void setContent(String content) { 
        this.content = content; 
    }
    
    public String getType() { 
        return type; 
    }
    
    public void setType(String type) { 
        this.type = type; 
    }
    
    public Integer getIsRead() { 
        return isRead; 
    }
    
    public void setIsRead(Integer isRead) { 
        this.isRead = isRead; 
    }
    
    public Date getCreateTime() { 
        return createTime; 
    }
    
    public void setCreateTime(Date createTime) { 
        this.createTime = createTime; 
    }
    
    public Date getReadTime() { 
        return readTime; 
    }
    
    public void setReadTime(Date readTime) { 
        this.readTime = readTime; 
    }
    
    public Integer getIsDeleted() { 
        return isDeleted; 
    }
    
    public void setIsDeleted(Integer isDeleted) { 
        this.isDeleted = isDeleted; 
    }

    @Override
    public String toString() {
        return "SysNotify{" +
                "id=" + id +
                ", userId=" + userId +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", type='" + type + '\'' +
                ", isRead=" + isRead +
                ", createTime=" + createTime +
                ", readTime=" + readTime +
                ", isDeleted=" + isDeleted +
                '}';
    }
}

