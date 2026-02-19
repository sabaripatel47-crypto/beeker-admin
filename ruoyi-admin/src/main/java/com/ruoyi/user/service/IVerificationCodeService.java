package com.ruoyi.user.service;

/**
 * 验证码服务接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface IVerificationCodeService 
{
    /**
     * 生成并发送验证码到邮箱
     * 
     * @param email 邮箱地址
     * @param type 验证码类型（register-注册，forgot-忘记密码）
     * @return 是否发送成功
     */
    boolean sendVerificationCode(String email, String type);

    /**
     * 验证验证码
     * 
     * @param email 邮箱地址
     * @param code 验证码
     * @param type 验证码类型（register-注册，forgot-忘记密码）
     * @return 是否验证成功
     */
    boolean verifyCode(String email, String code, String type);

    /**
     * 生成6位数字验证码
     * 
     * @return 验证码
     */
    String generateCode();

    /**
     * 发送邮件
     * 
     * @param email 邮箱地址
     * @param subject 邮件主题
     * @param content 邮件内容
     * @return 是否发送成功
     */
    boolean sendEmail(String email, String subject, String content);
}
