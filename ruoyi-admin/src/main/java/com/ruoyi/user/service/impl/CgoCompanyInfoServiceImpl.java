package com.ruoyi.user.service.impl;

import java.math.BigDecimal;
import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.user.service.ICgoCompanyUserInfoService;
import com.ruoyi.cargo.service.INotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.user.mapper.CgoCompanyInfoMapper;
import com.ruoyi.user.domain.CgoCompanyInfo;
import com.ruoyi.user.service.ICgoCompanyInfoService;

/**
 * 企业客户信息Service业务层处理
 *
 * @author A1
 * @date 2025-09-19
 */
@Service
public class CgoCompanyInfoServiceImpl implements ICgoCompanyInfoService
{
    @Autowired
    private CgoCompanyInfoMapper cgoCompanyInfoMapper;

    @Autowired
    private ICgoCompanyUserInfoService cgoCompanyUserInfoService;

    @Autowired
    private INotificationService notificationService;

    /**
     * 查询企业客户信息
     *
     * @param id 企业客户信息主键
     * @return 企业客户信息
     */
    @Override
    public CgoCompanyInfo selectCgoCompanyInfoById(Long id)
    {
        return cgoCompanyInfoMapper.selectCgoCompanyInfoById(id);
    }

    /**
     * 查询企业客户信息列表
     *
     * @param cgoCompanyInfo 企业客户信息
     * @return 企业客户信息
     */
    @Override
    public List<CgoCompanyInfo> selectCgoCompanyInfoList(CgoCompanyInfo cgoCompanyInfo)
    {
        return cgoCompanyInfoMapper.selectCgoCompanyInfoList(cgoCompanyInfo);
    }

    /**
     * 校验公司金额部分是否合法
     *
     * @param cgoCompanyInfo 公司信息
     * @return true/false
     */
    public boolean checkCompanyBigDecimal(CgoCompanyInfo cgoCompanyInfo) {

        // 定义范围边界
        BigDecimal max = new BigDecimal("1000000");

        // 校验 fixedPrice 不能为负数
        if (cgoCompanyInfo.getFixedPrice() != null && (cgoCompanyInfo.getFixedPrice().compareTo(BigDecimal.ZERO) < 0  ||
                cgoCompanyInfo.getFixedPrice().compareTo(max) > 0)) {
            throw new IllegalArgumentException("固定价格不合法");
        }

        // 校验 creditLine 不能为负数
        if (cgoCompanyInfo.getCreditLine() != null && (cgoCompanyInfo.getCreditLine().compareTo(BigDecimal.ZERO) < 0  ||
                cgoCompanyInfo.getCreditLine().compareTo(max) > 0)) {
            throw new IllegalArgumentException("信用额度不合法");
        }

        // 校验 utilizedCreditLine 不能为负数
        if (cgoCompanyInfo.getUtilizedCreditLine() != null && (cgoCompanyInfo.getUtilizedCreditLine().compareTo(BigDecimal.ZERO) < 0  ||
                cgoCompanyInfo.getUtilizedCreditLine().compareTo(max) > 0)) {
            throw new IllegalArgumentException("已使用信用额度不合法");
        }
        return true;
    }

    /**
     * 新增企业客户信息
     *
     * @param cgoCompanyInfo 企业客户信息
     * @return 结果
     */
    @Override
    public int insertCgoCompanyInfo(CgoCompanyInfo cgoCompanyInfo)
    {
        // 检查金额字段
        checkCompanyBigDecimal(cgoCompanyInfo);

        // 校验公司名称不能重复
        if(selectCgoCompanyInfoByCompanyName(cgoCompanyInfo.getCompanyName()) != null){
            throw new IllegalArgumentException("公司名称已存在");
        }

        cgoCompanyInfo.setCreateTime(DateUtils.getNowDate());
        cgoCompanyInfo.setIsDeleted(0L);
        return cgoCompanyInfoMapper.insertCgoCompanyInfo(cgoCompanyInfo);
    }

    /**
     * 修改企业客户信息
     *
     * @param cgoCompanyInfo 企业客户信息
     * @return 结果
     */
    @Override
    public int updateCgoCompanyInfo(CgoCompanyInfo cgoCompanyInfo)
    {
        // 检查金额字段
        checkCompanyBigDecimal(cgoCompanyInfo);

        cgoCompanyInfo.setUpdateTime(DateUtils.getNowDate());
        return cgoCompanyInfoMapper.updateCgoCompanyInfo(cgoCompanyInfo);
    }

    /**
     * 批量删除企业客户信息
     *
     * @param ids 需要删除的企业客户信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoCompanyInfoByIds(Long[] ids)
    {
        return cgoCompanyInfoMapper.deleteCgoCompanyInfoByIds(ids);
    }

    /**
     * 删除企业客户信息信息
     *
     * @param id 企业客户信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoCompanyInfoById(Long id)
    {
        return cgoCompanyInfoMapper.deleteCgoCompanyInfoById(id);
    }

    /**
     * 根据公司名称和联系邮箱查询企业信息
     *
     * @param companyName 公司名称
     * @param contactEmail 联系邮箱
     * @return 企业信息
     */
    @Override
    public CgoCompanyInfo selectCgoCompanyInfoByCompanyName(String companyName)
    {
        return cgoCompanyInfoMapper.selectCgoCompanyInfoByCompanyName(companyName);
    }

    /**
     * 根据企业ID查询企业信息
     *
     * @param companyId 企业唯一标识
     * @return 企业信息
     */
    @Override
    public CgoCompanyInfo selectCgoCompanyInfoByCompanyId(String companyId)
    {
        return cgoCompanyInfoMapper.selectCgoCompanyInfoByCompanyId(companyId);
    }

    /**
     * 模糊搜索企业
     * 支持通过企业名称、联系邮箱、联系电话进行模糊查询
     *
     * @param queryParam 查询参数
     * @return 企业列表
     */
    @Override
    public List<CgoCompanyInfo> searchCompanies(CgoCompanyInfo queryParam)
    {
        // 提取关键字（companyName、contactEmail、companyPhoneNumber三个字段任一都可以作为关键字）
        String keyword = null;
        if (queryParam.getCompanyName() != null && !queryParam.getCompanyName().trim().isEmpty()) {
            keyword = queryParam.getCompanyName().trim();
        } else if (queryParam.getContactEmail() != null && !queryParam.getContactEmail().trim().isEmpty()) {
            keyword = queryParam.getContactEmail().trim();
        } else if (queryParam.getCompanyPhoneNumber() != null && !queryParam.getCompanyPhoneNumber().trim().isEmpty()) {
            keyword = queryParam.getCompanyPhoneNumber().trim();
        }

        return cgoCompanyInfoMapper.searchCompaniesByKeyword(keyword);
    }

}
