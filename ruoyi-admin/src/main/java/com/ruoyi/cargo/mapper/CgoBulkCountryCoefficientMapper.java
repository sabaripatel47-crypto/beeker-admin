package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkCountryCoefficient;

/**
 * 集卡国家成本系数与额外固定金额Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoBulkCountryCoefficientMapper 
{
    /**
     * 查询集卡国家成本系数与额外固定金额
     * 
     * @param id 集卡国家成本系数与额外固定金额主键
     * @return 集卡国家成本系数与额外固定金额
     */
    public CgoBulkCountryCoefficient selectCgoBulkCountryCoefficientById(Long id);

    /**
     * 根据国家代码查询集卡国家成本系数与额外固定金额
     * 
     * @param countryCode 国家代码
     * @return 集卡国家成本系数与额外固定金额
     */
    public CgoBulkCountryCoefficient selectCgoBulkCountryCoefficientByCountryCode(String countryCode);

    /**
     * 根据国家名称查询集卡国家成本系数与额外固定金额
     * 
     * @param countryName 国家名称
     * @return 集卡国家成本系数与额外固定金额
     */
    public CgoBulkCountryCoefficient selectCgoBulkCountryCoefficientByCountryName(String countryName);

    /**
     * 查询集卡国家成本系数与额外固定金额列表
     * 
     * @param cgoBulkCountryCoefficient 集卡国家成本系数与额外固定金额
     * @return 集卡国家成本系数与额外固定金额集合
     */
    public List<CgoBulkCountryCoefficient> selectCgoBulkCountryCoefficientList(CgoBulkCountryCoefficient cgoBulkCountryCoefficient);

    /**
     * 新增集卡国家成本系数与额外固定金额
     * 
     * @param cgoBulkCountryCoefficient 集卡国家成本系数与额外固定金额
     * @return 结果
     */
    public int insertCgoBulkCountryCoefficient(CgoBulkCountryCoefficient cgoBulkCountryCoefficient);

    /**
     * 修改集卡国家成本系数与额外固定金额
     * 
     * @param cgoBulkCountryCoefficient 集卡国家成本系数与额外固定金额
     * @return 结果
     */
    public int updateCgoBulkCountryCoefficient(CgoBulkCountryCoefficient cgoBulkCountryCoefficient);

    /**
     * 删除集卡国家成本系数与额外固定金额
     * 
     * @param id 集卡国家成本系数与额外固定金额主键
     * @return 结果
     */
    public int deleteCgoBulkCountryCoefficientById(Long id);

    /**
     * 批量删除集卡国家成本系数与额外固定金额
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoBulkCountryCoefficientByIds(Long[] ids);
}
