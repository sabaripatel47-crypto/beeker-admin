package com.ruoyi.user.mapper;

import java.util.List;
import java.util.Map;
import com.ruoyi.user.domain.CgoCompanyUserInfo;
import org.apache.ibatis.annotations.Param;

/**
 * 企业客户用户信息Mapper接口
 * 
 * @author A1
 * @date 2025-01-27
 */
public interface CgoCompanyUserInfoMapper 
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
     * 逻辑删除企业客户用户信息
     * 
     * @param id 企业客户用户信息主键
     * @return 结果
     */
    public int deleteCgoCompanyUserInfoById(Long id);

    /**
     * 批量逻辑删除企业客户用户信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoCompanyUserInfoByIds(Long[] ids);

    /**
     * 根据系统用户状态查询待审核用户列表
     * 
     * @return 待审核用户列表
     */
    public List<CgoCompanyUserInfo> selectPendingAuditUsersBySysUserStatus();

    /**
     * 模糊搜索用户
     * 支持通过用户姓名、邮箱、手机号进行模糊查询（OR条件）
     * 
     * @param keyword 搜索关键字
     * @return 用户列表
     */
    public List<CgoCompanyUserInfo> searchUsersByKeyword(String keyword);

    /**
     * 批量查询sys_user表中的status字段
     * 
     * @param emails 邮箱列表
     * @return 邮箱和状态的映射关系（email -> status）
     */
    public List<Map<String, String>> selectSysUserStatusByEmails(@Param("emails") List<String> emails);
}
