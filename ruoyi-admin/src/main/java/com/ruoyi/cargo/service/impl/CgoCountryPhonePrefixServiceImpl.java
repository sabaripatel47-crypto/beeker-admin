package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoCountryPhonePrefixMapper;
import com.ruoyi.cargo.domain.CgoCountryPhonePrefix;
import com.ruoyi.cargo.service.ICgoCountryPhonePrefixService;

/**
 * 世界国家电话号码前缀Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-28
 */
@Service
public class CgoCountryPhonePrefixServiceImpl implements ICgoCountryPhonePrefixService 
{
    @Autowired
    private CgoCountryPhonePrefixMapper cgoCountryPhonePrefixMapper;

    /**
     * 查询世界国家电话号码前缀
     * 
     * @param id 世界国家电话号码前缀主键
     * @return 世界国家电话号码前缀
     */
    @Override
    public CgoCountryPhonePrefix selectCgoCountryPhonePrefixById(Integer id)
    {
        return cgoCountryPhonePrefixMapper.selectCgoCountryPhonePrefixById(id);
    }

    /**
     * 查询世界国家电话号码前缀列表
     * 
     * @param cgoCountryPhonePrefix 世界国家电话号码前缀
     * @return 世界国家电话号码前缀
     */
    @Override
    public List<CgoCountryPhonePrefix> selectCgoCountryPhonePrefixList(CgoCountryPhonePrefix cgoCountryPhonePrefix)
    {
        return cgoCountryPhonePrefixMapper.selectCgoCountryPhonePrefixList(cgoCountryPhonePrefix);
    }

    /**
     * 查询世界国家电话号码前缀（简化版 - 只查询phonePrefix和countryNameCn）
     * 
     * @return 世界国家电话号码前缀集合
     */
    @Override
    public List<CgoCountryPhonePrefix> selectCgoCountryPhonePrefixSimpleList()
    {
        return cgoCountryPhonePrefixMapper.selectCgoCountryPhonePrefixSimpleList();
    }

    /**
     * 新增世界国家电话号码前缀
     * 
     * @param cgoCountryPhonePrefix 世界国家电话号码前缀
     * @return 结果
     */
    @Override
    public int insertCgoCountryPhonePrefix(CgoCountryPhonePrefix cgoCountryPhonePrefix)
    {
        cgoCountryPhonePrefix.setCreateTime(DateUtils.getNowDate());
        cgoCountryPhonePrefix.setIsDeleted(0);
        return cgoCountryPhonePrefixMapper.insertCgoCountryPhonePrefix(cgoCountryPhonePrefix);
    }

    /**
     * 修改世界国家电话号码前缀
     * 
     * @param cgoCountryPhonePrefix 世界国家电话号码前缀
     * @return 结果
     */
    @Override
    public int updateCgoCountryPhonePrefix(CgoCountryPhonePrefix cgoCountryPhonePrefix)
    {
        cgoCountryPhonePrefix.setUpdateTime(DateUtils.getNowDate());
        return cgoCountryPhonePrefixMapper.updateCgoCountryPhonePrefix(cgoCountryPhonePrefix);
    }

    /**
     * 批量删除世界国家电话号码前缀
     * 
     * @param ids 需要删除的世界国家电话号码前缀主键
     * @return 结果
     */
    @Override
    public int deleteCgoCountryPhonePrefixByIds(Integer[] ids)
    {
        return cgoCountryPhonePrefixMapper.deleteCgoCountryPhonePrefixByIds(ids);
    }

    /**
     * 删除世界国家电话号码前缀信息
     * 
     * @param id 世界国家电话号码前缀主键
     * @return 结果
     */
    @Override
    public int deleteCgoCountryPhonePrefixById(Integer id)
    {
        return cgoCountryPhonePrefixMapper.deleteCgoCountryPhonePrefixById(id);
    }
}

