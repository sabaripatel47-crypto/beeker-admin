package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckCountry;

/**
 * 世界国家Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoTruckCountryMapper 
{
    /**
     * 查询世界国家
     * 
     * @param id 世界国家主键
     * @return 世界国家
     */
    public CgoTruckCountry selectCgoTruckCountryById(Long id);

    /**
     * 根据国家名称查询世界国家
     * 
     * @param countryName 国家名称
     * @return 世界国家
     */
    public CgoTruckCountry selectCgoTruckCountryByCountryName(String countryName);

    /**
     * 查询世界国家列表
     * 
     * @param cgoTruckCountry 世界国家
     * @return 世界国家集合
     */
    public List<CgoTruckCountry> selectCgoTruckCountryList(CgoTruckCountry cgoTruckCountry);

    /**
     * 新增世界国家
     * 
     * @param cgoTruckCountry 世界国家
     * @return 结果
     */
    public int insertCgoTruckCountry(CgoTruckCountry cgoTruckCountry);

    /**
     * 修改世界国家
     * 
     * @param cgoTruckCountry 世界国家
     * @return 结果
     */
    public int updateCgoTruckCountry(CgoTruckCountry cgoTruckCountry);

    /**
     * 删除世界国家
     * 
     * @param id 世界国家主键
     * @return 结果
     */
    public int deleteCgoTruckCountryById(Long id);

    /**
     * 批量删除世界国家
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoTruckCountryByIds(Long[] ids);
}
