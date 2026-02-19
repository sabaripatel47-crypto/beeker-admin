package com.ruoyi.user.mapper;

import java.util.List;
import com.ruoyi.user.domain.CgoCompanyInfo;
import org.apache.ibatis.annotations.Param;

/**
 * 企业客户信息Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoCompanyInfoMapper 
{
    /**
     * 查询企业客户信息
     * 
     * @param id 企业客户信息主键
     * @return 企业客户信息
     */
    public CgoCompanyInfo selectCgoCompanyInfoById(Long id);

    /**
     * 根据公司ID查询企业客户信息
     * 
     * @param companyId 公司ID
     * @return 企业客户信息
     */
    public CgoCompanyInfo selectCgoCompanyInfoByCompanyId(String companyId);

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
     * 删除企业客户信息
     * 
     * @param id 企业客户信息主键
     * @return 结果
     */
    public int deleteCgoCompanyInfoById(Long id);

    /**
     * 批量删除企业客户信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoCompanyInfoByIds(Long[] ids);

    /**
     * 根据公司名称和联系邮箱查询企业客户信息
     * 
     * @param companyName 公司名称
     * @param contactEmail 联系邮箱
     * @return 企业客户信息
     */
    public CgoCompanyInfo selectCgoCompanyInfoByCompanyName(@Param("companyName") String companyName);

    /**
     * 模糊搜索企业
     * 支持通过企业名称、联系邮箱、联系电话进行模糊查询（OR条件）
     * 
     * @param keyword 搜索关键字
     * @return 企业列表
     */
    public List<CgoCompanyInfo> searchCompaniesByKeyword(String keyword);

    /**
     * 批量查询企业信息
     * 
     * @param companyIds 企业ID列表
     * @return 企业信息列表
     */
    public List<CgoCompanyInfo> selectCgoCompanyInfoByCompanyIds(@Param("companyIds") List<Long> companyIds);
}
