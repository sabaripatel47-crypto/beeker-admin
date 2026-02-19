package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoCountryPhonePrefix;

/**
 * 世界国家电话号码前缀Service接口
 * 
 * @author ruoyi
 * @date 2025-01-28
 */
public interface ICgoCountryPhonePrefixService 
{
    /**
     * 查询世界国家电话号码前缀
     * 
     * @param id 世界国家电话号码前缀主键
     * @return 世界国家电话号码前缀
     */
    public CgoCountryPhonePrefix selectCgoCountryPhonePrefixById(Integer id);

    /**
     * 查询世界国家电话号码前缀列表
     * 
     * @param cgoCountryPhonePrefix 世界国家电话号码前缀
     * @return 世界国家电话号码前缀集合
     */
    public List<CgoCountryPhonePrefix> selectCgoCountryPhonePrefixList(CgoCountryPhonePrefix cgoCountryPhonePrefix);

    /**
     * 查询世界国家电话号码前缀（简化版 - 只查询phonePrefix和countryNameCn）
     * 
     * @return 世界国家电话号码前缀集合
     */
    public List<CgoCountryPhonePrefix> selectCgoCountryPhonePrefixSimpleList();

    /**
     * 新增世界国家电话号码前缀
     * 
     * @param cgoCountryPhonePrefix 世界国家电话号码前缀
     * @return 结果
     */
    public int insertCgoCountryPhonePrefix(CgoCountryPhonePrefix cgoCountryPhonePrefix);

    /**
     * 修改世界国家电话号码前缀
     * 
     * @param cgoCountryPhonePrefix 世界国家电话号码前缀
     * @return 结果
     */
    public int updateCgoCountryPhonePrefix(CgoCountryPhonePrefix cgoCountryPhonePrefix);

    /**
     * 批量删除世界国家电话号码前缀
     * 
     * @param ids 需要删除的世界国家电话号码前缀主键集合
     * @return 结果
     */
    public int deleteCgoCountryPhonePrefixByIds(Integer[] ids);

    /**
     * 删除世界国家电话号码前缀信息
     * 
     * @param id 世界国家电话号码前缀主键
     * @return 结果
     */
    public int deleteCgoCountryPhonePrefixById(Integer id);
}

