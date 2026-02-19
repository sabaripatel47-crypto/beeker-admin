package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

import com.ruoyi.cargo.domain.CgoTruckCountryCoefficient;
import com.ruoyi.cargo.domain.CgoTruckLevelCoefficient;
import com.ruoyi.cargo.domain.CgoTruckKmCoefficient;
import com.ruoyi.user.domain.CgoCompanyUserInfo;
import com.ruoyi.user.domain.CgoCompanyInfo;
import com.ruoyi.cargo.mapper.CgoTruckCountryCoefficientMapper;
import com.ruoyi.cargo.mapper.CgoTruckLevelCoefficientMapper;
import com.ruoyi.cargo.mapper.CgoTruckKmCoefficientMapper;
import com.ruoyi.user.mapper.CgoCompanyUserInfoMapper;
import com.ruoyi.user.mapper.CgoCompanyInfoMapper;
import com.ruoyi.cargo.service.ICoefficientService;
import com.ruoyi.common.core.redis.RedisCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.concurrent.TimeUnit;

/**
 * 系数服务实现类
 *
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CoefficientServiceImpl implements ICoefficientService
{
    @Autowired
    private CgoTruckCountryCoefficientMapper countryCoefficientMapper;

    @Autowired
    private CgoTruckLevelCoefficientMapper levelCoefficientMapper;

    @Autowired
    private CgoTruckKmCoefficientMapper kmCoefficientMapper;

    @Autowired
    private CgoCompanyUserInfoMapper companyUserInfoMapper;

    @Autowired
    private CgoCompanyInfoMapper companyInfoMapper;

    @Autowired
    private RedisCache redisCache;

    /**
     * 根据国家代码获取成本系数
     *
     * @param countryCode 国家代码
     * @return 成本系数
     */
    @Override
    public BigDecimal getCostCoefficientByCountryCode(String countryCode)
    {
        if (countryCode == null || countryCode.isEmpty()) {
            return null;
        }

        CgoTruckCountryCoefficient countryCoefficient = countryCoefficientMapper.selectCgoTruckCountryCoefficientByCountryCode(countryCode);
        if (countryCoefficient != null && countryCoefficient.getCostCoefficient() != null) {
            return countryCoefficient.getCostCoefficient();
        }

        return null;
    }

    /**
     * 根据国家代码获取固定费用
     *
     * @param countryCode 国家代码
     * @return 固定费用
     */
    @Override
    public BigDecimal getFixedFeeByCountryCode(String countryCode)
    {
        if (countryCode == null || countryCode.isEmpty()) {
            return null;
        }

        CgoTruckCountryCoefficient countryCoefficient = countryCoefficientMapper.selectCgoTruckCountryCoefficientByCountryCode(countryCode);
        if (countryCoefficient != null && countryCoefficient.getFixedFeeAmount() != null) {
            return countryCoefficient.getFixedFeeAmount();
        }

        return null;
    }

    /**
     * 根据国家代码获取起步价
     *
     * @param countryCode 国家代码
     * @return 起步价
     */
    @Override
    public BigDecimal getStartPriceByCountryCode(String countryCode)
    {
        if (countryCode == null || countryCode.isEmpty()) {
            return BigDecimal.ZERO; // 默认起步价为0
        }

        CgoTruckCountryCoefficient countryCoefficient = countryCoefficientMapper.selectCgoTruckCountryCoefficientByCountryCode(countryCode);
        if (countryCoefficient != null && countryCoefficient.getStartPrice() != null) {
            return countryCoefficient.getStartPrice();
        }

        return BigDecimal.ZERO; // 默认起步价为0
    }

    /**
     * 根据企业等级获取利润系数
     *
     * @param levelCode 企业等级代码
     * @return 利润系数
     */
    @Override
    public BigDecimal getProfitCoefficientByLevelCode(String levelCode)
    {
        if (levelCode == null || levelCode.isEmpty()) {
            return BigDecimal.ONE; // 默认利润系数为1
        }

        CgoTruckLevelCoefficient levelCoefficient = levelCoefficientMapper.selectCgoTruckLevelCoefficientByLevelCode(levelCode);
        if (levelCoefficient != null && levelCoefficient.getProfitCoefficient() != null) {
            return levelCoefficient.getProfitCoefficient();
        }

        return BigDecimal.ONE; // 默认利润系数为1
    }

    /**
     * 获取公里系数
     * 从cgo_truck_km_coefficient表中获取系数区间，然后随机生成一个值
     *
     * @return 公里系数
     */
    @Override
    public BigDecimal getKmCoefficient()
    {
        List<CgoTruckKmCoefficient> kmCoefficients = kmCoefficientMapper.selectCgoTruckKmCoefficientList(new CgoTruckKmCoefficient());

        if (kmCoefficients != null && !kmCoefficients.isEmpty()) {
            CgoTruckKmCoefficient kmCoefficient = kmCoefficients.get(0); // 取第一个配置
            BigDecimal start = kmCoefficient.getCoefficientRangeStart();
            BigDecimal end = kmCoefficient.getCoefficientRangeEnd();

            if (start != null && end != null) {
                // 生成随机数
                Random random = new Random();
                double randomValue = start.doubleValue() + (end.doubleValue() - start.doubleValue()) * random.nextDouble();
                return BigDecimal.valueOf(randomValue).setScale(2, java.math.RoundingMode.HALF_UP);
            }
        }

        // 默认公里系数为1.07
        return new BigDecimal("1.07");
    }

    /**
     * 获取公里系数（支持Redis缓存）
     * 先从Redis中获取，如果没有则生成并保存到Redis
     *
     * @param redisKey Redis键
     * @return 公里系数
     */
    @Override
    public BigDecimal getKmCoefficient(String redisKey)
    {
        if (redisKey == null || redisKey.isEmpty()) {
            // 如果Redis Key为空，则使用原来的逻辑
            return getKmCoefficient();
        }

        // 1. 先从Redis中获取
        BigDecimal cachedCoefficient = redisCache.getCacheObject(redisKey);
        if (cachedCoefficient != null) {
            return cachedCoefficient;
        }

        // 2. Redis中没有，则生成新的公里系数
        BigDecimal kmCoefficient = getKmCoefficient();

        // 3. 保存到Redis，过期时间1小时
        redisCache.setCacheObject(redisKey, kmCoefficient, 1, TimeUnit.HOURS);

        return kmCoefficient;
    }

    /**
     * 根据用户名获取企业等级
     *
     * @param userName 用户名
     * @return 企业等级代码
     */
    @Override
    public String getCompanyLevelByUserName(String userName)
    {
        if (userName == null || userName.isEmpty()) {
            return "V1"; // 默认等级为V1
        }

        // 1. 根据用户名查询用户信息
        CgoCompanyUserInfo userInfo = companyUserInfoMapper.selectCgoCompanyUserInfoByUserName(userName);
        if (userInfo == null || userInfo.getCompanyId() == null) {
            return "V1"; // 默认等级为V1
        }

        // 2. 根据公司ID查询企业信息
        CgoCompanyInfo companyInfo = companyInfoMapper.selectCgoCompanyInfoById(userInfo.getCompanyId());
        if (companyInfo == null || companyInfo.getClientRating() == null) {
            return "V1"; // 默认等级为V1
        }

        return companyInfo.getClientRating();
    }
}
