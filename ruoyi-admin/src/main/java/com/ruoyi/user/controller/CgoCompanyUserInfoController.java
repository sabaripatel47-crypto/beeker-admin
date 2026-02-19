package com.ruoyi.user.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.user.domain.dto.*;
import com.ruoyi.user.domain.vo.CompanyPersonalCenter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.user.domain.CgoCompanyUserInfo;
import com.ruoyi.user.service.IVerificationCodeService;
import com.ruoyi.user.service.ICgoCompanyUserInfoService;
import com.ruoyi.user.domain.CgoCompanyInfo;
import com.ruoyi.user.service.ICgoCompanyInfoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 企业客户用户信息Controller
 * 
 * @author A1
 * @date 2025-01-27
 */
@Api(tags = "企业客户用户信息管理")
@RestController
@RequestMapping("/customer/companyUser")
public class CgoCompanyUserInfoController extends BaseController
{
    @Autowired
    private ICgoCompanyUserInfoService cgoCompanyUserInfoService;
    
    @Autowired
    private IVerificationCodeService verificationCodeService;
    
    @Autowired
    private ICgoCompanyInfoService cgoCompanyInfoService;
    

    /**
     * 查询企业客户用户信息列表
     */
    @ApiOperation("查询企业客户用户信息列表")
    @PreAuthorize("@ss.hasPermi('customer:companyUser:list')")
    @GetMapping("/list")
    public AjaxResult list(CgoCompanyUserInfo cgoCompanyUserInfo)
    {
        try {
            startPage();
            List<CgoCompanyUserInfo> list = cgoCompanyUserInfoService.selectCgoCompanyUserInfoList(cgoCompanyUserInfo);
            return success(getDataTable(list));
        } catch (Exception e) {
            return error("查询企业客户用户信息列表失败" + e.getMessage());
        }
    }

    /**
     * 导出企业客户用户信息列表
     */
    @ApiOperation("导出企业客户用户信息列表")
    @PreAuthorize("@ss.hasPermi('customer:companyUser:export')")
    @Log(title = "企业客户用户信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoCompanyUserInfo cgoCompanyUserInfo)
    {
        try {
            List<CgoCompanyUserInfo> list = cgoCompanyUserInfoService.selectCgoCompanyUserInfoList(cgoCompanyUserInfo);
            ExcelUtil<CgoCompanyUserInfo> util = new ExcelUtil<CgoCompanyUserInfo>(CgoCompanyUserInfo.class);
            util.exportExcel(response, list, "企业客户用户信息数据");
        } catch (Exception e) {
            // 导出操作在响应流中进行，无法返回标准AjaxResult
            // 异常处理由框架全局异常处理器完成
            throw new RuntimeException("导出企业客户用户信息失败" + e.getMessage());
        }
    }

    /**
     * 获取企业客户用户信息详细信息
     */
    @ApiOperation("获取企业客户用户信息详细信息")
    @PreAuthorize("@ss.hasPermi('customer:companyUser:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoCompanyUserInfoService.selectCgoCompanyUserInfoById(id));
        } catch (Exception e) {
            return error("获取企业客户用户信息失败" + e.getMessage());
        }
    }

