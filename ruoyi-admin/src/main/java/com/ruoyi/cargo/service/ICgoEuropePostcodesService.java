package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoEuropePostcodes;

/**
 * 欧洲国家城市邮编信息Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoEuropePostcodesService 
{
    /**
     * 查询欧洲国家城市邮编信息
     * 
     * @param id 欧洲国家城市邮编信息主键
     * @return 欧洲国家城市邮编信息
     */
    public CgoEuropePostcodes selectCgoEuropePostcodesById(Long id);

    /**
     * 查询欧洲国家城市邮编信息列表
     * 
     * @param cgoEuropePostcodes 欧洲国家城市邮编信息
     * @return 欧洲国家城市邮编信息集合
     */
    public List<CgoEuropePostcodes> selectCgoEuropePostcodesList(CgoEuropePostcodes cgoEuropePostcodes);

    /**
     * 根据地址模糊查询城市信息列表（用于前端下拉选择）
     * 
     * @param address 地址关键词
     * @return 城市信息集合
     */
    public List<CgoEuropePostcodes> searchCitiesByAddress(String address);

    /**
     * 根据邮编+城市+国家代码精确查询经纬度信息
     * 
     * @param postalCode 邮编
     * @param city 城市
     * @param countryCode 国家代码
     * @return 欧洲国家城市邮编信息
     */
    public CgoEuropePostcodes selectCgoEuropePostcodesByPostalCodeAndCityAndCountry(String postalCode, String city, String countryCode);

    /**
     * 根据地址模糊查询经纬度信息
     * 
     * @param address 地址
     * @return 欧洲国家城市邮编信息
     */
    public CgoEuropePostcodes selectCgoEuropePostcodesByAddress(String address);

    /**
     * 新增欧洲国家城市邮编信息
     * 
     * @param cgoEuropePostcodes 欧洲国家城市邮编信息
     * @return 结果
     */
    public int insertCgoEuropePostcodes(CgoEuropePostcodes cgoEuropePostcodes);

    /**
     * 修改欧洲国家城市邮编信息
     * 
     * @param cgoEuropePostcodes 欧洲国家城市邮编信息
     * @return 结果
     */
    public int updateCgoEuropePostcodes(CgoEuropePostcodes cgoEuropePostcodes);

    /**
     * 批量删除欧洲国家城市邮编信息
     * 
     * @param ids 需要删除的欧洲国家城市邮编信息主键集合
     * @return 结果
     */
    public int deleteCgoEuropePostcodesByIds(Long[] ids);

    /**
     * 删除欧洲国家城市邮编信息信息
     * 
     * @param id 欧洲国家城市邮编信息主键
     * @return 结果
     */
    public int deleteCgoEuropePostcodesById(Long id);
}
