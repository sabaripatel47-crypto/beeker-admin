package com.ruoyi.web.controller.system;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import com.ruoyi.user.domain.CgoCompanyUserInfo;
import com.ruoyi.user.mapper.CgoCompanyUserInfoMapper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysMenu;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginBody;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.service.SysLoginService;
import com.ruoyi.framework.web.service.SysPermissionService;
import com.ruoyi.framework.web.service.TokenService;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysMenuService;
import com.ruoyi.system.mapper.SysUserMapper;

/**
 * 登录验证
 * 
 * @author ruoyi
 */
@Api(tags = "登录")
@RestController
public class SysLoginController
{
    @Autowired
    private SysLoginService loginService;

    @Autowired
    private ISysMenuService menuService;

    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private ISysConfigService configService;
    
    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private CgoCompanyUserInfoMapper cgoCompanyUserInfoMapper;

    /**
     * 登录方法
     * 
     * @param loginBody 登录信息
     * @return 结果
     */
    @ApiOperation("登录")
    @PostMapping("/login")
    public AjaxResult login(@RequestBody LoginBody loginBody)
    {
        String username = loginBody.getUsername();
        String password = loginBody.getPassword();
        String code = loginBody.getCode();
        String uuid = loginBody.getUuid();


        // 统一登录逻辑：所有用户都通过统一的登录方式
        String token = loginService.login(username, password, code, uuid);
        AjaxResult ajax = AjaxResult.success();
        HashMap<String, String> data = new HashMap<>();
        data.put("token", token);
        
        // 根据用户信息判断用户类型
        SysUser sysUser = sysUserMapper.selectUserByUserName(username);
        String userType = "personal";
        Long roleId = null;
        if (sysUser != null && sysUser.getRoles() != null && !sysUser.getRoles().isEmpty() && sysUser.getRoles().get(0) != null)
        {
            roleId = sysUser.getRoles().get(0).getRoleId();
        }

        // 优先级：admin > finance > company > personal
        if (roleId != null && (roleId == 1L || roleId == 2L))
        {
            userType = "admin";
        }
        else if (roleId != null && roleId == 3L)
        {
            userType = "finance";
        }
        else if (roleId != null && roleId == 100L)
        {
            userType = "company";
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoByEmail(sysUser.getUserName());
            if (userInfo != null && userInfo.getId() != null)
            {
                data.put("customerId", userInfo.getId().toString());
            }
        }
        else if (roleId != null && roleId == 101L)
        {
            userType = "personal";
        }
        data.put("userType", userType);

        if (sysUser != null && sysUser.getUserId() != null)
        {
            data.put("userId", sysUser.getUserId().toString());
        }

        ajax.put("data", data);

        return ajax;
    }

    /**
     * 获取用户信息
     * 
     * @return 用户信息
     */
    @GetMapping("getInfo")
    public AjaxResult getInfo()
    {
//        LoginUser loginUser = SecurityUtils.getLoginUser();
//        SysUser user = loginUser.getUser();
//
//        // 根据用户信息判断用户类型
//        String userType = "admin";
//        if (user.getDeptId() == null || user.getDeptId() < 100 || user.getDeptId() > 199) {
//            userType = "company";
//        }
//
//        // 根据用户类型处理权限
//        Set<String> roles;
//        Set<String> permissions;
//
//        if ("company".equals(userType)) {
//            // 企业用户暂时没有角色和权限
//            roles = new java.util.HashSet<>();
//            permissions = new java.util.HashSet<>();
//        } else {
//            // 管理员用户正常处理权限
//            roles = permissionService.getRolePermission(user);
//            permissions = permissionService.getMenuPermission(user);
//            if (!loginUser.getPermissions().equals(permissions))
//            {
//                loginUser.setPermissions(permissions);
//                tokenService.refreshToken(loginUser);
//            }
//        }
//
//        AjaxResult ajax = AjaxResult.success();
//        ajax.put("user", user);
//        ajax.put("roles", roles);
//        ajax.put("permissions", permissions);
//        ajax.put("userType", userType); // 返回用户类型
//        ajax.put("isDefaultModifyPwd", initPasswordIsModify(user.getPwdUpdateDate()));
//        ajax.put("isPasswordExpired", passwordIsExpiration(user.getPwdUpdateDate()));
//        return ajax;

        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();
        // 角色集合
        Set<String> roles = permissionService.getRolePermission(user);
        // 权限集合
        Set<String> permissions = permissionService.getMenuPermission(user);
        if (!loginUser.getPermissions().equals(permissions))
        {
            loginUser.setPermissions(permissions);
            tokenService.refreshToken(loginUser);
        }
        AjaxResult ajax = AjaxResult.success();
        ajax.put("user", user);
        ajax.put("roles", roles);
        ajax.put("permissions", permissions);
        ajax.put("isDefaultModifyPwd", initPasswordIsModify(user.getPwdUpdateDate()));
        ajax.put("isPasswordExpired", passwordIsExpiration(user.getPwdUpdateDate()));
        return ajax;
    }

    /**
     * 获取路由信息
     * 
     * @return 路由信息
     */
    @GetMapping("getRouters")
    public AjaxResult getRouters()
    {
//        LoginUser loginUser = SecurityUtils.getLoginUser();
//        SysUser user = loginUser.getUser();
//
//        // 根据用户信息判断用户类型
//        if (user.getDeptId() == null || user.getDeptId() < 100 || user.getDeptId() > 199) {
//            // 企业用户暂时返回空菜单
//            return AjaxResult.success(new java.util.ArrayList<>());
//        } else {
//            // 管理员用户正常处理菜单
//            Long userId = SecurityUtils.getUserId();
//            List<SysMenu> menus = menuService.selectMenuTreeByUserId(userId);
//            return AjaxResult.success(menuService.buildMenus(menus));
//        }
        Long userId = SecurityUtils.getUserId();
        List<SysMenu> menus = menuService.selectMenuTreeByUserId(userId);
        return AjaxResult.success(menuService.buildMenus(menus));
    }
    
    // 检查初始密码是否提醒修改
    public boolean initPasswordIsModify(Date pwdUpdateDate)
    {
        Integer initPasswordModify = Convert.toInt(configService.selectConfigByKey("sys.account.initPasswordModify"));
        return initPasswordModify != null && initPasswordModify == 1 && pwdUpdateDate == null;
    }

    // 检查密码是否过期
    public boolean passwordIsExpiration(Date pwdUpdateDate)
    {
        Integer passwordValidateDays = Convert.toInt(configService.selectConfigByKey("sys.account.passwordValidateDays"));
        if (passwordValidateDays != null && passwordValidateDays > 0)
        {
            if (StringUtils.isNull(pwdUpdateDate))
            {
                // 如果从未修改过初始密码，直接提醒过期
                return true;
            }
            Date nowDate = DateUtils.getNowDate();
            return DateUtils.differentDaysByMillisecond(nowDate, pwdUpdateDate) > passwordValidateDays;
        }
        return false;
    }
}
