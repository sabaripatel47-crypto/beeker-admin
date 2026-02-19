package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoEuropePostcodesMapper;
import com.ruoyi.cargo.domain.CgoEuropePostcodes;
import com.ruoyi.cargo.service.ICgoEuropePostcodesService;

/**
 * 欧洲国家城市邮编信息Service业务层处理
 *
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoEuropePostcodesServiceImpl implements ICgoEuropePostcodesService
{
    @Autowired
    private CgoEuropePostcodesMapper cgoEuropePostcodesMapper;

    /**
     * 查询欧洲国家城市邮编信息
     *
     * @param id 欧洲国家城市邮编信息主键
     * @return 欧洲国家城市邮编信息
     */
    @Override
    public CgoEuropePostcodes selectCgoEuropePostcodesById(Long id)
    {
        return cgoEuropePostcodesMapper.selectCgoEuropePostcodesById(id);
    }

    /**
     * 查询欧洲国家城市邮编信息列表
     *
     * @param cgoEuropePostcodes 欧洲国家城市邮编信息
     * @return 欧洲国家城市邮编信息
     */
    @Override
    public List<CgoEuropePostcodes> selectCgoEuropePostcodesList(CgoEuropePostcodes cgoEuropePostcodes)
    {
        return cgoEuropePostcodesMapper.selectCgoEuropePostcodesList(cgoEuropePostcodes);
    }

    /**
     * 根据地址模糊查询城市信息列表（用于前端下拉选择）
     *
     * @param address 地址关键词
     * @return 城市信息集合
     */
    @Override
    public List<CgoEuropePostcodes> searchCitiesByAddress(String address)
    {
        address = address
                .replace("-", "")
                .replace(" ", "")
                .toUpperCase()
                .replace("FRANCE", "FR");
        return cgoEuropePostcodesMapper.searchCitiesByAddress(address);
    }

    /**
     * 根据邮编+城市+国家代码精确查询经纬度信息
     *
     * @param postalCode 邮编
     * @param city 城市
     * @param countryCode 国家代码
     * @return 欧洲国家城市邮编信息
     */
    @Override
    public CgoEuropePostcodes selectCgoEuropePostcodesByPostalCodeAndCityAndCountry(String postalCode, String city, String countryCode)
    {
        return cgoEuropePostcodesMapper.selectCgoEuropePostcodesByPostalCodeAndCityAndCountry(postalCode, city, countryCode);
    }

    /**
     * 根据地址模糊查询经纬度信息
     *
     * @param address 地址
     * @return 欧洲国家城市邮编信息
     */
    @Override
    public CgoEuropePostcodes selectCgoEuropePostcodesByAddress(String address)
    {
        return cgoEuropePostcodesMapper.selectCgoEuropePostcodesByAddress(address);
    }

    /**
     * 新增欧洲国家城市邮编信息
     *
     * @param cgoEuropePostcodes 欧洲国家城市邮编信息
     * @return 结果
     */
    @Override
    public int insertCgoEuropePostcodes(CgoEuropePostcodes cgoEuropePostcodes)
    {
        cgoEuropePostcodes.setCreateTime(DateUtils.getNowDate());
        cgoEuropePostcodes.setIsDeleted(0L);
        return cgoEuropePostcodesMapper.insertCgoEuropePostcodes(cgoEuropePostcodes);
    }

    /**
     * 修改欧洲国家城市邮编信息
     *
     * @param cgoEuropePostcodes 欧洲国家城市邮编信息
     * @return 结果
     */
    @Override
    public int updateCgoEuropePostcodes(CgoEuropePostcodes cgoEuropePostcodes)
    {
        cgoEuropePostcodes.setUpdateTime(DateUtils.getNowDate());
        return cgoEuropePostcodesMapper.updateCgoEuropePostcodes(cgoEuropePostcodes);
    }

    /**
     * 批量删除欧洲国家城市邮编信息
     *
     * @param ids 需要删除的欧洲国家城市邮编信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoEuropePostcodesByIds(Long[] ids)
    {
        return cgoEuropePostcodesMapper.deleteCgoEuropePostcodesByIds(ids);
    }

    /**
     * 删除欧洲国家城市邮编信息信息
     *
     * @param id 欧洲国家城市邮编信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoEuropePostcodesById(Long id)
    {
        return cgoEuropePostcodesMapper.deleteCgoEuropePostcodesById(id);
    }
}
