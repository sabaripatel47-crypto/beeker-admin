package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;
import java.util.List;

import com.ruoyi.cargo.domain.CgoTruckCountry;
import com.ruoyi.cargo.service.ICgoCountryService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoBulkCountryCoefficientMapper;
import com.ruoyi.cargo.domain.CgoBulkCountryCoefficient;
import com.ruoyi.cargo.service.ICgoBulkCountryCoefficientService;

/**
 * 散货国家成本系数与额外固定金额Service业务层处理
 * 
 * @author A1
 * @date 2025-01-27
 */
@Service
public class CgoBulkCountryCoefficientServiceImpl implements ICgoBulkCountryCoefficientService 
{
    @Autowired
    private CgoBulkCountryCoefficientMapper cgoBulkCountryCoefficientMapper;

    @Autowired
    private ICgoCountryService cgoTruckCountryService;


    /**
     * 检查CgoBulkCountryCoefficient对象中所有BigDecimal类型的属性是否在有效范围内(0-10000000)
     *
     * @param coefficient CgoBulkCountryCoefficient对象
     * @return 如果所有BigDecimal属性都在范围内返回true，否则返回false
     */
    private boolean areAllBigDecimalAttributesInRange(CgoBulkCountryCoefficient coefficient) {
        if (coefficient == null) {
            return false;
        }

        // 定义范围边界
        BigDecimal zero = BigDecimal.ZERO;
        BigDecimal max = new BigDecimal("1000000");

        // 检查每个BigDecimal属性
        if (coefficient.getCostCoefficient() != null &&
                (coefficient.getCostCoefficient().compareTo(zero) < 0 || coefficient.getCostCoefficient().compareTo(max) > 0)) {
            throw new IllegalArgumentException("CostCoefficient系数不合法");
        }
        if (coefficient.getFixedFeeAmount() != null &&
                (coefficient.getFixedFeeAmount().compareTo(zero) < 0 || coefficient.getFixedFeeAmount().compareTo(max) > 0)) {
            throw new IllegalArgumentException("FixedFeeAmount系数不合法");
        }

        if (coefficient.getStartPrice() != null &&
                (coefficient.getStartPrice().compareTo(zero) < 0 || coefficient.getStartPrice().compareTo(max) > 0)) {
            throw new IllegalArgumentException("StartPrice系数不合法");
        }

        return true;
    }


    /**
     * 查询散货国家成本系数与额外固定金额
     * 
     * @param id 散货国家成本系数与额外固定金额主键
     * @return 散货国家成本系数与额外固定金额
     */
    @Override
    public CgoBulkCountryCoefficient selectCgoBulkCountryCoefficientById(Long id)
    {
        return cgoBulkCountryCoefficientMapper.selectCgoBulkCountryCoefficientById(id);
    }

    /**
     * 根据国家代码查询散货国家成本系数与额外固定金额
     * 
     * @param countryCode 国家代码
     * @return 散货国家成本系数与额外固定金额
     */
    @Override
    public CgoBulkCountryCoefficient selectCgoBulkCountryCoefficientByCountryCode(String countryCode)
    {
        return cgoBulkCountryCoefficientMapper.selectCgoBulkCountryCoefficientByCountryCode(countryCode);
    }

    /**
     * 根据国家名称查询散货国家成本系数与额外固定金额
     * 
     * @param countryName 国家名称
     * @return 散货国家成本系数与额外固定金额
     */
    @Override
    public CgoBulkCountryCoefficient selectCgoBulkCountryCoefficientByCountryName(String countryName)
    {
        return cgoBulkCountryCoefficientMapper.selectCgoBulkCountryCoefficientByCountryName(countryName);
    }

    /**
     * 查询散货国家成本系数与额外固定金额列表
     * 
     * @param cgoBulkCountryCoefficient 散货国家成本系数与额外固定金额
     * @return 散货国家成本系数与额外固定金额
     */
    @Override
    public List<CgoBulkCountryCoefficient> selectCgoBulkCountryCoefficientList(CgoBulkCountryCoefficient cgoBulkCountryCoefficient)
    {
        return cgoBulkCountryCoefficientMapper.selectCgoBulkCountryCoefficientList(cgoBulkCountryCoefficient);
    }

    /**
     * 新增散货国家成本系数与额外固定金额
     * 
     * @param cgoBulkCountryCoefficient 散货国家成本系数与额外固定金额
     * @return 结果
     */
    @Override
    public int insertCgoBulkCountryCoefficient(CgoBulkCountryCoefficient cgoBulkCountryCoefficient)
    {
        // 检查所有BigDecimal属性
        areAllBigDecimalAttributesInRange(cgoBulkCountryCoefficient);

        // 如果只传了国家名称，没有传国家代码，则通过国家名称自动补充国家代码
        if (cgoBulkCountryCoefficient.getCountryName() != null &&
                !cgoBulkCountryCoefficient.getCountryName().isEmpty() &&
                (cgoBulkCountryCoefficient.getCountryCode() == null ||
                        cgoBulkCountryCoefficient.getCountryCode().isEmpty())) {

            // 根据国家名称查询国家信息，获取国家代码
            CgoTruckCountry country = cgoTruckCountryService.selectCgoTruckCountryByCountryName(cgoBulkCountryCoefficient.getCountryName());
            if (country != null) {
                // 这里需要根据实际的国家表结构来设置国家代码
                // 由于cgo_truck_country表没有country_code字段，我们需要从其他地方获取
                // 暂时设置为国家名称的英文名或者ID的字符串形式
                cgoBulkCountryCoefficient.setCountryCode(country.getEnglishName() != null ? country.getEnglishName() : country.getId().toString());
            }
        }

        cgoBulkCountryCoefficient.setCreateTime(DateUtils.getNowDate());
        cgoBulkCountryCoefficient.setIsDeleted(0);
        return cgoBulkCountryCoefficientMapper.insertCgoBulkCountryCoefficient(cgoBulkCountryCoefficient);
    }

    /**
     * 修改散货国家成本系数与额外固定金额
     * 
     * @param cgoBulkCountryCoefficient 散货国家成本系数与额外固定金额
     * @return 结果
     */
    @Override
    public int updateCgoBulkCountryCoefficient(CgoBulkCountryCoefficient cgoBulkCountryCoefficient)
    {
        // 检查所有BigDecimal属性
        areAllBigDecimalAttributesInRange(cgoBulkCountryCoefficient);

        cgoBulkCountryCoefficient.setUpdateTime(DateUtils.getNowDate());
        return cgoBulkCountryCoefficientMapper.updateCgoBulkCountryCoefficient(cgoBulkCountryCoefficient);
    }

    /**
     * 批量删除散货国家成本系数与额外固定金额
     * 
     * @param ids 需要删除的散货国家成本系数与额外固定金额主键集合
     * @return 结果
     */
    @Override
    public int deleteCgoBulkCountryCoefficientByIds(Long[] ids)
    {
        return cgoBulkCountryCoefficientMapper.deleteCgoBulkCountryCoefficientByIds(ids);
    }

    /**
     * 删除散货国家成本系数与额外固定金额信息
     * 
     * @param id 散货国家成本系数与额外固定金额主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkCountryCoefficientById(Long id)
    {
        return cgoBulkCountryCoefficientMapper.deleteCgoBulkCountryCoefficientById(id);
    }
}
