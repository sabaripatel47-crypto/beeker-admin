package com.ruoyi.user.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 企业客户用户信息对象 cgo_company_user_info
 *
 * @author A1
 * @date 2025-09-22
 */
public class CgoCompanyUserInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 关联公司唯一标识 */
    @Excel(name = "关联公司主键")
    private Long companyId;

    /** 个人邮箱 */
    @Excel(name = "个人邮箱")
    private String email;

    /** 密码 */
    @Excel(name = "密码")
    private String password;

    /** 用户姓名 */
    @Excel(name = "用户姓名")
    private String name;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String phone;

    /** 部门 */
    @Excel(name = "部门")
    private String apartment;

    /** 用户名 */
    @Excel(name = "用户名")
    private String userName;

    /** 职位 */
    @Excel(name = "职位")
    private String position;

    /** 是否删除（0代表没有删除，1代表删除） */
    @Excel(name = "是否删除")
    private Integer isDeleted;

    /** 用户状态（关联sys_user表的status字段） */
    @Excel(name = "用户状态")
    private String status;

    /** 企业信息 */
    private CgoCompanyInfo companyInfo;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setCompanyId(Long companyId)
    {
        this.companyId = companyId;
    }

    public Long getCompanyId()
    {
        return companyId;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getEmail()
    {
        return email;
    }

    public void setPassword(String password)
    {
        this.password = password;
    }

    public String getPassword()
    {
        return password;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setApartment(String apartment)
    {
        this.apartment = apartment;
    }

    public String getApartment()
    {
        return apartment;
    }

    public void setUserName(String userName)
    {
        this.userName = userName;
    }

    public String getUserName()
    {
        return userName;
    }

    public void setPosition(String position)
    {
        this.position = position;
    }

    public String getPosition()
    {
        return position;
    }

    public void setIsDeleted(Integer isDeleted)
    {
        this.isDeleted = isDeleted;
    }

    public Integer getIsDeleted()
    {
        return isDeleted;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }

    public void setCompanyInfo(CgoCompanyInfo companyInfo)
    {
        this.companyInfo = companyInfo;
    }

    public CgoCompanyInfo getCompanyInfo()
    {
        return companyInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("companyId", getCompanyId())
                .append("email", getEmail())
                .append("password", getPassword())
                .append("name", getName())
                .append("phone", getPhone())
                .append("apartment", getApartment())
                .append("userName", getUserName())
                .append("position", getPosition())
                .append("isDeleted", getIsDeleted())
                .append("createTime", getCreateTime())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
