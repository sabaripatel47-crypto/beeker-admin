package com.ruoyi.user.service.impl;

import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.springframework.core.io.ClassPathResource;
import org.springframework.util.StreamUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.ruoyi.user.service.IVerificationCodeService;
import com.ruoyi.common.mail.MailSenderAdapter;

import java.nio.charset.StandardCharsets;

/**
 * 验证码服务实现类
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class VerificationCodeServiceImpl implements IVerificationCodeService 
{
    private static final Logger logger = LoggerFactory.getLogger(VerificationCodeServiceImpl.class);
    
    @Autowired
    private RedisTemplate<String, String> redisTemplate;
    
    @Autowired
    private MailSenderAdapter mailSenderAdapter;

//    @Value("${spring.mail.username}")
//    private String fromEmail;
    
    // 验证码过期时间：10分钟
    private static final int CODE_EXPIRE_TIME = 10;
    
    // 验证码长度：6位
    private static final int CODE_LENGTH = 6;
    
    // Redis key前缀
    private static final String REDIS_KEY_PREFIX = "verification_code:";

    @Override
    public boolean sendVerificationCode(String email, String type) 
    {
        try {
            // 生成验证码
            String code = generateCode();
            
            // 存储到Redis，设置过期时间
            String redisKey = REDIS_KEY_PREFIX + type + ":" + email;
            redisTemplate.opsForValue().set(redisKey, code, CODE_EXPIRE_TIME, TimeUnit.MINUTES);
            
            // 发送邮件
            String subject = getEmailSubject(type);
            String content = getEmailContent(code, type);

            boolean sendResult;

            // 使用HTML模板发送注册验证码邮件
            String html = buildRegisterHtml(code,subject);
            sendResult = mailSenderAdapter.sendHtmlMail(email, subject, html);
            
            if (sendResult) {
                logger.info("验证码发送成功，邮箱：{}，类型：{}", email, type);
                return true;
            } else {
                logger.error("验证码发送失败，邮箱：{}，类型：{}", email, type);
                return false;
            }
        } catch (Exception e) {
            logger.error("发送验证码异常，邮箱：{}，类型：{}，错误：{}", email, type, e.getMessage());
            return false;
        }
    }

    @Override
    public boolean verifyCode(String email, String code, String type) 
    {
        try {
            String redisKey = REDIS_KEY_PREFIX + type + ":" + email;
            String storedCode = redisTemplate.opsForValue().get(redisKey);
            
            if (storedCode != null && storedCode.equals(code)) {
                // 验证成功后删除验证码
                redisTemplate.delete(redisKey);
                logger.info("验证码验证成功，邮箱：{}，类型：{}", email, type);
                return true;
            } else {
                logger.warn("验证码验证失败，邮箱：{}，类型：{}，输入码：{}，存储码：{}", 
                    email, type, code, storedCode);
                return false;
            }
        } catch (Exception e) {
            logger.error("验证验证码异常，邮箱：{}，类型：{}，错误：{}", email, type, e.getMessage());
            return false;
        }
    }

    @Override
    public String generateCode() 
    {
        Random random = new Random();
        StringBuilder code = new StringBuilder();
        
        for (int i = 0; i < CODE_LENGTH; i++) {
            code.append(random.nextInt(10));
        }
        
        return code.toString();
    }

    @Override
    public boolean sendEmail(String email, String subject, String content) 
    {
        try {
            return mailSenderAdapter.sendSimpleMail(email, subject, content);
        } catch (Exception e) {
            logger.error("发送邮件失败，邮箱：{}，错误：{}", email, e.getMessage());
            return false;
        }
    }
    
    /**
     * 获取邮件主题
     */
    private String getEmailSubject(String type) 
    {
        switch (type) {
            case "register":
                return "企业用户注册";
            case "forgot":
                return "密码重置";
            default:
                return "验证码";
        }
    }
    
    /**
     * 获取邮件内容
     */
    private String getEmailContent(String code, String type) 
    {
        StringBuilder content = new StringBuilder();
        
        if ("register".equals(type)) {
            content.append("您好！\n\n");
            content.append("您正在进行企业用户注册，验证码为：").append(code).append("\n\n");
            content.append("验证码有效期为10分钟，请及时使用。\n");
            content.append("如非本人操作，请忽略此邮件。\n\n");
            content.append("此邮件为系统自动发送，请勿回复。");
        } else if ("forgot".equals(type)) {
            content.append("您好！\n\n");
            content.append("您正在申请密码重置，验证码为：").append(code).append("\n\n");
            content.append("验证码有效期为10分钟，请及时使用。\n");
            content.append("如非本人操作，请忽略此邮件。\n\n");
            content.append("此邮件为系统自动发送，请勿回复。");
        } else {
            content.append("您的验证码是：").append(code).append("\n");
            content.append("验证码有效期为10分钟，请及时使用。");
        }
        
        return content.toString();
    }

    /**
     * 构建验证码HTML内容
     * 读取 resources/html/verification.html，并替换占位符
     */
    private String buildRegisterHtml(String code,String type) {
        try {
            ClassPathResource resource = new ClassPathResource("html/verificationCode.html");
            String template = StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);
            template = template.replace("{{type}}", type);
            template = template.replace("{{code}}", code);
            return template;
        } catch (Exception e) {
            logger.error("读取注册验证码HTML模板失败，回退到文本邮件", e);
            // 回退为纯文本
            return getEmailContent(code, "register");
        }
    }
}
