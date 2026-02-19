package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoTruckCountryMapper;
import com.ruoyi.cargo.domain.CgoTruckCountry;
import com.ruoyi.cargo.service.ICgoCountryService;

/**
 * 世界国家Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoCountryServiceImpl implements ICgoCountryService
{
    @Autowired
    private CgoTruckCountryMapper cgoTruckCountryMapper;

    /**
     * 查询世界国家
     * 
     * @param id 世界国家主键
     * @return 世界国家
     */
    @Override
    public CgoTruckCountry selectCgoTruckCountryById(Long id)
    {
        return cgoTruckCountryMapper.selectCgoTruckCountryById(id);
    }

    /**
     * 根据国家名称查询世界国家
     * 
     * @param countryName 国家名称
     * @return 世界国家
     */
    @Override
    public CgoTruckCountry selectCgoTruckCountryByCountryName(String countryName)
    {
        return cgoTruckCountryMapper.selectCgoTruckCountryByCountryName(countryName);
    }

    /**
     * 查询世界国家列表
     * 
     * @param cgoTruckCountry 世界国家
     * @return 世界国家
     */
    @Override
    public List<CgoTruckCountry> selectCgoTruckCountryList(CgoTruckCountry cgoTruckCountry)
    {
        return cgoTruckCountryMapper.selectCgoTruckCountryList(cgoTruckCountry);
    }

    /**
     * 新增世界国家
     * 
     * @param cgoTruckCountry 世界国家
     * @return 结果
     */
    @Override
    public int insertCgoTruckCountry(CgoTruckCountry cgoTruckCountry)
    {
        cgoTruckCountry.setCreateTime(DateUtils.getNowDate());
        cgoTruckCountry.setIsDeleted(0L);
        return cgoTruckCountryMapper.insertCgoTruckCountry(cgoTruckCountry);
    }

    /**
     * 修改世界国家
     * 
     * @param cgoTruckCountry 世界国家
     * @return 结果
     */
    @Override
    public int updateCgoTruckCountry(CgoTruckCountry cgoTruckCountry)
    {
        cgoTruckCountry.setUpdateTime(DateUtils.getNowDate());
        return cgoTruckCountryMapper.updateCgoTruckCountry(cgoTruckCountry);
    }

    /**
     * 批量删除世界国家
     * 
     * @param ids 需要删除的世界国家主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckCountryByIds(Long[] ids)
    {
        return cgoTruckCountryMapper.deleteCgoTruckCountryByIds(ids);
    }

    /**
     * 删除世界国家信息
     * 
     * @param id 世界国家主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckCountryById(Long id)
    {
        return cgoTruckCountryMapper.deleteCgoTruckCountryById(id);
    }
}
