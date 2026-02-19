package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkCountryCoefficient;

/**
 * 散货国家成本系数与额外固定金额Service接口
 * 
 * @author A1
 * @date 2025-01-27
 */
public interface ICgoBulkCountryCoefficientService 
{
    /**
     * 查询散货国家成本系数与额外固定金额
     * 
     * @param id 散货国家成本系数与额外固定金额主键
     * @return 散货国家成本系数与额外固定金额
     */
    public CgoBulkCountryCoefficient selectCgoBulkCountryCoefficientById(Long id);

    /**
     * 根据国家代码查询散货国家成本系数与额外固定金额
     * 
     * @param countryCode 国家代码
     * @return 散货国家成本系数与额外固定金额
     */
    public CgoBulkCountryCoefficient selectCgoBulkCountryCoefficientByCountryCode(String countryCode);

    /**
     * 根据国家名称查询散货国家成本系数与额外固定金额
     * 
     * @param countryName 国家名称
     * @return 散货国家成本系数与额外固定金额
     */
    public CgoBulkCountryCoefficient selectCgoBulkCountryCoefficientByCountryName(String countryName);

    /**
     * 查询散货国家成本系数与额外固定金额列表
     * 
     * @param cgoBulkCountryCoefficient 散货国家成本系数与额外固定金额
     * @return 散货国家成本系数与额外固定金额集合
     */
    public List<CgoBulkCountryCoefficient> selectCgoBulkCountryCoefficientList(CgoBulkCountryCoefficient cgoBulkCountryCoefficient);

    /**
     * 新增散货国家成本系数与额外固定金额
     * 
     * @param cgoBulkCountryCoefficient 散货国家成本系数与额外固定金额
     * @return 结果
     */
    public int insertCgoBulkCountryCoefficient(CgoBulkCountryCoefficient cgoBulkCountryCoefficient);

    /**
     * 修改散货国家成本系数与额外固定金额
     * 
     * @param cgoBulkCountryCoefficient 散货国家成本系数与额外固定金额
     * @return 结果
     */
    public int updateCgoBulkCountryCoefficient(CgoBulkCountryCoefficient cgoBulkCountryCoefficient);

    /**
     * 批量删除散货国家成本系数与额外固定金额
     * 
     * @param ids 需要删除的散货国家成本系数与额外固定金额主键集合
     * @return 结果
     */
    public int deleteCgoBulkCountryCoefficientByIds(Long[] ids);

    /**
     * 删除散货国家成本系数与额外固定金额信息
     * 
     * @param id 散货国家成本系数与额外固定金额主键
     * @return 结果
     */
    public int deleteCgoBulkCountryCoefficientById(Long id);
}