    /**
     * 新增企业客户用户信息
     */
    @ApiOperation("新增企业客户用户信息")
    @PreAuthorize("@ss.hasPermi('customer:companyUser:add')")
    @Log(title = "企业客户用户信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoCompanyUserInfo cgoCompanyUserInfo)
    {
        try {
            return toAjax(cgoCompanyUserInfoService.insertCgoCompanyUserInfo(cgoCompanyUserInfo));
        } catch (Exception e) {
            return error("新增企业客户用户信息失败" + e.getMessage());
        }
    }

    /**
     * 修改企业客户用户信息
     */
    @ApiOperation("修改企业客户用户信息")
    @PreAuthorize("@ss.hasPermi('customer:companyUser:edit')")
    @Log(title = "企业客户用户信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoCompanyUserInfo cgoCompanyUserInfo)
    {
        try {
            return toAjax(cgoCompanyUserInfoService.updateCgoCompanyUserInfo(cgoCompanyUserInfo));
        } catch (Exception e) {
            return error("修改企业客户用户信息失败" + e.getMessage());
        }
    }

    /**
     * 删除企业客户用户信息
     */
    @ApiOperation("删除企业客户用户信息")
    @PreAuthorize("@ss.hasPermi('customer:companyUser:remove')")
    @Log(title = "企业客户用户信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoCompanyUserInfoService.deleteCgoCompanyUserInfoByIds(ids));
        } catch (Exception e) {
            return error("删除企业客户用户信息失败" + e.getMessage());
        }
    }

    /**
     * 企业用户注册（带验证码验证）
     */
    @ApiOperation("企业用户注册（带验证码验证）")
    @Anonymous
    @Log(title = "企业用户注册（带验证码验证）", businessType = BusinessType.INSERT)
    @PostMapping("/registerWithCode")
    public AjaxResult registerWithCode(@RequestBody CompanyUserRegistrationWithCodeDto registrationDto)
    {
        try {
            // 1. 先验证验证码
            boolean codeValid = verificationCodeService.verifyCode(registrationDto.getEmail(),
                registrationDto.getVerificationCode(), "register");

            if (!codeValid) {
                return error("验证码验证失败，请检查验证码是否正确或是否已过期");
            }

            // 2. 验证码验证通过后，转换为普通注册DTO进行注册
            CompanyUserRegistrationDto normalDto = new CompanyUserRegistrationDto();
            BeanUtil.copyProperties(registrationDto, normalDto);

            boolean result = cgoCompanyUserInfoService.registerCompanyUser(normalDto);
            if (result) {
                return success("注册成功，请等待管理员审核");
            } else {
                return error("注册失败");
            }
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 检查用户名是否唯一
     */
    @ApiOperation("检查用户名是否唯一")
    @GetMapping("/checkUserNameUnique/{userName}")
    public AjaxResult checkUserNameUnique(@PathVariable String userName)
    {
        try {
            boolean unique = !cgoCompanyUserInfoService.checkUserNameUnique(userName);
            return success(unique);
        } catch (Exception e) {
            return error("检查用户名唯一性失败" + e.getMessage());
        }
    }

    /**
     * 检查邮箱是否唯一
     */
    @ApiOperation("检查邮箱是否唯一")
    @GetMapping("/checkEmailUnique/{email}")
    public AjaxResult checkEmailUnique(@PathVariable String email)
    {
        try {
            boolean unique = !cgoCompanyUserInfoService.checkEmailUnique(email);
            return success(unique);
        } catch (Exception e) {
            return error("检查邮箱唯一性失败" + e.getMessage());
        }
    }

    /**
     * 忘记密码 - 发送验证码
     */
    @ApiOperation("忘记密码 - 发送验证码")
    @Anonymous
    @Log(title = "忘记密码发送验证码", businessType = BusinessType.OTHER)
    @PostMapping("/forgotPassword/sendCode")
    public AjaxResult sendForgotPasswordCode(@RequestBody SendVerificationCodeRequest request)
    {
        try {
            // 检查邮箱是否存在
            if (!cgoCompanyUserInfoService.checkEmailUnique(request.getEmail())) {
                return error("该邮箱未注册，请检查邮箱地址是否正确");
            }
            
            boolean result = verificationCodeService.sendVerificationCode(request.getEmail(), "forgot");
            if (result) {
                return success("验证码发送成功，请查收邮件");
            } else {
                return error("验证码发送失败，请稍后重试");
            }
        } catch (Exception e) {
            return error("验证码发送失败" + e.getMessage());
        }
    }

    /**
     * 忘记密码 - 重置密码
     */
    @ApiOperation("忘记密码 - 重置密码")
    @Anonymous
    @Log(title = "忘记密码重置", businessType = BusinessType.UPDATE)
    @PostMapping("/forgotPassword/reset")
    public AjaxResult resetPassword(@RequestBody ForgotPasswordRequest request)
    {
        try {
            // 重置密码
            boolean result = cgoCompanyUserInfoService.resetPasswordByEmail(
                request.getEmail(), request.getNewPassword());
            
            if (result) {
                return success("密码重置成功，请使用新密码登录");
            } else {
                return error("密码重置失败，请稍后重试");
            }
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 审核用户注册申请
     */
    @ApiOperation("审核用户注册申请")
    @PreAuthorize("@ss.hasPermi('customer:companyUser:audit')")
    @Log(title = "审核用户注册", businessType = BusinessType.UPDATE)
    @PostMapping("/audit/{id}")
    public AjaxResult auditUser(@PathVariable Long id, @RequestBody AuditRequest auditRequest)
    {
        try {
            AjaxResult result = cgoCompanyUserInfoService.auditUserRegistration(
                id, auditRequest.getIsPass(), auditRequest.getCompanyInfo(),auditRequest.getAuditRemark());
            
            if (result.isSuccess()) {
                String status = auditRequest.getIsPass() == 1L ? "通过" : "拒绝";
                return success("用户审核" + status + "成功");
            } else {
                return error("用户审核失败");
            }
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 查询待审核用户列表
     */
    @ApiOperation("查询待审核用户列表")
    @PreAuthorize("@ss.hasPermi('customer:companyUser:list')")
    @GetMapping("/pendingAudit")
    public AjaxResult getPendingAuditUsers(CgoCompanyUserInfo cgoCompanyUserInfo)
    {
        try {
            startPage();
            List<CgoCompanyUserInfo> list = cgoCompanyUserInfoService.selectPendingAuditUsers(cgoCompanyUserInfo);
            return success(getDataTable(list));
        } catch (Exception e) {
            return error("查询待审核用户列表失败" + e.getMessage());
        }
    }

    /**
     * 获取待审核用户详细信息（包括用户信息和企业信息）
     */
    @ApiOperation("获取待审核用户详细信息")
    @PreAuthorize("@ss.hasPermi('customer:companyUser:list')")
    @GetMapping("/auditDetail/{userId}")
    public AjaxResult getAuditDetail(@PathVariable Long id)
    {
        try {
            // 获取用户信息
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoById(id);
            if (userInfo == null) {
                return error("用户不存在");
            }
            
            // 获取企业信息
            CgoCompanyInfo companyInfo = cgoCompanyInfoService.selectCgoCompanyInfoById(userInfo.getCompanyId());
            
            // 构建返回数据
            java.util.Map<String, Object> result = new java.util.HashMap<>();
            result.put("userInfo", userInfo);
            result.put("companyInfo", companyInfo);
            
            return success(result);
        } catch (Exception e) {
            return error("获取审核详情失败" + e.getMessage());
        }
    }

    /**
     * 根据企业ID审核企业下所有用户
     */
    @ApiOperation("根据企业ID审核企业下所有用户")
    @PreAuthorize("@ss.hasPermi('customer:companyUser:audit')")
    @Log(title = "批量审核企业用户", businessType = BusinessType.UPDATE)
    @PostMapping("/auditCompany/{companyId}")
    public AjaxResult auditCompanyUsers(@PathVariable Long companyId, @RequestBody AuditRequest auditRequest)
    {
        try {
            boolean result = cgoCompanyUserInfoService.auditCompanyUsers(
                companyId, auditRequest.getIsPass());
            
            if (result) {
                String status = auditRequest.getIsPass() == 1L ? "通过" : "拒绝";
                return success("企业用户批量审核" + status + "成功");
            } else {
                return error("企业用户批量审核失败");
            }
        } catch (Exception e) {
            return error("企业用户批量审核失败" + e.getMessage());
        }
    }

    /**
     * 更新用户状态
     */
    @ApiOperation("更新用户状态")
    @PreAuthorize("@ss.hasPermi('customer:companyUser:edit')")
    @Log(title = "更新用户状态", businessType = BusinessType.UPDATE)
    @PutMapping("/status/{userId}")
    public AjaxResult updateUserStatus(@PathVariable Long userId, @RequestBody StatusUpdateRequest statusRequest)
    {
        try {
            int result = cgoCompanyUserInfoService.updateUserStatus(userId, statusRequest.getStatus());
            return toAjax(result);
        } catch (Exception e) {
            return error("更新用户状态失败" + e.getMessage());
        }
    }

    /**
     * 获取个人中心信息
     */
    @ApiOperation("获取个人中心信息")
    @GetMapping("/personal/center")
    public AjaxResult getPersonalCenter()
    {
        try {
            CompanyPersonalCenter personalCenter = cgoCompanyUserInfoService.getPersonalCenterInfo();
            return success(personalCenter);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 更新个人中心信息
     */
    @ApiOperation("更新个人中心信息")
    @Log(title = "更新个人中心信息", businessType = BusinessType.UPDATE)
    @PutMapping("/personal/center")
    public AjaxResult updatePersonalCenter(@RequestBody UpdatePersonalCenterDto updateDto)
    {
        try {
            boolean result = cgoCompanyUserInfoService.updatePersonalCenterInfo(updateDto);
            if (result) {
                return success("个人中心信息更新成功");
            } else {
                return error("个人中心信息更新失败");
            }
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 模糊搜索用户
     * 支持通过用户姓名、邮箱、手机号进行模糊查询
     */
    @ApiOperation("模糊搜索用户")
    @PreAuthorize("@ss.hasPermi('customer:companyUser:list')")
    @GetMapping("/search")
    public AjaxResult searchUsers(@RequestParam(value = "keyword", required = false) String keyword)
    {
        try {
            startPage();
            CgoCompanyUserInfo queryParam = new CgoCompanyUserInfo();
            // 如果传入了关键字，则设置到查询条件中
            // 注意：这里使用同一个关键字匹配name、email、phone三个字段
            if (keyword != null && !keyword.trim().isEmpty()) {
                queryParam.setName(keyword);
                queryParam.setEmail(keyword);
                queryParam.setPhone(keyword);
            }
            List<CgoCompanyUserInfo> list = cgoCompanyUserInfoService.searchUsers(queryParam);
            return success(getDataTable(list));
        } catch (Exception e) {
            return error("搜索用户失败" + e.getMessage());
        }
    }
}