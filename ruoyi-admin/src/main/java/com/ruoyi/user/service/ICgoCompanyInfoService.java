package com.ruoyi.user.service;

import java.util.List;

import com.ruoyi.user.controller.CgoCompanyUserInfoController;
import com.ruoyi.user.domain.CgoCompanyInfo;

/**
 * 企业客户信息Service接口
 * 
 * @author A1
 * @date 2025-09-19
 */
public interface ICgoCompanyInfoService 
{
    /**
     * 查询企业客户信息
     * 
     * @param id 企业客户信息主键
     * @return 企业客户信息
     */
    public CgoCompanyInfo selectCgoCompanyInfoById(Long id);

    /**
     * 查询企业客户信息列表
     * 
     * @param cgoCompanyInfo 企业客户信息
     * @return 企业客户信息集合
     */
    public List<CgoCompanyInfo> selectCgoCompanyInfoList(CgoCompanyInfo cgoCompanyInfo);

    /**
     * 新增企业客户信息
     * 
     * @param cgoCompanyInfo 企业客户信息
     * @return 结果
     */
    public int insertCgoCompanyInfo(CgoCompanyInfo cgoCompanyInfo);

    /**
     * 修改企业客户信息
     * 
     * @param cgoCompanyInfo 企业客户信息
     * @return 结果
     */
    public int updateCgoCompanyInfo(CgoCompanyInfo cgoCompanyInfo);

    /**
     * 批量删除企业客户信息
     * 
     * @param ids 需要删除的企业客户信息主键集合
     * @return 结果
     */
    public int deleteCgoCompanyInfoByIds(Long[] ids);

    /**
     * 删除企业客户信息信息
     * 
     * @param id 企业客户信息主键
     * @return 结果
     */
    public int deleteCgoCompanyInfoById(Long id);

    /**
     * 根据公司名称和联系邮箱查询企业信息
     * 
     * @param companyName 公司名称
     * @return 企业信息
     */
    public CgoCompanyInfo selectCgoCompanyInfoByCompanyName(String companyName);

    /**
     * 根据企业ID查询企业信息
     * 
     * @param companyId 企业唯一标识
     * @return 企业信息
     */
    public CgoCompanyInfo selectCgoCompanyInfoByCompanyId(String companyId);

    /**
     * 模糊搜索企业
     * 支持通过企业名称、联系邮箱、联系电话进行模糊查询
     * 
     * @param queryParam 查询参数
     * @return 企业列表
     */
    public List<CgoCompanyInfo> searchCompanies(CgoCompanyInfo queryParam);

}
