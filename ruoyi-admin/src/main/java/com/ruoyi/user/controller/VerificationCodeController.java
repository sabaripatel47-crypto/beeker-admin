package com.ruoyi.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.user.domain.dto.SendVerificationCodeRequest;
import com.ruoyi.user.domain.dto.VerifyCodeRequest;
import com.ruoyi.user.service.IVerificationCodeService;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 验证码Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "验证码管理")
@RestController
@RequestMapping("/cargo/verification")
public class VerificationCodeController extends BaseController
{
    @Autowired
    private IVerificationCodeService verificationCodeService;

    /**
     * 发送验证码
     */
    @ApiOperation("发送验证码")
    @Anonymous
    @Log(title = "发送验证码", businessType = BusinessType.OTHER)
    @PostMapping("/sendCode")
    public AjaxResult sendVerificationCode(@RequestBody SendVerificationCodeRequest request)
    {
        try {
            boolean result = verificationCodeService.sendVerificationCode(request.getEmail(), request.getType());
            if (result) {
                return success("验证码发送成功，请查收邮件");
            } else {
                return error("验证码发送失败，请稍后重试");
            }
        } catch (Exception e) {
            return error("验证码发送失败：" + e.getMessage());
        }
    }

    /**
     * 验证验证码
     */
    @ApiOperation("验证验证码")
    @Anonymous
    @Log(title = "验证验证码", businessType = BusinessType.OTHER)
    @PostMapping("/verifyCode")
    public AjaxResult verifyCode(@RequestBody VerifyCodeRequest request)
    {
        try {
            boolean result = verificationCodeService.verifyCode(request.getEmail(), request.getCode(), request.getType());
            if (result) {
                return success("验证码验证成功");
            } else {
                return error("验证码验证失败，请检查验证码是否正确或是否已过期");
            }
        } catch (Exception e) {
            return error("验证码验证失败：" + e.getMessage());
        }
    }
}
