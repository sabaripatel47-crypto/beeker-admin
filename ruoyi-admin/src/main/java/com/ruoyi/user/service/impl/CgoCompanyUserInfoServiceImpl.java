package com.ruoyi.user.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.system.mapper.SysRoleMapper;
import com.ruoyi.user.domain.CgoCompanyInfo;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.user.domain.dto.CompanyInfo;
import com.ruoyi.user.domain.dto.CompanyUserRegistrationDto;
import com.ruoyi.user.domain.dto.UpdatePersonalCenterDto;
import com.ruoyi.user.domain.vo.CompanyPersonalCenter;
import com.ruoyi.user.service.ICgoCompanyInfoService;
import com.ruoyi.cargo.service.INotificationService;
import com.ruoyi.common.utils.SecurityUtils;
import org.aspectj.weaver.ast.Var;
//import org.redisson.api.RLock;
//import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.user.mapper.CgoCompanyUserInfoMapper;
import com.ruoyi.user.mapper.CgoCompanyInfoMapper;
import com.ruoyi.user.domain.CgoCompanyUserInfo;
import com.ruoyi.user.service.ICgoCompanyUserInfoService;
import com.ruoyi.common.utils.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 企业客户用户信息Service业务层处理
 * 
 * @author A1
 * @date 2025-01-27
 */
@Service
public class CgoCompanyUserInfoServiceImpl implements ICgoCompanyUserInfoService 
{
    private static final Logger logger = LoggerFactory.getLogger(CgoCompanyUserInfoServiceImpl.class);
    @Autowired
    private CgoCompanyUserInfoMapper cgoCompanyUserInfoMapper;

    @Autowired
    private ICgoCompanyInfoService cgoCompanyInfoService;

    @Autowired
    private INotificationService notificationService;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private CgoCompanyInfoMapper cgoCompanyInfoMapper;

    @Autowired
    private SysRoleMapper sysRoleMapper;


