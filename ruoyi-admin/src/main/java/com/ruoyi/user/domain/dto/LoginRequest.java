package com.ruoyi.user.domain.dto;

/**
 * 登录请求对象
 * 
 * @author A1
 * @date 2025-01-27
 */
public class LoginRequest
{
    /** 邮箱 */
    private String email;
    
    /** 密码 */
    private String password;

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getPassword()
    {
        return password;
    }

    public void setPassword(String password)
    {
        this.password = password;
    }
}
