package com.ruoyi.user.domain.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

/**
 * 忘记密码请求DTO
 * 
 * @author A1
 * @date 2025-01-24
 */
public class ForgotPasswordRequest 
{
    /** 邮箱地址 */
    @NotBlank(message = "邮箱地址不能为空")
    @Email(message = "邮箱格式不正确")
    private String email;
    
    /** 验证码 */
    @NotBlank(message = "验证码不能为空")
    private String code;
    
    /** 新密码 */
    @NotBlank(message = "新密码不能为空")
    private String newPassword;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