    // 至少8位，包含大小写字母、数字、特殊字符
    private static final String PASSWORD_PATTERN = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[\\W_]).{8,}$";

    private static final Pattern pattern = Pattern.compile(PASSWORD_PATTERN);

    /**
     * 验证密码强度
     * @param password
     * @return
     */
    public static boolean isStrongPassword(String password) {
        return pattern.matcher(password).matches();
    }

    /**
     * 查询企业客户用户信息
     * 
     * @param id 企业客户用户信息主键
     * @return 企业客户用户信息
     */
    @Override
    public CgoCompanyUserInfo selectCgoCompanyUserInfoById(Long id)
    {
        return cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoById(id);
    }

    /**
     * 根据用户ID查询企业客户用户信息
     * 
     * @param userId 用户唯一标识
     * @return 企业客户用户信息
     */
    @Override
    public CgoCompanyUserInfo selectCgoCompanyUserInfoByUserId(String userId)
    {
        return cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoByUserId(userId);
    }

    /**
     * 根据邮箱查询企业客户用户信息
     * 
     * @param email 邮箱
     * @return 企业客户用户信息
     */
    @Override
    public CgoCompanyUserInfo selectCgoCompanyUserInfoByEmail(String email)
    {
        return cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoByEmail(email);
    }

    /**
     * 根据用户名查询企业客户用户信息
     * 
     * @param userName 用户名
     * @return 企业客户用户信息
     */
    @Override
    public CgoCompanyUserInfo selectCgoCompanyUserInfoByUserName(String userName)
    {
        return cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoByUserName(userName);
    }

    /**
     * 查询企业客户用户信息列表
     * 使用批量查询优化性能，避免N+1查询问题
     * 
     * @param cgoCompanyUserInfo 企业客户用户信息
     * @return 企业客户用户信息
     */
    @Override
    public List<CgoCompanyUserInfo> selectCgoCompanyUserInfoList(CgoCompanyUserInfo cgoCompanyUserInfo)
    {
        // 先查询基础用户列表
        List<CgoCompanyUserInfo> list = cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoList(cgoCompanyUserInfo);
        
        // 使用批量查询优化性能，避免N+1查询问题
        if (list != null && !list.isEmpty()) {
            // 收集所有需要查询的email和companyId
            List<String> emails = new ArrayList<>();
            List<Long> companyIds = new ArrayList<>();
            for (CgoCompanyUserInfo userInfo : list) {
                if (userInfo.getEmail() != null && !userInfo.getEmail().isEmpty()) {
                    emails.add(userInfo.getEmail());
                }
                if (userInfo.getCompanyId() != null) {
                    companyIds.add(userInfo.getCompanyId());
                }
            }
            
            // 批量查询sys_user的status
            Map<String, String> statusMap = new HashMap<>();
            if (!emails.isEmpty()) {
                List<Map<String, String>> statusList = cgoCompanyUserInfoMapper.selectSysUserStatusByEmails(emails);
                if (statusList != null) {
                    for (Map<String, String> statusItem : statusList) {
                        String email = statusItem.get("email");
                        String status = statusItem.get("status");
                        if (email != null && status != null) {
                            statusMap.put(email, status);
                        }
                    }
                }
            }
            
            // 批量查询企业信息
            Map<Long, CgoCompanyInfo> companyInfoMap = new HashMap<>();
            if (!companyIds.isEmpty()) {
                List<CgoCompanyInfo> companyInfoList = cgoCompanyInfoMapper.selectCgoCompanyInfoByCompanyIds(companyIds);
                if (companyInfoList != null) {
                    for (CgoCompanyInfo companyInfo : companyInfoList) {
                        companyInfoMap.put(companyInfo.getId(), companyInfo);
                    }
                }
            }
            
            // 将关联数据填充到对应的用户对象中
            for (CgoCompanyUserInfo userInfo : list) {
                // 设置status
                if (userInfo.getEmail() != null && statusMap.containsKey(userInfo.getEmail())) {
                    userInfo.setStatus(statusMap.get(userInfo.getEmail()));
                }
                // 设置企业信息
                if (userInfo.getCompanyId() != null && companyInfoMap.containsKey(userInfo.getCompanyId())) {
                    userInfo.setCompanyInfo(companyInfoMap.get(userInfo.getCompanyId()));
                }
            }
        }
        
        return list;
    }

    /**
     * 根据企业ID查询企业客户用户信息列表
     * 
     * @param companyId 企业唯一标识
     * @return 企业客户用户信息集合
     */
    @Override
    public List<CgoCompanyUserInfo> selectCgoCompanyUserInfoListByCompanyId(Long companyId)
    {
        return cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoListByCompanyId(companyId);
    }

    /**
     * 新增企业客户用户信息
     * 
     * @param cgoCompanyUserInfo 企业客户用户信息
     * @return 结果
     */
    @Override
    public int insertCgoCompanyUserInfo(CgoCompanyUserInfo cgoCompanyUserInfo)
    {
        // 1. 检查邮箱是否已存在，每个个人邮箱只能注册一次
        if (checkEmailUnique(cgoCompanyUserInfo.getEmail())) {
            throw new RuntimeException("邮箱已存在");
        }

        // 生成用户ID，生成用户密码
        cgoCompanyUserInfo.setPassword(SecurityUtils.encryptPassword(cgoCompanyUserInfo.getPassword()));

        //向系统用户表中插入用户信息
        SysUser sysUser = new SysUser();
        sysUser.setNickName(cgoCompanyUserInfo.getUserName());
        sysUser.setUserName(cgoCompanyUserInfo.getEmail());
        sysUser.setEmail(cgoCompanyUserInfo.getEmail());
        sysUser.setPhonenumber(cgoCompanyUserInfo.getPhone());
        sysUser.setPassword(cgoCompanyUserInfo.getPassword());
        sysUser.setStatus("0");
        sysUser.setDelFlag("0");
        sysUser.setCreateTime(DateUtils.getNowDate());
        sysUser.setCreateBy(SecurityUtils.getUsername());
        sysUser.setRoleId(100L);
        sysUserMapper.insertUser(sysUser);

        cgoCompanyUserInfo.setCreateTime(DateUtils.getNowDate());

        //向企业用户表中插入新增用户信息
        int result = cgoCompanyUserInfoMapper.insertCgoCompanyUserInfo(cgoCompanyUserInfo);

        //发送邮件通知给用户
        if(result > 0){
            CgoCompanyInfo companyInfo = cgoCompanyInfoService.selectCgoCompanyInfoById(cgoCompanyUserInfo.getCompanyId());
            notificationService.sendCompanyApprovedNotificationToUser(cgoCompanyUserInfo, companyInfo);
        }
        return result;
    }

    /**
     * 修改企业客户用户信息
     * 
     * @param cgoCompanyUserInfo 企业客户用户信息
     * @return 结果
     */
    @Override
    @Transactional
    public int updateCgoCompanyUserInfo(CgoCompanyUserInfo cgoCompanyUserInfo)
    {
        cgoCompanyUserInfo.setUpdateTime(DateUtils.getNowDate());
        int result = cgoCompanyUserInfoMapper.updateCgoCompanyUserInfo(cgoCompanyUserInfo);
        
        return result;
    }

    /**
     * 批量删除企业客户用户信息
     * 
     * @param ids 需要删除的企业客户用户信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoCompanyUserInfoByIds(Long[] ids)
    {
        return cgoCompanyUserInfoMapper.deleteCgoCompanyUserInfoByIds(ids);
    }

    /**
     * 删除企业客户用户信息信息
     * 
     * @param id 企业客户用户信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoCompanyUserInfoById(Long id)
    {
        return cgoCompanyUserInfoMapper.deleteCgoCompanyUserInfoById(id);
    }

    /**
     * 企业用户注册
     * 
     * @param registrationDto 注册信息
     * @return 结果
     */
    @Override
    @Transactional
    public boolean registerCompanyUser(CompanyUserRegistrationDto registrationDto)
    {

        // 1. 检查邮箱是否已存在，每个个人邮箱只能注册一次
        if (checkEmailUnique(registrationDto.getEmail())) {
            throw new RuntimeException("邮箱已存在");
        }

        // 密码强度校验
        if(!isStrongPassword(registrationDto.getPassword())){
            throw new RuntimeException("密码强度不足");
        }
        try {
            // 2. 检查企业是否已存在（根据公司名称和联系邮箱）
            CgoCompanyInfo existingCompany = cgoCompanyInfoService.selectCgoCompanyInfoByCompanyName(
                registrationDto.getCompanyName());
            
            Long companyId;
            if (existingCompany == null) {
                // 3. 创建新企业信息
                CgoCompanyInfo companyInfo = new CgoCompanyInfo();
                BeanUtil.copyProperties(registrationDto,companyInfo);
                companyInfo.setIsDeleted(0L);
                companyInfo.setCreateTime(DateUtils.getNowDate());
                
                cgoCompanyInfoService.insertCgoCompanyInfo(companyInfo);

                companyId = companyInfo.getId();
            }else{
                companyId = existingCompany.getId();
            }

            // 4. 创建用户信息
            CgoCompanyUserInfo userInfo = new CgoCompanyUserInfo();
            userInfo.setCompanyId(companyId);

            BeanUtil.copyProperties(registrationDto,userInfo);

            String encryptPassword = SecurityUtils.encryptPassword(registrationDto.getPassword());

            userInfo.setPassword(encryptPassword); // 密码加密
            userInfo.setCreateTime(DateUtils.getNowDate());
            userInfo.setIsDeleted(0);

            boolean result = cgoCompanyUserInfoMapper.insertCgoCompanyUserInfo(userInfo) > 0;

            //系统用户表中存一份，实现登录
            SysUser sysUser = new SysUser();
            sysUser.setUserName(userInfo.getEmail());
            sysUser.setNickName(userInfo.getUserName());
            sysUser.setPassword(encryptPassword);
            sysUser.setEmail(userInfo.getEmail());
            sysUser.setPhonenumber(userInfo.getPhone());

            // 新注册用户状态设为2（未审核）
            sysUser.setStatus("2");
            sysUser.setDelFlag("0");

            //将新注册用户数据放到系统用户表
            sysUserMapper.insertUser(sysUser);

            //获取用户id
            SysUser sysUserForUserId = sysUserMapper.selectUserByUserName(sysUser.getUserName());

            //关联用户角色,企业用户角色id为100
            Long[] longs = new Long[]{100L};
            userService.insertUserAuth(sysUserForUserId.getUserId(), longs);
            
            if (result) {
                // 发送注册通知给管理员
                CgoCompanyInfo companyInfo = cgoCompanyInfoService.selectCgoCompanyInfoById(companyId);
                notificationService.sendCompanyRegistrationNotificationToAdmin(companyInfo, userInfo);
            }
            
            return result;
        } catch (Exception e) {
            throw new RuntimeException("注册失败");
        }
    }

    /**
     * 检查用户名是否已存在
     * 
     * @param userName 用户名
     * @return 是否存在
     */
    @Override
    public boolean checkUserNameUnique(String userName)
    {
        CgoCompanyUserInfo userInfo = cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoByUserName(userName);
        return userInfo != null;
    }

    /**
     * 检查邮箱是否已存在
     * 
     * @param email 邮箱
     * @return 是否存在
     */
    @Override
    public boolean checkEmailUnique(String email)
    {
        CgoCompanyUserInfo userInfo = cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoByEmail(email);
        return userInfo != null;
    }

    /**
     * 根据邮箱和密码验证用户登录
     * 
     * @param email 邮箱
     * @param password 密码
     * @return 用户信息
     */
    @Override
    public CgoCompanyUserInfo validateUserLogin(String email, String password)
    {
        CgoCompanyUserInfo userInfo = cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoByEmail(email);
        if (userInfo != null && SecurityUtils.matchesPassword(password, userInfo.getPassword())) {
            return userInfo;
        }
        return null;
    }

    /**
     * 更新用户状态
     * 
     * @param userId 用户ID
     * @param status 状态
     * @return 结果
     */
    @Override
    @Transactional
    public int updateUserStatus(Long userId, Long status)
    {
        CgoCompanyUserInfo userInfo = cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoById(userId);
        SysUser sysUser = sysUserMapper.selectUserByUserName(userInfo.getEmail());
        if (sysUser != null) {
//            // 状态映射：0正常，1禁用，2未审核，3审核失败
//            String sysUserStatus = status == 1L ? "0" : "1"; // 1正常 -> 0正常，其他 -> 1禁用
            sysUserMapper.updateUserStatus(sysUser.getUserId(), status.toString());
        }
        
        int result = 1; // 假设更新成功
        
        return result;
    }

    /**
     * 校验公司金额部分是否合法
     *
     * @param cgoCompanyInfo 公司信息
     * @return true/false
     */
    public boolean checkCompanyBigDecimal(CompanyInfo cgoCompanyInfo) {

        // 校验 fixedPrice 不能为负数
        if (cgoCompanyInfo.getFixedPrice() != null && cgoCompanyInfo.getFixedPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("固定价格不能为负数");
        }

        // 校验 creditLine 不能为负数
        if (cgoCompanyInfo.getCreditLine() != null && cgoCompanyInfo.getCreditLine().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("信用额度不能为负数");
        }

        // 校验 utilizedCreditLine 不能为负数
        if (cgoCompanyInfo.getUtilizedCredit() != null && cgoCompanyInfo.getUtilizedCredit().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("已使用信用额度不能为负数");
        }
        return true;
    }

    /**
     * 审核用户注册申请
     * 
     * @param id 用户ID
     * @param isPass 是否通过 1通过 0拒绝
     * @param companyInfo 企业信息（可选，用于完善企业信息）
     * @return 结果
     */
    @Override
    @Transactional
    public AjaxResult auditUserRegistration(Long id, Long isPass, CompanyInfo companyInfo, String remark)
    {
        // 检查金额部分
        checkCompanyBigDecimal(companyInfo);

        // 1. 获取用户信息
        CgoCompanyUserInfo updatedUser = cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoById(id);
        if (updatedUser == null) {
//                return AjaxResult.error("用户不存在");
            throw new RuntimeException("用户不存在");
        }
        try {
            // 2. 更新系统用户状态
            SysUser sysUser = sysUserMapper.selectUserByUserName(updatedUser.getEmail());
            if (sysUser != null) {
                if(!sysUser.getStatus().equals("2")) return AjaxResult.error("用户已审核");
                // 状态映射：0正常，1禁用，2未审核，3审核失败
                String sysUserStatus = isPass == 1L ? "0" : "3"; // 1通过 -> 0正常，0拒绝 -> 3审核失败
                sysUserMapper.updateUserStatus(sysUser.getUserId(), sysUserStatus);
            }
            
            // 3. 获取企业信息
            CgoCompanyInfo existingCompanyInfo = cgoCompanyInfoService.selectCgoCompanyInfoById(updatedUser.getCompanyId());
            
            // 4. 如果提供了企业信息，则完善企业信息
            if (companyInfo != null) {
                updateCompanyInfoFromAudit(existingCompanyInfo, companyInfo);
            }

            boolean status = (isPass == 1L);
            
            // 5. 发送审核结果通知
            notificationService.sendAuditResultNotificationToUser(updatedUser, existingCompanyInfo, status, remark);
            
            return AjaxResult.success("审核成功");
        } catch (Exception e) {
            throw new RuntimeException("审核失败");
        }
    }

    /**
     * 从审核信息中更新企业信息
     * 
     * @param existingCompanyInfo 现有企业信息
     * @param companyInfo 审核时提供的企业信息
     */
    private void updateCompanyInfoFromAudit(CgoCompanyInfo existingCompanyInfo, Object companyInfo) {
        try {
            // 使用反射获取CompanyInfo对象的字段值
            java.lang.reflect.Field[] fields = companyInfo.getClass().getDeclaredFields();
            
            for (java.lang.reflect.Field field : fields) {
                field.setAccessible(true);
                Object value = field.get(companyInfo);
                
                if (value != null) {
                    String fieldName = field.getName();
                    
                    // 根据字段名设置对应的企业信息字段
                    switch (fieldName) {
                        case "paymentDays":
                            existingCompanyInfo.setPaymentDays((String) value);
                            break;
                        case "creditLine":
                            existingCompanyInfo.setCreditLine((java.math.BigDecimal) value);
                            break;
                        case "utilizedCredit":
                            existingCompanyInfo.setUtilizedCreditLine((java.math.BigDecimal) value);
                            break;
                        case "remainingCreditLine":
                            existingCompanyInfo.setRemainingCreditLine((java.math.BigDecimal) value);
                            break;
                        case "fixedPrice":
                            existingCompanyInfo.setFixedPrice((java.math.BigDecimal) value);
                            break;
                        case "clientRating":
                            existingCompanyInfo.setClientRating((String) value);
                            break;
                        case "isApi":
                            existingCompanyInfo.setIsApi((Long) value);
                            break;
                    }
                }
            }
            
            // 如果信用额度上限和已使用信用额度都设置了，计算剩余信用额度
            if (existingCompanyInfo.getCreditLine() != null && existingCompanyInfo.getUtilizedCreditLine() != null) {
                java.math.BigDecimal remaining = existingCompanyInfo.getCreditLine().subtract(existingCompanyInfo.getUtilizedCreditLine());
                existingCompanyInfo.setRemainingCreditLine(remaining);
            }
            
            // 更新企业信息到数据库
            cgoCompanyInfoService.updateCgoCompanyInfo(existingCompanyInfo);
            
        } catch (Exception e) {
            throw new RuntimeException("更新企业信息失败: " + e.getMessage());
        }
    }

    /**
     * 查询待审核用户列表
     * 
     * @param cgoCompanyUserInfo 查询条件
     * @return 待审核用户列表
     */
    @Override
    public List<CgoCompanyUserInfo> selectPendingAuditUsers(CgoCompanyUserInfo cgoCompanyUserInfo)
    {
        // 由于cgo_company_user_info表的status字段已被删除，
        // 现在需要通过sys_user表的状态来查询待审核用户（状态为2）
        // 这里需要修改Mapper来实现联表查询
        return cgoCompanyUserInfoMapper.selectPendingAuditUsersBySysUserStatus();
    }

    /**
     * 根据企业ID审核企业下所有用户
     * 
     * @param companyId 企业ID
     * @param isPass 是否通过 1通过 0拒绝
     * @return 结果
     */
    @Override
    @Transactional
    public boolean auditCompanyUsers(Long companyId, Long isPass)
    {
        try {
            // 1. 查询企业下所有用户
            List<CgoCompanyUserInfo> users = cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoListByCompanyId(companyId);
            
            // 2. 批量更新系统用户状态
            for (CgoCompanyUserInfo user : users) {
                // 更新系统用户状态
                SysUser sysUser = sysUserMapper.selectUserByUserName(user.getEmail());
                if (sysUser != null) {
                    // 状态映射：0正常，1禁用，2未审核，3审核失败
                    String sysUserStatus = isPass == 1L ? "0" : "3"; // 1通过 -> 0正常，0拒绝 -> 3审核失败
                    sysUserMapper.updateUserStatus(sysUser.getUserId(), sysUserStatus);
                }
            }
            
            // 3. 获取企业信息并发送通知
            CgoCompanyInfo companyInfo = cgoCompanyInfoService.selectCgoCompanyInfoById(companyId);

            notificationService.sendCompanyAuditResultNotification(companyInfo, isPass);
            
            return true;
        } catch (Exception e) {
            throw new RuntimeException("批量审核失败: " + e.getMessage());
        }
    }

    /**
     * 根据邮箱重置密码
     * 
     * @param email 邮箱地址
     * @param newPassword 新密码
     * @return 结果
     */
    @Override
    public boolean resetPasswordByEmail(String email, String newPassword)
    {
        // 1. 根据邮箱查找用户信息
        CgoCompanyUserInfo userInfo = cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoByEmail(email);
        if (userInfo == null) {
            throw new RuntimeException("用户不存在");
        }

        // 密码强度校验
        if (!isStrongPassword(newPassword)) {
            throw new RuntimeException("密码强度不足");
        }

        try {
            String encryptPassword = SecurityUtils.encryptPassword(newPassword);

            // 2. 更新密码
            userInfo.setPassword(encryptPassword);
            userInfo.setUpdateTime(DateUtils.getNowDate());
            
            int result = cgoCompanyUserInfoMapper.updateCgoCompanyUserInfo(userInfo);
            
            if (result > 0) {
                // 3. 同时更新系统用户表的密码
                SysUser sysUser = sysUserMapper.selectUserByUserName(email);
                if (sysUser != null) {
                    sysUser.setPassword(encryptPassword);
                    sysUserMapper.updateUser(sysUser);
                }
                
                logger.info("用户密码重置成功，邮箱：{}", email);
                return true;
            } else {
                logger.error("用户密码重置失败，邮箱：{}", email);
                return false;
            }
        } catch (Exception e) {
            logger.error("重置密码异常，邮箱：{}，错误：{}", email, e.getMessage());
            throw new RuntimeException("密码重置失败: " + e.getMessage());
        }
    }

    @Override
    public boolean changePasswordByEmail(String oldPassword, String newPassword) {
        // 获取当前登录用户
        Long userId = SecurityUtils.getLoginUser().getUser().getUserId();
        SysUser sysUser = sysUserMapper.selectUserById(userId);

        //匹配旧密码是否正确
        if(!SecurityUtils.matchesPassword(oldPassword, sysUser.getPassword())){
            throw new RuntimeException("原密码错误");
        };

        // 密码强度校验
        if (!isStrongPassword(newPassword)) {
            throw new RuntimeException("密码强度不足");
        }
        try {
            String encryptPassword = SecurityUtils.encryptPassword(newPassword);

            // 更新系统用户表密码
            sysUser.setPassword(encryptPassword);
            sysUserMapper.updateUser(sysUser);

            //如果是企业用户
            if(isCompany(SecurityUtils.getLoginUser().getUser())){
                // 1. 根据邮箱查找用户信息
                CgoCompanyUserInfo userInfo = cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoByEmail(sysUser.getUserName());
                if (userInfo == null && isCompany(SecurityUtils.getLoginUser().getUser())) {
                    throw new RuntimeException("企业用户不存在");
                }

                // 2. 更新企业用户表密码
                userInfo.setPassword(encryptPassword);
                userInfo.setUpdateTime(DateUtils.getNowDate());

                int result = cgoCompanyUserInfoMapper.updateCgoCompanyUserInfo(userInfo);
                if (result > 0) {
                    logger.info("用户密码修改成功");
                    return true;
                } else {
                    logger.error("用户密码修改失败");
                    return false;
                }
            }
        } catch (Exception e) {
            logger.error("修改密码异常：", e);
            throw new RuntimeException("密码重置失败");
        }
        return true;
    }

    /**
     * 检查用户是否为企业用户
     *
     * @param user 用户信息
     * @return 是否为企业用户
     */
    private boolean isCompany(SysUser user)
    {
        List<SysRole> userRoles = sysRoleMapper.selectRolePermissionByUserId(user.getUserId());
        return userRoles.stream().anyMatch(role -> "company".equals(role.getRoleKey()));
    }

    /**
     * 获取用户个人中心信息
     * 
     * @return 个人中心信息
     */
    @Override
    public CompanyPersonalCenter getPersonalCenterInfo()
    {
        try {
            Long roleId = null;
            if (SecurityUtils.getLoginUser() != null
                && SecurityUtils.getLoginUser().getUser() != null
                && SecurityUtils.getLoginUser().getUser().getRoles() != null
                && !SecurityUtils.getLoginUser().getUser().getRoles().isEmpty()
                && SecurityUtils.getLoginUser().getUser().getRoles().get(0) != null)
            {
                roleId = SecurityUtils.getLoginUser().getUser().getRoles().get(0).getRoleId();
            }
            //构建返回对象
            CompanyPersonalCenter personalCenter = new CompanyPersonalCenter();

            //获取当前登录用户
            SysUser sysUser = sysUserMapper.selectUserByUserName(SecurityUtils.getUsername());
            if (sysUser == null)
            {
                throw new RuntimeException("用户信息不存在");
            }

            if (roleId != null && roleId == 100L){
                // 获取当前登录用户
                String currentUserName = SecurityUtils.getUsername();

                // 1. 从cgo_company_user_info表中查询用户信息
                CgoCompanyUserInfo companyUserInfo = cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoByUserName(currentUserName);
                if (companyUserInfo == null) {
                    throw new RuntimeException("用户信息不存在");
                }

                // 2. 从cgo_company_info表中查询企业名称
                CgoCompanyInfo companyInfo = cgoCompanyInfoService.selectCgoCompanyInfoById(companyUserInfo.getCompanyId());

                // 3. 从sys_user表中查询头像信息（通过email匹配userName）
                personalCenter.setUserName(companyUserInfo.getUserName());
                personalCenter.setPhone(companyUserInfo.getPhone());
                personalCenter.setName(companyUserInfo.getName());
                personalCenter.setEmail(companyUserInfo.getEmail());
                personalCenter.setCompanyName(companyInfo != null ? companyInfo.getCompanyName() : "");
                personalCenter.setAvatar(sysUser != null ? sysUser.getAvatar() : "");

                return personalCenter;
            }else{
                personalCenter.setEmail(sysUser.getEmail());
                personalCenter.setName(sysUser.getUserName());
                personalCenter.setAvatar(sysUser.getAvatar());
                personalCenter.setPhone(sysUser.getPhonenumber());
                personalCenter.setUserName(sysUser.getNickName());
                if (roleId != null && (roleId == 1L || roleId == 2L)){
                    personalCenter.setCompanyName("beeker管理员");
                }else if (roleId != null && roleId == 3L){
                    personalCenter.setCompanyName("系统财务员");
                }else if (roleId != null && roleId == 101L){
                    personalCenter.setCompanyName("个人用户");
                }else{
                    personalCenter.setCompanyName("个人用户");
                }
                return personalCenter;
            }
        } catch (Exception e) {
            logger.error("获取个人中心信息失败：{}", e.getMessage());
            throw new RuntimeException("获取个人中心信息失败: " + e.getMessage());
        }
    }

    /**
     * 更新用户个人中心信息
     * 只更新前端传入的字段，支持部分字段更新
     * 
     * @param updateDto 更新信息DTO
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updatePersonalCenterInfo(UpdatePersonalCenterDto updateDto)
    {
        // 获取当前登录用户
        Long userId = SecurityUtils.getLoginUser().getUser().getUserId();
        SysUser sysUser = sysUserMapper.selectUserById(userId);
        String currentUserName = sysUser.getUserName();

        // 标记是否有需要更新的字段
        boolean hasUpdate = false;
        String encryptPassword = null;

        try {
            // 1. 处理密码更新（只有当新密码不为空时才更新）
            if (updateDto.getNewPassword() != null && !updateDto.getNewPassword().trim().isEmpty()) {
                // 密码强度校验
                if (!isStrongPassword(updateDto.getNewPassword())) {
                    throw new RuntimeException("密码强度不足");
                }

                // 验证旧密码（旧密码不能为空）
                if (updateDto.getOldPassword() == null || updateDto.getOldPassword().trim().isEmpty()) {
                    throw new RuntimeException("修改密码需要提供原密码");
                }

                // 匹配旧密码是否正确
                if (!SecurityUtils.matchesPassword(updateDto.getOldPassword(), sysUser.getPassword())) {
                    throw new RuntimeException("原密码错误");
                }

                // 匹配新旧密码是否一致
                if (updateDto.getOldPassword().equals(updateDto.getNewPassword())) {
                    throw new RuntimeException("新密码与旧密码相同");
                }

                // 加密新密码
                encryptPassword = SecurityUtils.encryptPassword(updateDto.getNewPassword());
                sysUser.setPassword(encryptPassword);
                hasUpdate = true;
            }

            // 2. 处理用户名更新（只有当用户名不为空时才更新）
            if (updateDto.getUserName() != null && !updateDto.getUserName().trim().isEmpty()) {
                sysUser.setNickName(updateDto.getUserName());
                hasUpdate = true;
            }

            // 3. 处理电话更新（只有当电话不为空时才更新）
            if (updateDto.getPhone() != null && !updateDto.getPhone().trim().isEmpty()) {
                sysUser.setPhonenumber(updateDto.getPhone());
                hasUpdate = true;
            }

            // 4. 如果没有需要更新的字段，直接返回
            if (!hasUpdate) {
                logger.warn("没有需要更新的字段，用户：{}", currentUserName);
                return true;
            }

            // 5. 更新sys_user表
            int result = sysUserMapper.updateUser(sysUser);
            if (result <= 0) {
                logger.error("更新个人中心信息失败，用户：{}", currentUserName);
                return false;
            }
            logger.info("更新sys_user表成功，用户：{}", currentUserName);

            // 6. 如果是企业用户，同时更新cgo_company_user_info表
            if (isCompany(sysUser)) {
                // 从cgo_company_user_info表中查询用户信息
                CgoCompanyUserInfo companyUserInfo = cgoCompanyUserInfoMapper.selectCgoCompanyUserInfoByUserName(currentUserName);
                if (companyUserInfo == null) {
                    throw new RuntimeException("用户信息不存在");
                }

                // 只更新传入的字段
                if (updateDto.getUserName() != null && !updateDto.getUserName().trim().isEmpty()) {
                    companyUserInfo.setUserName(updateDto.getUserName());
                }
                if (updateDto.getPhone() != null && !updateDto.getPhone().trim().isEmpty()) {
                    companyUserInfo.setPhone(updateDto.getPhone());
                }
                if (encryptPassword != null) {
                    companyUserInfo.setPassword(encryptPassword);
                }
                companyUserInfo.setUpdateTime(DateUtils.getNowDate());

                int resultCompany = cgoCompanyUserInfoMapper.updateCgoCompanyUserInfo(companyUserInfo);
                if (resultCompany <= 0) {
                    logger.error("更新cgo_company_user_info表失败，用户：{}", currentUserName);
                    return false;
                }
                logger.info("更新cgo_company_user_info表成功，用户：{}", currentUserName);
            }

            return true;
        } catch (Exception e) {
            logger.error("更新个人中心信息异常，错误：{}", e.getMessage());
            throw new RuntimeException("更新个人中心信息失败: " + e.getMessage());
        }
    }

    /**
     * 模糊搜索用户
     * 支持通过用户姓名、邮箱、手机号进行模糊查询
     * 
     * @param queryParam 查询参数
     * @return 用户列表
     */
    @Override
    public List<CgoCompanyUserInfo> searchUsers(CgoCompanyUserInfo queryParam)
    {
        // 提取关键字（name、email、phone三个字段任一都可以作为关键字）
        String keyword = null;
        if (queryParam.getName() != null && !queryParam.getName().trim().isEmpty()) {
            keyword = queryParam.getName().trim();
        } else if (queryParam.getEmail() != null && !queryParam.getEmail().trim().isEmpty()) {
            keyword = queryParam.getEmail().trim();
        } else if (queryParam.getPhone() != null && !queryParam.getPhone().trim().isEmpty()) {
            keyword = queryParam.getPhone().trim();
        }
        
        return cgoCompanyUserInfoMapper.searchUsersByKeyword(keyword);
    }
}
