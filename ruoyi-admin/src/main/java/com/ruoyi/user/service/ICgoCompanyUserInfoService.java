package com.ruoyi.user.service;

import java.util.List;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.user.domain.CgoCompanyUserInfo;
import com.ruoyi.user.domain.dto.CompanyInfo;
import com.ruoyi.user.domain.dto.CompanyUserRegistrationDto;
import com.ruoyi.user.domain.dto.UpdatePersonalCenterDto;
import com.ruoyi.user.domain.vo.CompanyPersonalCenter;

/**
 * 企业客户用户信息Service接口
 * 
 * @author A1
 * @date 2025-01-27
 */
public interface ICgoCompanyUserInfoService 
{
    /**
     * 查询企业客户用户信息
     * 
     * @param id 企业客户用户信息主键
     * @return 企业客户用户信息
     */
    public CgoCompanyUserInfo selectCgoCompanyUserInfoById(Long id);

    /**
     * 根据用户ID查询企业客户用户信息
     * 
     * @param userId 用户唯一标识
     * @return 企业客户用户信息
     */
    public CgoCompanyUserInfo selectCgoCompanyUserInfoByUserId(String userId);

    /**
     * 根据邮箱查询企业客户用户信息
     * 
     * @param email 邮箱
     * @return 企业客户用户信息
     */
    public CgoCompanyUserInfo selectCgoCompanyUserInfoByEmail(String email);

    /**
     * 根据用户名查询企业客户用户信息
     * 
     * @param userName 用户名
     * @return 企业客户用户信息
     */
    public CgoCompanyUserInfo selectCgoCompanyUserInfoByUserName(String userName);

    /**
     * 查询企业客户用户信息列表
     * 
     * @param cgoCompanyUserInfo 企业客户用户信息
     * @return 企业客户用户信息集合
     */
    public List<CgoCompanyUserInfo> selectCgoCompanyUserInfoList(CgoCompanyUserInfo cgoCompanyUserInfo);

    /**
     * 根据企业ID查询企业客户用户信息列表
     * 
     * @param companyId 企业唯一标识
     * @return 企业客户用户信息集合
     */
    public List<CgoCompanyUserInfo> selectCgoCompanyUserInfoListByCompanyId(Long companyId);

    /**
     * 新增企业客户用户信息
     * 
     * @param cgoCompanyUserInfo 企业客户用户信息
     * @return 结果
     */
    public int insertCgoCompanyUserInfo(CgoCompanyUserInfo cgoCompanyUserInfo);

    /**
     * 修改企业客户用户信息
     * 
     * @param cgoCompanyUserInfo 企业客户用户信息
     * @return 结果
     */
    public int updateCgoCompanyUserInfo(CgoCompanyUserInfo cgoCompanyUserInfo);

    /**
     * 批量删除企业客户用户信息
     * 
     * @param ids 需要删除的企业客户用户信息主键集合
     * @return 结果
     */
    public int deleteCgoCompanyUserInfoByIds(Long[] ids);

    /**
     * 删除企业客户用户信息信息
     * 
     * @param id 企业客户用户信息主键
     * @return 结果
     */
    public int deleteCgoCompanyUserInfoById(Long id);

    /**
     * 企业用户注册
     * 
     * @param registrationDto 注册信息
     * @return 结果
     */
    public boolean registerCompanyUser(CompanyUserRegistrationDto registrationDto);

    /**
     * 检查用户名是否已存在
     * 
     * @param userName 用户名
     * @return 是否存在
     */
    public boolean checkUserNameUnique(String userName);

    /**
     * 检查邮箱是否已存在
     * 
     * @param email 邮箱
     * @return 是否存在
     */
    public boolean checkEmailUnique(String email);

    /**
     * 根据邮箱和密码验证用户登录
     * 
     * @param email 邮箱
     * @param password 密码
     * @return 用户信息
     */
    public CgoCompanyUserInfo validateUserLogin(String email, String password);

    /**
     * 更新用户状态
     * 
     * @param userId 用户ID
     * @param status 状态
     * @return 结果
     */
    public int updateUserStatus(Long userId, Long status);

    /**
     * 审核用户注册申请
     * 
     * @param id 用户ID
     * @param isPass 是否通过 1通过 0拒绝
     * @param companyInfo 企业信息（可选，用于完善企业信息）
     * @return 结果
     */
    public AjaxResult auditUserRegistration(Long id, Long isPass, CompanyInfo companyInfo, String remark);

    /**
     * 查询待审核用户列表
     * 
     * @param cgoCompanyUserInfo 查询条件
     * @return 待审核用户列表
     */
    public List<CgoCompanyUserInfo> selectPendingAuditUsers(CgoCompanyUserInfo cgoCompanyUserInfo);

    /**
     * 根据企业ID审核企业下所有用户
     * 
     * @param companyId 企业ID
     * @param isPass 是否通过 1通过 0拒绝
     * @return 结果
     */
    public boolean auditCompanyUsers(Long companyId, Long isPass);

    /**
     * 根据邮箱重置密码
     * 
     * @param email 邮箱地址
     * @param newPassword 新密码
     * @return 结果
     */
    public boolean resetPasswordByEmail(String email, String newPassword);

    /**
     * 用户中心修改密码
     *
     * @param email 邮箱地址
     * @param oldPassword 旧密码
     * @param newPassword 新密码
     * @return 结果
     */
    public boolean changePasswordByEmail(String oldPassword, String newPassword);

    /**
     * 获取用户个人中心信息
     * 
     * @return 个人中心信息
     */
    public CompanyPersonalCenter getPersonalCenterInfo();

    /**
     * 更新用户个人中心信息
     * 
     * @param updateDto 更新信息DTO
     * @return 结果
     */
    public boolean updatePersonalCenterInfo(UpdatePersonalCenterDto updateDto);

    /**
     * 模糊搜索用户
     * 支持通过用户姓名、邮箱、手机号进行模糊查询
     * 
     * @param queryParam 查询参数
     * @return 用户列表
     */
    public List<CgoCompanyUserInfo> searchUsers(CgoCompanyUserInfo queryParam);
}
