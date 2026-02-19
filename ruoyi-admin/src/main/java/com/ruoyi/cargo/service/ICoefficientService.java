package com.ruoyi.cargo.service;

import java.math.BigDecimal;

/**
 * 系数服务接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICoefficientService 
{
    /**
     * 根据国家代码获取成本系数
     * 
     * @param countryCode 国家代码
     * @return 成本系数
     */
    BigDecimal getCostCoefficientByCountryCode(String countryCode);

    /**
     * 根据国家代码获取固定费用
     * 
     * @param countryCode 国家代码
     * @return 固定费用
     */
    BigDecimal getFixedFeeByCountryCode(String countryCode);

    /**
     * 根据国家代码获取起步价
     * 
     * @param countryCode 国家代码
     * @return 起步价
     */
    BigDecimal getStartPriceByCountryCode(String countryCode);

    /**
     * 根据企业等级获取利润系数
     * 
     * @param levelCode 企业等级代码
     * @return 利润系数
     */
    BigDecimal getProfitCoefficientByLevelCode(String levelCode);

    /**
     * 获取公里系数
     * 
     * @return 公里系数
     */
    BigDecimal getKmCoefficient();

    /**
     * 获取公里系数（支持Redis缓存）
     * 先从Redis中获取，如果没有则生成并保存到Redis
     * 
     * @param redisKey Redis键
     * @return 公里系数
     */
    BigDecimal getKmCoefficient(String redisKey);

    /**
     * 根据用户名获取企业等级
     * 
     * @param userName 用户名
     * @return 企业等级代码
     */
    String getCompanyLevelByUserName(String userName);
}
