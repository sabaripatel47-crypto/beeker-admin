package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;

import com.ruoyi.cargo.service.ITruckPriceCalculationService;
import com.ruoyi.cargo.service.ICoefficientService;
import com.ruoyi.cargo.service.IGoogleMapsService;
import com.ruoyi.user.service.ICgoCompanyUserInfoService;
import com.ruoyi.user.service.ICgoCompanyInfoService;
import com.ruoyi.user.domain.CgoCompanyUserInfo;
import com.ruoyi.user.domain.CgoCompanyInfo;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.core.domain.entity.SysUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 集卡价格计算服务实现
 *
 * @author A1
 * @date 2025-01-24
 */
@Service
public class TruckPriceCalculationServiceImpl implements ITruckPriceCalculationService
{
    private static final Logger log = LoggerFactory.getLogger(TruckPriceCalculationServiceImpl.class);

    @Autowired
    private ICoefficientService coefficientService;

    @Autowired
    private IGoogleMapsService googleMapsService;

    @Autowired
    private ICgoCompanyUserInfoService cgoCompanyUserInfoService;

    @Autowired
    private ICgoCompanyInfoService cgoCompanyInfoService;


    /**
     * 计算路程距离
     *
     * @param originLat 起点纬度
     * @param originLng 起点经度
     * @param destinationLat 终点纬度
     * @param destinationLng 终点经度
     * @return 距离（公里）
     */
    @Override
    public Double calculateDistance(BigDecimal originLat, BigDecimal originLng,
                                   BigDecimal destinationLat, BigDecimal destinationLng)
    {
        return googleMapsService.calculateDistance(originLat, originLng, destinationLat, destinationLng);
    }

    /**
     * 计算实际行驶距离
     *
     * @param googleDistance Google Maps计算的距离
     * @return 实际行驶距离（公里）
     */
    @Override
    public Double calculateActualDistance(Double googleDistance)
    {
        BigDecimal kmCoefficient = coefficientService.getKmCoefficient();
        return googleDistance * kmCoefficient.doubleValue();
    }

    /**
     * 获取成本系数
     *
     * @param countryCode 国家代码
     * @return 成本系数
     */
    @Override
    public BigDecimal getCostCoefficient(String countryCode)
    {
        return coefficientService.getCostCoefficientByCountryCode(countryCode);
    }

    /**
     * 获取利润系数
     *
     * @param userName 用户名
     * @return 利润系数
     */
    @Override
    public BigDecimal getProfitCoefficient(String userName)
    {
        String levelCode = coefficientService.getCompanyLevelByUserName(userName);
        return coefficientService.getProfitCoefficientByLevelCode(levelCode);
    }

    /**
     * 获取路程系数
     *
     * @return 路程系数
     */
    @Override
    public BigDecimal getKmCoefficient()
    {
        return coefficientService.getKmCoefficient();
    }

    /**
     * 获取固定费用
     *
     * @param countryCode 国家代码
     * @return 固定费用
     */
    @Override
    public BigDecimal getFixedFee(String countryCode)
    {
        return coefficientService.getFixedFeeByCountryCode(countryCode);
    }

    /**
     * 获取起步价
     *
     * @param countryCode 国家代码
     * @return 起步价
     */
    @Override
    public BigDecimal getStartPrice(String countryCode)
    {
        return coefficientService.getStartPriceByCountryCode(countryCode);
    }

    /**
     * 计算总价格
     *
     * @param actualDistance 实际行驶距离
     * @param costCoefficient 成本系数
     * @param profitCoefficient 利润系数
     * @param fixedFee 固定费用
     * @param extraPrice 额外路程费用
     * @return 总价格
     */
    @Override
    public BigDecimal calculateTotalPrice(Double actualDistance, BigDecimal costCoefficient,
                                        BigDecimal profitCoefficient, BigDecimal fixedFee,
                                        BigDecimal extraPrice)
    {
        // 总价格 = 卡车实际行驶公里数 * 成本系数 * 利润系数 + 额外固定费用 + 额外路程费用
        BigDecimal basePrice = new BigDecimal(actualDistance.toString())
                .multiply(costCoefficient)
                .multiply(profitCoefficient);

        BigDecimal totalPrice = basePrice.add(fixedFee != null ? fixedFee : BigDecimal.ZERO)
                .add(extraPrice != null ? extraPrice : BigDecimal.ZERO);

        return totalPrice.setScale(2, java.math.RoundingMode.HALF_UP);
    }

    /**
     * 经停点额外费用计算已移除
     * 根据需求15：由于不需要再去判断经停点是否在原定路线，所以计算价格的时候不需要再加上经停点所产生的80欧元的费用
     */

    /**
     * 获取客户企业等级
     * 参照散货订单中的判断逻辑，通过token获取userName，然后与cgo_company_user_info表中的email字段匹配
     * 如果能够找到数据，那么证明是企业用户，如果没有找到就是管理员
     */
    @Override
    public String getCustomerLevel()
    {
        try {
            // 从token中获取用户名
            String userName = SecurityUtils.getUsername();
            if (userName == null || userName.isEmpty()) {
                SysUser currentUser = SecurityUtils.getLoginUser().getUser();
                userName = currentUser.getUserName();
            }

            // 根据userName查询企业用户信息
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByUserName(userName);

            if (userInfo != null) {
                // 企业用户，通过企业等级查询利润系数
                if (userInfo.getCompanyId() != null) {
                    CgoCompanyInfo companyInfo = cgoCompanyInfoService.selectCgoCompanyInfoById(userInfo.getCompanyId());
                    if (companyInfo != null) {
                        return companyInfo.getClientRating();
                    }
                }
            } else {
                // 管理员，企业等级按照V5计算
                return "V5";
            }
        } catch (Exception e) {
            log.error("获取客户企业等级失败: {}", e.getMessage());
        }
        return null; // 默认等级
    }

    /**
     * 获取客户企业等级的利润系数
     */
    @Override
    public BigDecimal getCustomerLevelCoefficient()
    {
        String customerLevel = getCustomerLevel();
        if (customerLevel == null) {
            throw new IllegalArgumentException("获取客户企业等级失败");
        }
        return coefficientService.getProfitCoefficientByLevelCode(customerLevel);
    }
}
