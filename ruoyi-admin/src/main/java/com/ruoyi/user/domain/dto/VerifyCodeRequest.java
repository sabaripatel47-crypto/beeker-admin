package com.ruoyi.user.domain.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

/**
 * 验证验证码请求DTO
 * 
 * @author A1
 * @date 2025-01-24
 */
public class VerifyCodeRequest 
{
    /** 邮箱地址 */
    @NotBlank(message = "邮箱地址不能为空")
    @Email(message = "邮箱格式不正确")
    private String email;
    
    /** 验证码 */
    @NotBlank(message = "验证码不能为空")
    private String code;
    
    /** 验证码类型 */
    @NotBlank(message = "验证码类型不能为空")
    private String type; // register-注册，forgot-忘记密码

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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
