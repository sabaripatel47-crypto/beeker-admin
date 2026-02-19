package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;
import java.util.List;

import com.ruoyi.cargo.domain.CgoBulkCountryCoefficient;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoTruckCountryCoefficientMapper;
import com.ruoyi.cargo.domain.CgoTruckCountryCoefficient;
import com.ruoyi.cargo.service.ICgoTruckCountryCoefficientService;
import com.ruoyi.cargo.service.ICgoCountryService;
import com.ruoyi.cargo.domain.CgoTruckCountry;

/**
 * 集卡国家成本系数与额外固定金额Service业务层处理
 * 
 * @author A1
 * @date 2025-09-20
 */
@Service
public class CgoTruckCountryCoefficientServiceImpl implements ICgoTruckCountryCoefficientService 
{
    @Autowired
    private CgoTruckCountryCoefficientMapper cgoTruckCountryCoefficientMapper;

    @Autowired
    private ICgoCountryService cgoTruckCountryService;

    /**
     * 检查CgoBulkCountryCoefficient对象中所有BigDecimal类型的属性是否在有效范围内(0-10000000)
     *
     * @param coefficient CgoBulkCountryCoefficient对象
     * @return 如果所有BigDecimal属性都在范围内返回true，否则返回false
     */
    private boolean areAllBigDecimalAttributesInRange(CgoTruckCountryCoefficient coefficient) {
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
     * 查询集卡国家成本系数与额外固定金额
     * 
     * @param id 集卡国家成本系数与额外固定金额主键
     * @return 集卡国家成本系数与额外固定金额
     */
    @Override
    public CgoTruckCountryCoefficient selectCgoTruckCountryCoefficientById(Long id)
    {
        return cgoTruckCountryCoefficientMapper.selectCgoTruckCountryCoefficientById(id);
    }

    /**
     * 根据国家代码查询集卡国家成本系数与额外固定金额
     * 
     * @param countryCode 国家代码
     * @return 集卡国家成本系数与额外固定金额
     */
    @Override
    public CgoTruckCountryCoefficient selectCgoTruckCountryCoefficientByCountryCode(String countryCode)
    {
        return cgoTruckCountryCoefficientMapper.selectCgoTruckCountryCoefficientByCountryCode(countryCode);
    }

    /**
     * 根据国家名称查询集卡国家成本系数与额外固定金额
     * 
     * @param countryName 国家名称
     * @return 集卡国家成本系数与额外固定金额
     */
    @Override
    public CgoTruckCountryCoefficient selectCgoTruckCountryCoefficientByCountryName(String countryName)
    {
        return cgoTruckCountryCoefficientMapper.selectCgoTruckCountryCoefficientByCountryName(countryName);
    }

    /**
     * 查询集卡国家成本系数与额外固定金额列表
     * 
     * @param cgoTruckCountryCoefficient 集卡国家成本系数与额外固定金额
     * @return 集卡国家成本系数与额外固定金额
     */
    @Override
    public List<CgoTruckCountryCoefficient> selectCgoTruckCountryCoefficientList(CgoTruckCountryCoefficient cgoTruckCountryCoefficient)
    {
        return cgoTruckCountryCoefficientMapper.selectCgoTruckCountryCoefficientList(cgoTruckCountryCoefficient);
    }

    /**
     * 新增集卡国家成本系数与额外固定金额
     * 
     * @param cgoTruckCountryCoefficient 集卡国家成本系数与额外固定金额
     * @return 结果
     */
    @Override
    public int insertCgoTruckCountryCoefficient(CgoTruckCountryCoefficient cgoTruckCountryCoefficient)
    {
        // 检查所有BigDecimal属性是否在有效范围内
        areAllBigDecimalAttributesInRange(cgoTruckCountryCoefficient);

        // 如果只传了国家名称，没有传国家代码，则通过国家名称自动补充国家代码
        if (cgoTruckCountryCoefficient.getCountryName() != null && 
            !cgoTruckCountryCoefficient.getCountryName().isEmpty() &&
            (cgoTruckCountryCoefficient.getCountryCode() == null || 
             cgoTruckCountryCoefficient.getCountryCode().isEmpty())) {
            
            // 根据国家名称查询国家信息，获取国家代码
            CgoTruckCountry country = cgoTruckCountryService.selectCgoTruckCountryByCountryName(cgoTruckCountryCoefficient.getCountryName());
            if (country != null) {
                // 这里需要根据实际的国家表结构来设置国家代码
                // 由于cgo_truck_country表没有country_code字段，我们需要从其他地方获取
                // 暂时设置为国家名称的英文名或者ID的字符串形式
                cgoTruckCountryCoefficient.setCountryCode(country.getEnglishName() != null ? country.getEnglishName() : country.getId().toString());
            }
        }
        
        cgoTruckCountryCoefficient.setCreateTime(DateUtils.getNowDate());
        cgoTruckCountryCoefficient.setUpdateTime(DateUtils.getNowDate());
        cgoTruckCountryCoefficient.setIsDeleted(0L);
        return cgoTruckCountryCoefficientMapper.insertCgoTruckCountryCoefficient(cgoTruckCountryCoefficient);
    }

    /**
     * 修改集卡国家成本系数与额外固定金额
     * 
     * @param cgoTruckCountryCoefficient 集卡国家成本系数与额外固定金额
     * @return 结果
     */
    @Override
    public int updateCgoTruckCountryCoefficient(CgoTruckCountryCoefficient cgoTruckCountryCoefficient)
    {
        // 检查所有BigDecimal属性是否在有效范围内
        areAllBigDecimalAttributesInRange(cgoTruckCountryCoefficient);

        cgoTruckCountryCoefficient.setUpdateTime(DateUtils.getNowDate());
        return cgoTruckCountryCoefficientMapper.updateCgoTruckCountryCoefficient(cgoTruckCountryCoefficient);
    }

    /**
     * 批量删除集卡国家成本系数与额外固定金额
     * 
     * @param ids 需要删除的集卡国家成本系数与额外固定金额主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckCountryCoefficientByIds(Long[] ids)
    {
        return cgoTruckCountryCoefficientMapper.deleteCgoTruckCountryCoefficientByIds(ids);
    }

    /**
     * 删除集卡国家成本系数与额外固定金额信息
     * 
     * @param id 集卡国家成本系数与额外固定金额主键
     * @return 结果
     */
    @Override
    public int deleteCgoTruckCountryCoefficientById(Long id)
    {
        return cgoTruckCountryCoefficientMapper.deleteCgoTruckCountryCoefficientById(id);
    }
}
