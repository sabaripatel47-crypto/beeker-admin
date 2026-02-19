package com.ruoyi.cargo.domain;

import com.ruoyi.common.core.domain.BaseEntity;

public class CgoCompanyRegion extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private Long parentId;
    private Integer level;
    private String code;

    // getter/setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Long getParentId() { return parentId; }
    public void setParentId(Long parentId) { this.parentId = parentId; }

    public Integer getLevel() { return level; }
    public void setLevel(Integer level) { this.level = level; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
}
