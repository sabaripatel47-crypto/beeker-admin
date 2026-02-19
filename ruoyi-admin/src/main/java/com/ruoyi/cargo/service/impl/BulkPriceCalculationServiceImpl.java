package com.ruoyi.cargo.service.impl;

import java.util.List;
import java.util.Random;
import java.math.BigDecimal;

import com.ruoyi.cargo.domain.CgoBulkBaseCoefficient;
import com.ruoyi.cargo.domain.CgoBulkCountryCoefficient;
import com.ruoyi.cargo.domain.CgoBulkKmCoefficient;
import com.ruoyi.cargo.domain.CgoBulkRequirement;
import com.ruoyi.cargo.domain.CgoBulkCarTypeCoefficient;
import com.ruoyi.cargo.domain.CgoBulkCargoDistanceRange;
import com.ruoyi.cargo.domain.CgoBulkProfitCoefficient;
import com.ruoyi.cargo.domain.CgoBulkPackageUnitType;
import com.ruoyi.cargo.domain.dto.BulkQuotationRequest;
import com.ruoyi.cargo.domain.dto.BulkQuotationResponse;
import com.ruoyi.cargo.mapper.CgoBulkBaseCoefficientMapper;
import com.ruoyi.cargo.mapper.CgoBulkLoadingMeterMapper;
import com.ruoyi.cargo.mapper.CgoBulkWeightLoadingMeterMapper;
import com.ruoyi.cargo.mapper.CgoBulkCountryCoefficientMapper;
import com.ruoyi.cargo.mapper.CgoBulkKmCoefficientMapper;
import com.ruoyi.cargo.mapper.CgoBulkLevelCoefficientMapper;
import com.ruoyi.cargo.mapper.CgoBulkRequirementMapper;
import com.ruoyi.cargo.mapper.CgoBulkPackageUnitTypeMapper;
import com.ruoyi.cargo.mapper.CgoBulkCarTypeCoefficientMapper;
import com.ruoyi.cargo.mapper.CgoBulkCargoDistanceRangeMapper;
import com.ruoyi.cargo.mapper.CgoBulkProfitCoefficientMapper;
import com.ruoyi.cargo.service.IBulkPriceCalculationService;
import com.ruoyi.cargo.service.ICoefficientService;
import com.ruoyi.cargo.service.IGoogleMapsService;
import com.ruoyi.cargo.service.ITruckPriceCalculationService;
import com.ruoyi.user.service.ICgoCompanyUserInfoService;
import com.ruoyi.user.service.ICgoCompanyInfoService;
import com.ruoyi.user.domain.CgoCompanyUserInfo;
import com.ruoyi.user.domain.CgoCompanyInfo;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.cargo.domain.CgoEuropePostcodes;
import com.ruoyi.cargo.mapper.CgoEuropePostcodesMapper;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.core.redis.RedisCache;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.concurrent.TimeUnit;

/**
 * 散货价格计算Service业务层处理
 *
 * @author A1
 * @date 2025-01-24
 */
@Service
public class BulkPriceCalculationServiceImpl implements IBulkPriceCalculationService
{
    private static final Logger log = LoggerFactory.getLogger(BulkPriceCalculationServiceImpl.class);

    @Autowired
    private CgoBulkBaseCoefficientMapper cgoBulkBaseCoefficientMapper;

    @Autowired
    private CgoBulkLoadingMeterMapper cgoBulkLoadingMeterMapper;

    @Autowired
    private CgoBulkWeightLoadingMeterMapper cgoBulkWeightLoadingMeterMapper;

    @Autowired
    private CgoBulkCountryCoefficientMapper cgoBulkCountryCoefficientMapper;

    @Autowired
    private CgoBulkKmCoefficientMapper cgoBulkKmCoefficientMapper;

    @Autowired
    private CgoBulkLevelCoefficientMapper cgoBulkLevelCoefficientMapper;

    @Autowired
    private CgoBulkRequirementMapper cgoBulkRequirementMapper;

    @Autowired
    private CgoBulkPackageUnitTypeMapper cgoBulkPackageUnitTypeMapper;

    @Autowired
    private IGoogleMapsService googleMapsService;

    @Autowired
    private ICgoCompanyUserInfoService cgoCompanyUserInfoService;

    @Autowired
    private ICgoCompanyInfoService cgoCompanyInfoService;


    @Autowired
    private CgoEuropePostcodesMapper cgoEuropePostcodesMapper;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private ITruckPriceCalculationService truckPriceCalculationService;

    @Autowired
    private ICoefficientService coefficientService;

    @Autowired
    private CgoBulkCarTypeCoefficientMapper cgoBulkCarTypeCoefficientMapper;

    @Autowired
    private CgoBulkCargoDistanceRangeMapper cgoBulkCargoDistanceRangeMapper;

    @Autowired
    private CgoBulkProfitCoefficientMapper cgoBulkProfitCoefficientMapper;


    /**
     * 计算散货价格（标准和加快运输方式）
     *
     * @param request 询价请求
     * @return 价格响应
     */
    @Override
    public BulkQuotationResponse calculateStandardPrice(BulkQuotationRequest request)
    {
        try {
            // 获取基础系数
            CgoBulkBaseCoefficient baseCoefficient = cgoBulkBaseCoefficientMapper.selectFirstValidCgoBulkBaseCoefficient();
            if (baseCoefficient == null) {
                log.error("配置缺失无法计算价格，请联系管理员");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 计算Google Maps路程距离
            Double googleDistance = calculateGoogleDistance(
                request.getPickUpLocation(),
                request.getDeliveryLocation()
            );
            if (googleDistance == null || googleDistance <= 0) {
                log.error("配置缺失无法计算价格，请联系管理员");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 计算Loading Meter
            Double totalLoadingMeter = calculateLoadingMeter(request.getCargoList());
            if (totalLoadingMeter == null || totalLoadingMeter <= 0) {
                log.error("货物数据不在合理范围内，请联系管理员");
                return buildInvalidSizeResponse("由于货物规格特殊，故报价为0，请继续操作生成询价或订单记录，稍后会有客服与您联系");
            }

            // 计算货物总重量
            Double totalWeight = calculateTotalWeight(request.getCargoList());
            if (totalWeight == null || totalWeight <= 0) {
                log.error("货物数据不在合理范围内，请联系管理员");
                return buildInvalidSizeResponse("由于货物规格特殊，故报价为0，请继续操作生成询价或订单记录，稍后会有客服与您联系");
            }

            // totalLoadingMeter大小校验
            Double maxLoadingMeter = cgoBulkLoadingMeterMapper.selectMaxLoadingMeter();
            if (maxLoadingMeter != null && totalLoadingMeter.compareTo(maxLoadingMeter) > 0) {
                log.error("货物尺寸不合理，特殊尺寸货物询价请联系管理员");
                return buildInvalidSizeResponse("由于货物规格特殊，故报价为0，请继续操作生成询价或订单记录，稍后会有客服与您联系");
            }

            // totalWeight大小校验
            Double maxWeight = cgoBulkWeightLoadingMeterMapper.selectMaxWeight();
            if (maxWeight != null && totalWeight.compareTo(maxWeight) > 0) {
                log.error("货物尺寸不合理，特殊尺寸货物询价请联系管理员");
                return buildInvalidSizeResponse("由于货物规格特殊，故报价为0，请继续操作生成询价或订单记录，稍后会有客服与您联系");
            }

            //判断订单距离是否小于基础距离，小于则取基础距离
            Double distance = BigDecimal.valueOf(googleDistance).compareTo(baseCoefficient.getBaseMileage()) < 0 ? baseCoefficient.getBaseMileage().doubleValue() : googleDistance;

            // 计算里程价格
            BigDecimal mileagePrice = BigDecimal.valueOf(distance).multiply(baseCoefficient.getPricePerKm());

            // 获取Loading Meter和Weight的额外价格系数，用于保存到订单中
            BigDecimal loadingMeterExtraPriceRatio = cgoBulkLoadingMeterMapper.selectExtraPriceRatioByLoadingMeter(totalLoadingMeter);
            if (loadingMeterExtraPriceRatio == null) {
                loadingMeterExtraPriceRatio = BigDecimal.ZERO;
            }
            BigDecimal weightExtraPriceRatio = cgoBulkWeightLoadingMeterMapper.selectValueByWeightAndLoadingMeter(totalWeight, totalLoadingMeter);
            if (weightExtraPriceRatio == null) {
                weightExtraPriceRatio = BigDecimal.ZERO;
            }

            // 计算Loading Meter额外价格
            BigDecimal loadingMeterExtraPrice = calculateLoadingMeterExtraPrice(loadingMeterExtraPriceRatio, distance, baseCoefficient);

            // 计算Weight额外价格
            BigDecimal weightExtraPrice = calculateWeightExtraPrice(weightExtraPriceRatio, distance, baseCoefficient);

            // 5. 获取利润系数（基于当前用户的企业等级）
            String customerLevel = truckPriceCalculationService.getCustomerLevel();
            BigDecimal profitCoefficient = coefficientService.getProfitCoefficientByLevelCode(customerLevel);
            if(profitCoefficient == null){
                log.error("利润系数缺失");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 计算运输价格
            BigDecimal transportPrice = baseCoefficient.getPriceBase().add(mileagePrice).add(loadingMeterExtraPrice).add(weightExtraPrice);

            // 检查最低价格门槛
            if (transportPrice.compareTo(baseCoefficient.getLowestPriceThreshold()) < 0) {
                transportPrice = baseCoefficient.getLowestPriceThreshold();
            }

            // 乘以客户权级利润系数
            transportPrice = transportPrice.multiply(profitCoefficient);

            // 如果是加快运输，加上Premium Extra Price
            if (request.getTransportType() == 1) {
                transportPrice = transportPrice.add(baseCoefficient.getPremiumExtraPrice());
            }

            // 计算额外需求价格详情
            ExtraRequirementPriceDetails extraDetails = calculateExtraRequirementPriceDetails(request.getExtraRequirements());
            BigDecimal extraRequirementPrice = extraDetails.getAppointmentCollection().add(extraDetails.getAppointmentDelivery())
                                         .add(extraDetails.getCallBeforeDelivery()).add(extraDetails.getClimateProtectionContributionPrice())
                                         .add(extraDetails.getAdrPrice()).add(extraDetails.getPrivateConsigneePrice()).add(extraDetails.getPickUpTodayPrice());

            // 设置保险系数
            List<CgoBulkRequirement> requirements = cgoBulkRequirementMapper.selectAllValidCgoBulkRequirement();
            BigDecimal insuranceCoefficient = getRequirementPrice(requirements, "insurance_coefficient");
            BigDecimal perPalletExchangePrice = getRequirementPrice(requirements, "per_pallet_exchange_price");
            //保险价值
            BigDecimal insuranceValue = request.getExtraRequirements().getInsuranceValue();

            // 计算保险费用
            BigDecimal insurancePrice = BigDecimal.ZERO;
            if (request.getExtraRequirements() != null &&
                request.getExtraRequirements().getIsInsurance() != null &&
                request.getExtraRequirements().getIsInsurance() == 1) {
                // 计算保险费用：(ceil(保险价值/1000) * insuranceCoefficient) + 35
                BigDecimal baseValue = insuranceValue.compareTo(BigDecimal.valueOf(1000)) < 0 ?
                        BigDecimal.valueOf(1000) : insuranceValue;
                BigDecimal units = baseValue.divide(BigDecimal.valueOf(1000), 0, BigDecimal.ROUND_UP);
                insurancePrice = units.multiply(insuranceCoefficient).add(BigDecimal.valueOf(35));
            }

            // 计算托盘置换费用
            BigDecimal palletExchangePrice = BigDecimal.ZERO;
            if (request.getExtraRequirements() != null &&
                request.getExtraRequirements().getIsPalletExchange() != null &&
                request.getExtraRequirements().getIsPalletExchange() == 1) {
                palletExchangePrice = perPalletExchangePrice.multiply(BigDecimal.valueOf(request.getExtraRequirements().getPalletExchangeCount()));
            }

            // 计算总价格
            BigDecimal totalPrice = transportPrice.add(extraRequirementPrice).add(insurancePrice).add(palletExchangePrice);

            // 构建响应
            BulkQuotationResponse response = new BulkQuotationResponse(true, "价格计算成功");
            response.setTransportPrice(transportPrice);
            response.setExtraRequirementPrice(extraRequirementPrice);
            response.setAppointmentCollection(extraDetails.getAppointmentCollection());
            response.setAppointmentDelivery(extraDetails.getAppointmentDelivery());
            response.setCallBeforeDeliveryPrice(extraDetails.getCallBeforeDelivery());
            response.setInsurancePrice(insurancePrice);
            response.setClimateProtectionContributionPrice(extraDetails.getClimateProtectionContributionPrice());
            response.setPalletExchangePrice(palletExchangePrice);
            response.setAdrPrice(extraDetails.getAdrPrice());
            response.setPerPalletExchangePrice(perPalletExchangePrice);
            response.setPickUpTodayPrice(extraDetails.getPickUpTodayPrice());
            response.setPrivateConsigneePrice(extraDetails.getPrivateConsigneePrice());
            response.setTotalPrice(totalPrice);
            response.setMileage(BigDecimal.valueOf(distance));
            response.setGoogleDistance(googleDistance);
            response.setTotalWeight(totalWeight);
            response.setTotalLoadingMeter(totalLoadingMeter);

            // 保存计算时使用的系数
            response.setBaseExtraPrice(baseCoefficient.getBaseExtraPrice());
            response.setLowestPriceThreshold(baseCoefficient.getLowestPriceThreshold());
            response.setPremiumExtraPrice(baseCoefficient.getPremiumExtraPrice());
            response.setExtraPricePerKm(baseCoefficient.getExtraPricePerKm());
            response.setPricePerKm(baseCoefficient.getPricePerKm());
            response.setPriceBase(baseCoefficient.getPriceBase());
            response.setBaseMileage(baseCoefficient.getBaseMileage());
            response.setInsuranceCoefficient(insuranceCoefficient);
            // 保存Loading Meter和Weight的额外价格系数
            response.setLoadingMeterExtraPriceRatio(loadingMeterExtraPriceRatio);
            response.setWeightExtraPriceRatio(weightExtraPriceRatio);
            response.setCustomerLevel(customerLevel);
            response.setLevelCoefficient(profitCoefficient); // 设置利润系数

            return response;

        } catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }  catch (Exception e) {
            log.error("计算标准价格失败: {}", e.getMessage(), e);
            return new BulkQuotationResponse(false, "配置缺失无法计算价格，请联系管理员");
        }
    }

    /**
     * 计算散货价格（直送运输方式）
     *
     * @param request 询价请求
     * @return 价格响应
     */
    @Override
    public BulkQuotationResponse calculateDirectPrice(BulkQuotationRequest request)
    {
        try {
            // 计算Google Maps路程距离
            Double googleDistance = calculateGoogleDistance(
                request.getPickUpLocation(),
                request.getDeliveryLocation()
            );
            if (googleDistance == null || googleDistance <= 0) {
                log.error("配置缺失无法计算价格，请联系管理员");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 生成Redis Key：PickUpLocation + DeliveryLocation + userId
            String pickUpLoc = request.getPickUpLocation() != null ? request.getPickUpLocation() : "";
            String deliveryLoc = request.getDeliveryLocation() != null ? request.getDeliveryLocation() : "";
            Long userId = SecurityUtils.getUserId();
            String redisKey = "bulk_km_coefficient:" + pickUpLoc + ":" + deliveryLoc + ":" + userId;

            // 获取公里系数（先从Redis中获取，如果没有则生成并保存）
            BigDecimal kmCoefficientValue = null;
            // 1. 先从Redis中获取
            kmCoefficientValue = redisCache.getCacheObject(redisKey);

            if (kmCoefficientValue == null) {
                // 2. Redis中没有，则从数据库获取配置并生成随机值
                CgoBulkKmCoefficient kmCoefficient = cgoBulkKmCoefficientMapper.selectFirstValidCgoBulkKmCoefficient();
                if (kmCoefficient == null) {
                    log.error("配置缺失无法计算价格，请联系管理员");
                    throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
                }

                // 生成随机公里系数
                Random random = new Random();
                kmCoefficientValue = kmCoefficient.getCoefficientRangeStart().add(
                    kmCoefficient.getCoefficientRangeEnd().subtract(kmCoefficient.getCoefficientRangeStart()).multiply(BigDecimal.valueOf(random.nextDouble()))).setScale(2, java.math.RoundingMode.HALF_UP);

                // 3. 保存到Redis，过期时间1小时
                redisCache.setCacheObject(redisKey, kmCoefficientValue, 1, TimeUnit.HOURS);
            }

            // 计算实际路程距离（Google距离 * 路程系数）
            Double actualDistance = googleDistance * kmCoefficientValue.doubleValue();

            // 获取提货国家成本系数
            CgoBulkCountryCoefficient pickupCountryCoeff = cgoBulkCountryCoefficientMapper
//                .selectCgoBulkCountryCoefficientByCountryCode(request.getPickupAddress().getCompanyCountry());
                .selectCgoBulkCountryCoefficientByCountryCode(parseAddressFormat(request.getPickUpLocation()).getCountryCode());
            if (pickupCountryCoeff == null) {
                log.error("配置缺失无法计算价格，请联系管理员");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 获取客户企业等级和利润系数，和集卡用同一个利润系数表
            String customerLevel = truckPriceCalculationService.getCustomerLevel();
            BigDecimal profitCoefficient = coefficientService.getProfitCoefficientByLevelCode(customerLevel);
            if (profitCoefficient == null) {
                profitCoefficient = BigDecimal.ONE; // 默认利润系数
            }

            // 计算运输价格 = 卡车实际行驶公里数 * 成本系数 * 利润系数 + 额外场站固定费用
            BigDecimal transportPrice = BigDecimal.valueOf(actualDistance).multiply(pickupCountryCoeff.getCostCoefficient()).multiply(profitCoefficient);

            // 提货国家额外固定费用
            CgoBulkCountryCoefficient pickupCoeff = cgoBulkCountryCoefficientMapper
                    .selectCgoBulkCountryCoefficientByCountryCode(parseAddressFormat(request.getPickUpLocation()).getCountryCode());
            // 送货国家额外固定费用
            CgoBulkCountryCoefficient deliveryCoeff = cgoBulkCountryCoefficientMapper
                    .selectCgoBulkCountryCoefficientByCountryCode(parseAddressFormat(request.getDeliveryLocation()).getCountryCode());
            // 计算额外固定费用
            BigDecimal extraFixedFee = pickupCoeff.getFixedFeeAmount().add(deliveryCoeff.getFixedFeeAmount());

            transportPrice = transportPrice.add(extraFixedFee);

            // 检查起步价
            if (transportPrice.compareTo(pickupCountryCoeff.getStartPrice()) < 0) {
                transportPrice = pickupCountryCoeff.getStartPrice();
            }

            // 计算额外需求价格详情
            ExtraRequirementPriceDetails extraDetails = calculateExtraRequirementPriceDetails(request.getExtraRequirements());
            BigDecimal extraRequirementPrice = extraDetails.getAppointmentCollection().add(extraDetails.getAppointmentDelivery())
                                         .add(extraDetails.getCallBeforeDelivery()).add(extraDetails.getClimateProtectionContributionPrice())
                                         .add(extraDetails.getAdrPrice()).add(extraDetails.getPickUpTodayPrice().add(extraDetails.getPrivateConsigneePrice()));

            // 设置保险系数
            List<CgoBulkRequirement> requirements = cgoBulkRequirementMapper.selectAllValidCgoBulkRequirement();
            BigDecimal insuranceCoefficient = getRequirementPrice(requirements, "insurance_coefficient");
            BigDecimal perPalletExchangePrice = getRequirementPrice(requirements, "per_pallet_exchange_price");
            //保险价值
            BigDecimal insuranceValue = request.getExtraRequirements().getInsuranceValue();

            // 计算保险费用
            BigDecimal insurancePrice = BigDecimal.ZERO;
            if (request.getExtraRequirements() != null &&
                request.getExtraRequirements().getIsInsurance() != null &&
                request.getExtraRequirements().getIsInsurance() == 1) {
                // 计算保险费用：(ceil(保险价值/1000) * insuranceCoefficient) + 35
                BigDecimal baseValue = insuranceValue.compareTo(BigDecimal.valueOf(1000)) < 0 ?
                        BigDecimal.valueOf(1000) : insuranceValue;
                BigDecimal units = baseValue.divide(BigDecimal.valueOf(1000), 0, BigDecimal.ROUND_UP);
                insurancePrice = units.multiply(insuranceCoefficient).add(BigDecimal.valueOf(35));
            }

            // 计算托盘置换费用
            BigDecimal palletExchangePrice = BigDecimal.ZERO;
            if (request.getExtraRequirements() != null &&
                request.getExtraRequirements().getIsPalletExchange() != null &&
                request.getExtraRequirements().getIsPalletExchange() == 1) {
                palletExchangePrice = perPalletExchangePrice.multiply(BigDecimal.valueOf(request.getExtraRequirements().getPalletExchangeCount()));
            }

            // 计算总价格
            BigDecimal totalPrice = transportPrice.add(extraRequirementPrice).add(insurancePrice).add(palletExchangePrice);

            // 计算货物总重量
            Double totalWeight = calculateTotalWeight(request.getCargoList());
            if (totalWeight == null || totalWeight <= 0) {
                log.error("配置缺失无法计算价格，请联系管理员");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 构建响应
            BulkQuotationResponse response = new BulkQuotationResponse(true, "价格计算成功");
            response.setExtraRequirementPrice(extraRequirementPrice);
            response.setTransportPrice(transportPrice);
            response.setAppointmentCollection(extraDetails.getAppointmentCollection());
            response.setAppointmentDelivery(extraDetails.getAppointmentDelivery());
            response.setCallBeforeDelivery(extraDetails.getCallBeforeDelivery());
            response.setInsurancePrice(insurancePrice);
            response.setClimateProtectionContributionPrice(extraDetails.getClimateProtectionContributionPrice());
            response.setPalletExchangePrice(palletExchangePrice);
            response.setAdrPrice(extraDetails.getAdrPrice());
            response.setPerPalletExchangePrice(perPalletExchangePrice);
            response.setPickUpTodayPrice(extraDetails.getPickUpTodayPrice());
            response.setPrivateConsigneePrice(extraDetails.getPrivateConsigneePrice());
            response.setTotalPrice(totalPrice);
            response.setMileage(BigDecimal.valueOf(actualDistance));
            response.setGoogleDistance(googleDistance);
            response.setTotalWeight(totalWeight);

            // 保存直送运输计算时使用的系数
            response.setKmCoefficient(kmCoefficientValue);
            response.setPickPrice(pickupCoeff.getFixedFeeAmount());
            response.setDropPrice(deliveryCoeff.getFixedFeeAmount());
            response.setCostCoefficient(pickupCoeff.getCostCoefficient());
            response.setStartPrice(pickupCoeff.getStartPrice());
            response.setCustomerLevel(customerLevel);
            response.setLevelCoefficient(profitCoefficient); // 设置利润系数
            response.setActualDistance(actualDistance);
            response.setInsuranceCoefficient(insuranceCoefficient);

            return response;

        } catch (IllegalArgumentException e){
            return buildInvalidSizeResponse(e.getMessage());
        }catch (Exception e) {
            log.error("计算直送价格失败: {}", e.getMessage(), e);
            return new BulkQuotationResponse(false, "配置缺失无法计算价格，请联系管理员");
        }
    }

    /**
     * 构建尺寸不合理时的统一响应
     */
    private BulkQuotationResponse buildInvalidSizeResponse(String message) {
        BulkQuotationResponse response = new BulkQuotationResponse(true, message);
        response.setTotalPrice(BigDecimal.ZERO);
        return response;
    }

    /**
     * 计算散货价格（直送运输方式 - 新逻辑）
     *
     * @param request 询价请求
     * @return 价格响应
     */
    @Override
    public BulkQuotationResponse calculateNewDirectPrice(BulkQuotationRequest request)
    {
        try {
            // 1. 计算Loading Meter和货物总重量
            Double totalLoadingMeter = calculateLoadingMeter(request.getCargoList());
            if (totalLoadingMeter == null || totalLoadingMeter <= 0) {
                log.error("货物数据totalLoadingMeter不在合理范围内，请联系管理员");
                return buildInvalidSizeResponse("由于货物规格特殊，故报价为0，请继续操作生成询价或订单记录，稍后会有客服与您联系");
            }

            Double totalWeight = calculateTotalWeight(request.getCargoList());
            if (totalWeight == null || totalWeight <= 0) {
                log.error("货物数据totalWeight不在合理范围内，请联系管理员");
                return buildInvalidSizeResponse("由于货物规格特殊，故报价为0，请继续操作生成询价或订单记录，稍后会有客服与您联系");
            }

            // totalLoadingMeter大小校验
            Double maxLoadingMeter = cgoBulkLoadingMeterMapper.selectMaxLoadingMeter();
            if (maxLoadingMeter != null && totalLoadingMeter.compareTo(maxLoadingMeter) > 0) {
                log.error("totalLoadingMeter大小超过最大值");
                return buildInvalidSizeResponse("由于货物规格特殊，故报价为0，请继续操作生成询价或订单记录，稍后会有客服与您联系");
            }

            // totalWeight大小校验
            Double maxWeight = cgoBulkWeightLoadingMeterMapper.selectMaxWeight();
            if (maxWeight != null && totalWeight.compareTo(maxWeight) > 0) {
                log.error("totalWeight大小超过最大值");
                return buildInvalidSizeResponse("由于货物规格特殊，故报价为0，请继续操作生成询价或订单记录，稍后会有客服与您联系");
            }

            // 2. 获取所有有效的车型系数，选择最小可用货车
            List<CgoBulkCarTypeCoefficient> carTypeCoefficients = cgoBulkCarTypeCoefficientMapper.selectAllValidCgoBulkCarTypeCoefficient();
            if (carTypeCoefficients == null || carTypeCoefficients.isEmpty()) {
                log.error("货车系数配置缺失");
                return buildInvalidSizeResponse("配置缺失无法计算价格，请联系管理员");
            }

            // 查找最小可用货车（两个阈值都符合，且阈值最小的）
            CgoBulkCarTypeCoefficient selectedCarType = null;
            for (CgoBulkCarTypeCoefficient carType : carTypeCoefficients) {
                // 检查是否两个阈值都符合（小于等于）
                boolean weightMatch = carType.getWeightThreshold() != null &&
                                     totalWeight <= carType.getWeightThreshold();
                boolean loadingMeterMatch = carType.getLoadingmeterThreshold() != null &&
                                          BigDecimal.valueOf(totalLoadingMeter).compareTo(carType.getLoadingmeterThreshold()) <= 0;

                if (weightMatch && loadingMeterMatch) {
                    // 找到符合的货车，选择阈值最小的（第一个符合的就是最小的，因为已经排序）
                    selectedCarType = carType;
                    break;
                }
            }

            // 如果没有找到合适的货车
            if (selectedCarType == null) {
                log.error("无合适货车");
                return buildInvalidSizeResponse("由于货物规格特殊，故报价为0，请继续操作生成询价或订单记录，稍后会有客服与您联系");
            }

            // 3. 计算Google Maps路程距离
            Double distance = calculateGoogleDistance(
                request.getPickUpLocation(),
                request.getDeliveryLocation()
            );
            if (distance == null || distance <= 0) {
                log.error("路程距离配置缺失无法计算价格，请联系管理员");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 4.获取基础系数
            CgoBulkBaseCoefficient baseCoefficient = cgoBulkBaseCoefficientMapper.selectFirstValidCgoBulkBaseCoefficient();
            if (baseCoefficient == null) {
                log.error("基础系数配置缺失无法计算价格，请联系管理员");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 判断订单距离是否小于基础距离，小于则取基础距离
//            Double distance = BigDecimal.valueOf(googleDistance).compareTo(baseCoefficient.getBaseMileage()) < 0 ?
//                             baseCoefficient.getBaseMileage().doubleValue() : googleDistance;
//            Double distance = googleDistance;

            // 获取Loading Meter和Weight的额外价格系数
            BigDecimal loadingMeterExtraPriceRatio = cgoBulkLoadingMeterMapper.selectExtraPriceRatioByLoadingMeter(totalLoadingMeter);
            if (loadingMeterExtraPriceRatio == null) {
                log.error("Loading Meter配置缺失无法计算价格，请联系管理员");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }
            BigDecimal weightExtraPriceRatio = cgoBulkWeightLoadingMeterMapper.selectValueByWeightAndLoadingMeter(totalWeight, totalLoadingMeter);
            if (weightExtraPriceRatio == null) {
                log.error("weight配置缺失无法计算价格，请联系管理员");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 计算Loading Meter额外价格
            BigDecimal loadingMeterExtraPrice = calculateLoadingMeterExtraPrice(loadingMeterExtraPriceRatio, distance, baseCoefficient);

            // 计算Weight额外价格
            BigDecimal weightExtraPrice = calculateWeightExtraPrice(weightExtraPriceRatio, distance, baseCoefficient);

            // 标准运输价格 = 货车基础价格 + 里程价格
            BigDecimal standardTransportPrice = selectedCarType.getBasePrice().add(loadingMeterExtraPrice).add(weightExtraPrice);

            // 5. 获取路程区间配置
            CgoBulkCargoDistanceRange distanceRange = cgoBulkCargoDistanceRangeMapper.selectFirstValidCgoBulkCargoDistanceRange();
            if (distanceRange == null) {
                log.error("路程区间配置缺失无法计算价格，请联系管理员");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            Double intervalFirst = distanceRange.getIntervalValueFirst(); // 280
            Double intervalSecond = distanceRange.getIntervalValueSecond(); // 350

            // 6. 分段计算额外路程费用
            BigDecimal extraDistancePrice = BigDecimal.ZERO;
            if (distance <= intervalFirst) {
                // 0-280km：全部按第一段计算
                extraDistancePrice = selectedCarType.getFirstDistanceRange().multiply(BigDecimal.valueOf(distance));
            } else if (distance <= intervalSecond) {
                // 280-350km：前280km按第一段，剩余按第二段
                BigDecimal firstSegment = selectedCarType.getFirstDistanceRange().multiply(BigDecimal.valueOf(intervalFirst));
                BigDecimal secondSegment = selectedCarType.getSecondDistanceRange().multiply(BigDecimal.valueOf(distance - intervalFirst));
                extraDistancePrice = firstSegment.add(secondSegment);
            } else {
                // 超过350km：前280km按第一段，280-350按第二段，超出350按第三段
                BigDecimal firstSegment = selectedCarType.getFirstDistanceRange().multiply(BigDecimal.valueOf(intervalFirst));
                BigDecimal secondSegment = selectedCarType.getSecondDistanceRange().multiply(BigDecimal.valueOf(intervalSecond - intervalFirst));
                BigDecimal thirdSegment = selectedCarType.getThirdDistanceRange().multiply(BigDecimal.valueOf(distance - intervalSecond));
                extraDistancePrice = firstSegment.add(secondSegment).add(thirdSegment);
            }

            // 7. 基本价格 = 标准运输价格 + 额外路程费用
            BigDecimal basePrice = standardTransportPrice.add(extraDistancePrice);

            // 8. 查询路程区间对应的利润系数
            CgoBulkProfitCoefficient profitCoefficient = cgoBulkProfitCoefficientMapper.selectCgoBulkProfitCoefficientByDistance(distance);
            if (profitCoefficient == null) {
                log.error("配置缺失，请联系管理员");
                throw new IllegalArgumentException("配置缺失，请联系管理员");
            }
            BigDecimal distanceProfitCoefficient = profitCoefficient.getProfitCoefficient();

            // 9. 查询客户权级利润系数
            String customerLevel = truckPriceCalculationService.getCustomerLevel();
            BigDecimal customerLevelCoefficient = coefficientService.getProfitCoefficientByLevelCode(customerLevel);
            if(customerLevelCoefficient == null){
                log.error("利润系数缺失");
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 10. 基本价格 * 路程利润系数得出的价格与起步价进行比较，如果低于起步价则取起步价
            BigDecimal priceAfterDistanceCoefficient = basePrice.multiply(distanceProfitCoefficient);
            BigDecimal startPrice = distanceRange.getStartPrice();
            if (startPrice != null && priceAfterDistanceCoefficient.compareTo(startPrice) < 0) {
                priceAfterDistanceCoefficient = startPrice;
            }

            // 11. 最终总价格 = (基本价格 * 路程利润系数 或 起步价) * 客户权级利润系数
            BigDecimal transportPrice = priceAfterDistanceCoefficient.multiply(customerLevelCoefficient);

            // 12. 计算额外需求价格详情
            ExtraRequirementPriceDetails extraDetails = calculateExtraRequirementPriceDetails(request.getExtraRequirements());
            BigDecimal extraRequirementPrice = extraDetails.getAppointmentCollection().add(extraDetails.getAppointmentDelivery())
                                         .add(extraDetails.getCallBeforeDelivery()).add(extraDetails.getClimateProtectionContributionPrice())
                                         .add(extraDetails.getAdrPrice()).add(extraDetails.getPrivateConsigneePrice()).add(extraDetails.getPickUpTodayPrice());

            // 设置保险系数
            List<CgoBulkRequirement> requirements = cgoBulkRequirementMapper.selectAllValidCgoBulkRequirement();
            BigDecimal insuranceCoefficient = getRequirementPrice(requirements, "insurance_coefficient");
            BigDecimal perPalletExchangePrice = getRequirementPrice(requirements, "per_pallet_exchange_price");
            BigDecimal insuranceValue = request.getExtraRequirements().getInsuranceValue();

            // 计算保险费用
            BigDecimal insurancePrice = BigDecimal.ZERO;
            if (request.getExtraRequirements() != null &&
                request.getExtraRequirements().getIsInsurance() != null &&
                request.getExtraRequirements().getIsInsurance() == 1) {
                BigDecimal baseValue = insuranceValue.compareTo(BigDecimal.valueOf(1000)) < 0 ?
                        BigDecimal.valueOf(1000) : insuranceValue;
                BigDecimal units = baseValue.divide(BigDecimal.valueOf(1000), 0, BigDecimal.ROUND_UP);
                insurancePrice = units.multiply(insuranceCoefficient).add(BigDecimal.valueOf(35));
            }

            // 计算托盘置换费用
            BigDecimal palletExchangePrice = BigDecimal.ZERO;
            if (request.getExtraRequirements() != null &&
                request.getExtraRequirements().getIsPalletExchange() != null &&
                request.getExtraRequirements().getIsPalletExchange() == 1) {
                palletExchangePrice = perPalletExchangePrice.multiply(BigDecimal.valueOf(request.getExtraRequirements().getPalletExchangeCount()));
            }

            // 计算总价格
            BigDecimal totalPrice = transportPrice.add(extraRequirementPrice).add(insurancePrice).add(palletExchangePrice);

            // 构建响应
            BulkQuotationResponse response = new BulkQuotationResponse(true, "价格计算成功");
            response.setTransportPrice(transportPrice);
            response.setExtraRequirementPrice(extraRequirementPrice);
            response.setAppointmentCollection(extraDetails.getAppointmentCollection());
            response.setAppointmentDelivery(extraDetails.getAppointmentDelivery());
            response.setCallBeforeDeliveryPrice(extraDetails.getCallBeforeDelivery());
            response.setInsurancePrice(insurancePrice);
            response.setClimateProtectionContributionPrice(extraDetails.getClimateProtectionContributionPrice());
            response.setPalletExchangePrice(palletExchangePrice);
            response.setAdrPrice(extraDetails.getAdrPrice());
            response.setPerPalletExchangePrice(perPalletExchangePrice);
            response.setPickUpTodayPrice(extraDetails.getPickUpTodayPrice());
            response.setPrivateConsigneePrice(extraDetails.getPrivateConsigneePrice());
            response.setTotalPrice(totalPrice);
//            response.setMileage(BigDecimal.valueOf(distance));
            response.setGoogleDistance(distance);
            response.setTotalWeight(totalWeight);
            response.setTotalLoadingMeter(totalLoadingMeter);
            response.setCustomerLevel(customerLevel);
            response.setLevelCoefficient(customerLevelCoefficient);
            response.setInsuranceCoefficient(insuranceCoefficient);
            // 保存Loading Meter和Weight的额外价格系数
            response.setLoadingMeterExtraPriceRatio(loadingMeterExtraPriceRatio);
            response.setWeightExtraPriceRatio(weightExtraPriceRatio);

            // 保存直送运输计算时使用的系数（新逻辑）
            response.setCarType(selectedCarType.getCarType());
            response.setBasePrice(selectedCarType.getBasePrice());
            response.setWeightThreshold(selectedCarType.getWeightThreshold());
            response.setLoadingmeterThreshold(selectedCarType.getLoadingmeterThreshold());
            response.setFirstDistanceRange(selectedCarType.getFirstDistanceRange());
            response.setSecondDistanceRange(selectedCarType.getSecondDistanceRange());
            response.setThirdDistanceRange(selectedCarType.getThirdDistanceRange());
            response.setProfitCoefficient(distanceProfitCoefficient);

            return response;

        } catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        } catch (Exception e) {
            log.error("计算新直送价格失败: {}", e.getMessage(), e);
            return new BulkQuotationResponse(false, "配置缺失无法计算价格，请联系管理员");
        }
    }

    /**
     * 计算Google Maps路程距离
     * 参照集卡询价下单中的计算逻辑，通过cgo_europe_postcodes表查询经纬度信息
     *
     * @param pickupLocation 提货地址（格式：邮编 城市名 国家简写，例如：47051 Duisburg DE）
     * @param deliveryLocation 送货地址（格式：邮编 城市名 国家简写，例如：45127 Essen DE）
     * @return 路程距离（公里）
     */
    @Override
    public Double calculateGoogleDistance(String pickupLocation, String deliveryLocation)
    {
        try {
            if(pickupLocation.equals(deliveryLocation)){
                log.error("提货送货地址相同");
                throw new IllegalArgumentException("提货送货地址不能相同");
            }

            // 获取提货地址的经纬度信息
            CgoEuropePostcodes pickupCoords = getLocationCoordinates(pickupLocation);
            if (pickupCoords == null) {
                log.error("缺失提货地址的经纬度信息" + pickupLocation);
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 获取送货地址的经纬度信息
            CgoEuropePostcodes deliveryCoords = getLocationCoordinates(deliveryLocation);
            if (deliveryCoords == null) {
                log.error("缺失送货地址的经纬度信息" + deliveryLocation);
                throw new IllegalArgumentException("配置缺失无法计算价格，请联系管理员");
            }

            // 使用经纬度计算距离
            Double distance = googleMapsService.calculateDistance(
                pickupCoords.getLatitude(), pickupCoords.getLongitude(),
                deliveryCoords.getLatitude(), deliveryCoords.getLongitude()
            );

            if (distance == null || distance <= 0) {
                log.warn("Google Maps距离计算失败，使用Haversine公式计算直线距离");
                // 使用Haversine公式计算直线距离作为备选方案
                distance = calculateHaversineDistance(
                    pickupCoords.getLatitude(), pickupCoords.getLongitude(),
                    deliveryCoords.getLatitude(), deliveryCoords.getLongitude()
                );
            }

            log.info("计算路程距离: {} -> {}, 距离: {} km", pickupLocation, deliveryLocation, distance);
            return distance;

        } catch (Exception e) {
            log.error("计算Google Maps路程距离失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 获取地址的经纬度信息
     * 支持格式：邮编 城市名 国家简写，例如：47051 Duisburg DE
     * 参照集卡询价下单中的实现逻辑
     */
    private CgoEuropePostcodes getLocationCoordinates(String location)
    {
        // 如果location包含完整的地址信息（邮编 城市名 国家简写格式）
        if (location != null && !location.isEmpty()) {
            AddressInfo addressInfo = parseAddressFormat(location);
            if (addressInfo != null) {
                // 使用解析出的邮编、城市和国家代码进行精确查询
                CgoEuropePostcodes result = cgoEuropePostcodesMapper.selectCgoEuropePostcodesByPostalCodeAndCityAndCountry(
                    addressInfo.getPostalCode(), addressInfo.getCity(), addressInfo.getCountryCode());
                if (result != null) {
                    return result;
                }
            }
        }

        // 如果通过邮编查询失败，尝试通过地址模糊查询
        return cgoEuropePostcodesMapper.selectCgoEuropePostcodesByAddress(location);
    }

    /**
     * 解析地址格式：邮编 城市名 国家简写
     * 例如：47051 Duisburg DE
     */
    private AddressInfo parseAddressFormat(String location)
    {
        if (location == null || location.isEmpty()) {
            return null;
        }

        try {
            // 按空格分割地址
            String[] parts = location.trim().split("\\s+");
            if (parts.length >= 3) {
                // 最后一部分是国家代码（通常是2-3个字符）
                String countryCode = parts[parts.length - 1];
                // 第一部分是邮编
                String postalCode = parts[0];
                // 中间部分是城市名
                StringBuilder cityBuilder = new StringBuilder();
                for (int i = 1; i < parts.length - 1; i++) {
                    if (cityBuilder.length() > 0) {
                        cityBuilder.append(" ");
                    }
                    cityBuilder.append(parts[i]);
                }
                String city = cityBuilder.toString();

                return new AddressInfo(postalCode, city, countryCode);
            }
        } catch (Exception e) {
            // 解析失败，返回null
        }

        return null;
    }

    /**
     * 地址信息内部类
     */
    private static class AddressInfo {
        private String postalCode;
        private String city;
        private String countryCode;

        public AddressInfo(String postalCode, String city, String countryCode) {
            this.postalCode = postalCode;
            this.city = city;
            this.countryCode = countryCode;
        }

        public String getPostalCode() { return postalCode; }
        public String getCity() { return city; }
        public String getCountryCode() { return countryCode; }
    }

    /**
     * 计算Loading Meter
     *
     * @param cargoList 货物列表
     * @return Loading Meter值
     */
    @Override
    public Double calculateLoadingMeter(List<BulkQuotationRequest.CargoInfo> cargoList)
    {
        if (cargoList == null || cargoList.isEmpty()) {
            return 0.0;
        }

        Double totalLoadingMeter = 0.0;

        for (BulkQuotationRequest.CargoInfo cargo : cargoList) {
            // 将cm转换为m
            Double lengthInM = cargo.getCargoLength() / 100.0;
            Double widthInM = cargo.getCargoWidth() / 100.0;

            // 计算单个货物的loading meter = 长度 * 宽度 / 2.4m
            Double cargoLoadingMeter = (lengthInM * widthInM) / 2.4;

            // 根据件数和是否可堆叠计算总loading meter
            if (cargo.getCargoCount() > 1) {
                if (cargo.getIsStack() == 1) {
                    // 可堆叠：loading meter = 单个loading meter * 件数 / 2
                    totalLoadingMeter += cargoLoadingMeter * cargo.getCargoCount() / 2;
                } else {
                    // 不可堆叠：loading meter = 单个loading meter * 件数
                    totalLoadingMeter += cargoLoadingMeter * cargo.getCargoCount();
                }
            } else {
                totalLoadingMeter += cargoLoadingMeter;
            }
        }

        return totalLoadingMeter;
    }

    /**
     * 计算货物总重量
     *
     * @param cargoList 货物列表
     * @return 总重量（kg）
     */
    @Override
    public Double calculateTotalWeight(List<BulkQuotationRequest.CargoInfo> cargoList)
    {
        if (cargoList == null || cargoList.isEmpty()) {
            return 0.0;
        }

        Double totalWeight = 0.0;

        for (BulkQuotationRequest.CargoInfo cargo : cargoList) {
            // 验证货物单位重量是否在有效范围内
            if (cargo.getCargoUnitWeight().compareTo(0.0) <= 0 || cargo.getCargoUnitWeight().compareTo(9999.00) > 0) {
                throw new IllegalArgumentException("货物单位重量必须大于0且小于9999");
            }
            if (cargo.getCargoCount().compareTo(0) <= 0 || cargo.getCargoCount().compareTo(1000000) > 0) {
                throw new IllegalArgumentException("货物数量不在合理范围内");
            }

            // 验证货物长、宽、高不能小于0且不能超过1000000
            if (cargo.getCargoLength() != null && (cargo.getCargoLength() <= 0 || cargo.getCargoLength() > 1000000)) {
                throw new IllegalArgumentException("货物长度必须大于且小于等于1000000");
            }
            if (cargo.getCargoWidth() != null && (cargo.getCargoWidth() <= 0 || cargo.getCargoWidth() > 1000000)) {
                throw new IllegalArgumentException("货物宽度必须大于=于0且小于等于1000000");
            }
            if (cargo.getCargoHeight() != null && (cargo.getCargoHeight() <= 0 || cargo.getCargoHeight() > 1000000)) {
                throw new IllegalArgumentException("货物高度必须大于0且小于等于1000000");
            }

            // 包装类型校验与尺寸校验
            if (cargo.getPackageType() == null || cargo.getPackageType().isEmpty()) {
//                throw new IllegalArgumentException("由于货物尺寸特殊，故报价为0，请继续操作生成询价或订单记录，稍后会有客服与您联系");
                return 0.0;
            }
            CgoBulkPackageUnitType packageUnitType = cgoBulkPackageUnitTypeMapper.selectCgoBulkPackageUnitTypeByPackageType(cargo.getPackageType());
            if (packageUnitType == null) {
                return 0.0;
            }

            // 长宽高、单位重量校验（单位：cm，kg）
//            if (packageUnitType.getMaxLength() != null && cargo.getCargoLength() != null &&
//                cargo.getCargoLength() > packageUnitType.getMaxLength()) {
//                return 0.0;
//            }
//
//            if (packageUnitType.getMaxWidth() != null && cargo.getCargoWidth() != null &&
//                cargo.getCargoWidth() > packageUnitType.getMaxWidth()) {
//                return 0.0;
//            }
//            if (packageUnitType.getMaxHeight() != null && cargo.getCargoHeight() != null &&
//                cargo.getCargoHeight() > packageUnitType.getMaxHeight()) {
//                return 0.0;
//            }
//            if (packageUnitType.getMaxUnitWeight() != null &&
//                cargo.getCargoUnitWeight() != null &&
//                cargo.getCargoUnitWeight().compareTo(packageUnitType.getMaxUnitWeight()) > 0) {
//                return 0.0;
//            }
//
//            // 高度2.5米规则：可堆叠最高1.25米，否则最高2.5米
//            if (cargo.getCargoHeight() != null) {
//                double allowedHeight = packageUnitType.getMaxHeight() != null ? packageUnitType.getMaxHeight() : Double.MAX_VALUE;
//                if (cargo.getIsStack() != null && cargo.getIsStack() == 1) {
//                    allowedHeight = Math.min(allowedHeight, 125.0);
//                } else {
//                    allowedHeight = Math.min(allowedHeight, 250.0);
//                }
//                if (cargo.getCargoHeight() > allowedHeight) {
//                    return 0.0;
//                }
//            }

            // 高度2.5米规则：可堆叠最高1.25米，否则最高2.5米
            if (cargo.getCargoHeight() != null) {
                double allowedHeight;
                if (cargo.getIsStack() != null && cargo.getIsStack() == 1) {
                    allowedHeight = 125.0;
                } else {
                    allowedHeight = 250.0;
                }
                if (cargo.getCargoHeight() > allowedHeight) {
                    return 0.0;
                }
            }

            totalWeight += cargo.getCargoUnitWeight() * cargo.getCargoCount();
        }

        return totalWeight;
    }

    /**
     * 计算额外需求价格
     *
     * @param extraRequirements 额外需求
     * @return 额外需求价格
     */
    @Override
    public BigDecimal calculateExtraRequirementPrice(BulkQuotationRequest.ExtraRequirements extraRequirements)
    {
        if (extraRequirements == null) {
            return BigDecimal.ZERO;
        }

        BigDecimal totalPrice = BigDecimal.ZERO;
        List<CgoBulkRequirement> requirements = cgoBulkRequirementMapper.selectAllValidCgoBulkRequirement();

        // 检查各种额外需求
        if (extraRequirements.getIsAppointmentCollection() != null && extraRequirements.getIsAppointmentCollection() == 1) {
            totalPrice = totalPrice.add(getRequirementPrice(requirements, "appointment_collection"));
        }
        if (extraRequirements.getIsPrivateConsignee() != null && extraRequirements.getIsPrivateConsignee() == 1) {
            totalPrice = totalPrice.add(getRequirementPrice(requirements, "private_consignee_price"));
        }
        if (extraRequirements.getIsAppointmentDelivery() != null && extraRequirements.getIsAppointmentDelivery() == 1) {
            totalPrice = totalPrice.add(getRequirementPrice(requirements, "appointment_delivery"));
        }
        if (extraRequirements.getIsCallBeforeDelivery() != null && extraRequirements.getIsCallBeforeDelivery() == 1) {
            totalPrice = totalPrice.add(getRequirementPrice(requirements, "call_before_delivery"));
        }
        if (extraRequirements.getIsIssuePermission() != null && extraRequirements.getIsIssuePermission() == 1) {
            totalPrice = totalPrice.add(getRequirementPrice(requirements, "pick_up_today_price"));
        }
        if (extraRequirements.getIsClimateProtectionContribution() != null && extraRequirements.getIsClimateProtectionContribution() == 1) {
            totalPrice = totalPrice.add(getRequirementPrice(requirements, "climate_protection_contribution_price"));
        }
        if (extraRequirements.getIsAdr() != null && extraRequirements.getIsAdr() == 1) {
            totalPrice = totalPrice.add(getRequirementPrice(requirements, "adr_price"));
        }

        return totalPrice;
    }

    /**
     * 计算各个额外需求价格详情
     *
     * @param extraRequirements 额外需求
     * @return 额外需求价格详情
     */
    public ExtraRequirementPriceDetails calculateExtraRequirementPriceDetails(BulkQuotationRequest.ExtraRequirements extraRequirements)
    {
        ExtraRequirementPriceDetails details = new ExtraRequirementPriceDetails();

        if (extraRequirements == null) {
            return details;
        }

        List<CgoBulkRequirement> requirements = cgoBulkRequirementMapper.selectAllValidCgoBulkRequirement();

        // 计算各个额外需求价格
        if (extraRequirements.getIsAppointmentCollection() != null && extraRequirements.getIsAppointmentCollection() == 1) {
            details.setAppointmentCollection(getRequirementPrice(requirements, "appointment_collection"));
        }
        if (extraRequirements.getIsAppointmentDelivery() != null && extraRequirements.getIsAppointmentDelivery() == 1) {
            details.setAppointmentDelivery(getRequirementPrice(requirements, "appointment_delivery"));
        }
        if (extraRequirements.getIsCallBeforeDelivery() != null && extraRequirements.getIsCallBeforeDelivery() == 1) {
            details.setCallBeforeDelivery(getRequirementPrice(requirements, "call_before_delivery"));
        }
//        if (extraRequirements.getIsClimateProtectionContribution() != null && extraRequirements.getIsClimateProtectionContribution() == 1) {
//            details.setClimateProtectionContributionPrice(getRequirementPrice(requirements, "climate_protection_contribution_price"));
//        }
        if (extraRequirements.getIsAdr() != null && extraRequirements.getIsAdr() == 1) {
            details.setAdrPrice(getRequirementPrice(requirements, "adr_price"));
        }
//        if (extraRequirements.getIsPrivateConsignee() != null && extraRequirements.getIsPrivateConsignee() == 1) {
//            details.setPrivateConsigneePrice(getRequirementPrice(requirements, "private_consignee_price"));
//        }
//        if (extraRequirements.getIsIssuePermission() != null && extraRequirements.getIsIssuePermission() == 1) {
//            details.setPickUpTodayPrice(getRequirementPrice(requirements, "pick_up_today_price"));
//        }
        if (extraRequirements.getIsPalletExchange() != null && extraRequirements.getIsPalletExchange() == 1) {
            details.setPerPalletExchangePrice(getRequirementPrice(requirements, "per_pallet_exchange_price"));
        }
        if (extraRequirements.getIsInsurance() != null && extraRequirements.getIsInsurance() == 1) {
            details.setInsurance_coefficient(getRequirementPrice(requirements, "insurance_coefficient"));
        }

        return details;
    }

    /**
     * 额外需求价格详情内部类
     */
    public static class ExtraRequirementPriceDetails {
        private BigDecimal appointmentCollection = BigDecimal.ZERO;
        private BigDecimal appointmentDelivery = BigDecimal.ZERO;
        private BigDecimal callBeforeDelivery = BigDecimal.ZERO;
        private BigDecimal climateProtectionContributionPrice = BigDecimal.ZERO;
        private BigDecimal adrPrice = BigDecimal.ZERO;
        private BigDecimal perPalletExchangePrice = BigDecimal.ZERO;
        private BigDecimal pickUpTodayPrice = BigDecimal.ZERO;
        private BigDecimal privateConsigneePrice = BigDecimal.ZERO;
        private BigDecimal insurance_coefficient = BigDecimal.ZERO;

        // Getters and Setters
        public BigDecimal getAppointmentCollection() { return appointmentCollection; }
        public void setAppointmentCollection(BigDecimal appointmentCollection) { this.appointmentCollection = appointmentCollection; }

        public BigDecimal getAppointmentDelivery() { return appointmentDelivery; }
        public void setAppointmentDelivery(BigDecimal appointmentDelivery) { this.appointmentDelivery = appointmentDelivery; }

        public BigDecimal getCallBeforeDelivery() { return callBeforeDelivery; }
        public void setCallBeforeDelivery(BigDecimal callBeforeDelivery) { this.callBeforeDelivery = callBeforeDelivery; }

        public BigDecimal getClimateProtectionContributionPrice() { return climateProtectionContributionPrice; }
        public void setClimateProtectionContributionPrice(BigDecimal climateProtectionContributionPrice) { this.climateProtectionContributionPrice = climateProtectionContributionPrice; }

        public BigDecimal getAdrPrice() { return adrPrice; }
        public void setAdrPrice(BigDecimal adrPrice) { this.adrPrice = adrPrice; }

        public BigDecimal getPerPalletExchangePrice() { return perPalletExchangePrice; }
        public void setPerPalletExchangePrice(BigDecimal perPalletExchangePrice) { this.perPalletExchangePrice = perPalletExchangePrice; }

        public BigDecimal getPickUpTodayPrice() { return pickUpTodayPrice; }
        public void setPickUpTodayPrice(BigDecimal pickUpTodayPrice) { this.pickUpTodayPrice = pickUpTodayPrice; }

        public BigDecimal getPrivateConsigneePrice() { return privateConsigneePrice; }
        public void setPrivateConsigneePrice(BigDecimal privateConsigneePrice) { this.privateConsigneePrice = privateConsigneePrice; }

        public BigDecimal getInsurance_coefficient() { return insurance_coefficient; }
        public void setInsurance_coefficient(BigDecimal insurance_coefficient) { this.insurance_coefficient = insurance_coefficient; }
    }

    /**
     * 计算Loading Meter额外价格
     */
    private BigDecimal calculateLoadingMeterExtraPrice(BigDecimal extraPriceRatio, Double mileage, CgoBulkBaseCoefficient baseCoefficient)
    {
        // 计算Loading Meter额外价格 = sum(Extra Price Ratio) * (Base Extra Price + ROUNDUP(里程 / 7.2 km) * Extra Price per 7.2 km)
        BigDecimal roundUpMileage = BigDecimal.valueOf(mileage).divide(BigDecimal.valueOf(7.2), 0, java.math.RoundingMode.UP);//四舍五入保留两位小数
        BigDecimal baseExtraPrice = baseCoefficient.getBaseExtraPrice();
        BigDecimal extraPricePerKm = baseCoefficient.getExtraPricePerKm();
        BigDecimal totalExtraPrice = baseExtraPrice.add(extraPricePerKm.multiply(roundUpMileage));
        return extraPriceRatio.multiply(totalExtraPrice);
    }

    /**
     * 计算Weight额外价格
     */
    private BigDecimal calculateWeightExtraPrice(BigDecimal extraPriceRatio, Double mileage, CgoBulkBaseCoefficient baseCoefficient)
    {
        // 计算Weight额外价格 = sum(Extra Price Ratio) * (Base Extra Price + ROUNDUP(里程 / 7.2 km) * Extra Price per 7.2 km)
        BigDecimal roundUpMileage = BigDecimal.valueOf(mileage).divide(BigDecimal.valueOf(7.2), 0, java.math.RoundingMode.UP);
        BigDecimal baseExtraPrice = baseCoefficient.getBaseExtraPrice();
        BigDecimal extraPricePerKm = baseCoefficient.getExtraPricePerKm();
        BigDecimal totalExtraPrice = baseExtraPrice.add(extraPricePerKm.multiply(roundUpMileage));
        return extraPriceRatio.multiply(totalExtraPrice);
    }


    /**
     * 获取客户企业等级
     * 参照集卡订单中的判断逻辑，通过token获取userName，然后与cgo_company_user_info表中的email字段匹配
     * 如果能够找到数据，那么证明是企业用户，如果没有找到就是管理员
     */
    private String getCustomerLevel()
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
                // 管理员，企业等级按照V1计算
                return "V1";
            }
        } catch (Exception e) {
            log.error("获取客户企业等级失败: {}", e.getMessage());
        }
        return "V1"; // 默认等级
    }

    /**
     * 获取需求价格
     */
    private BigDecimal getRequirementPrice(List<CgoBulkRequirement> requirements, String requirementName)
    {
        for (CgoBulkRequirement requirement : requirements) {
            if (requirementName.equals(requirement.getRequirementName())) {
                return requirement.getRequirementPrice() != null ? requirement.getRequirementPrice() : BigDecimal.ZERO;
            }
        }
        return BigDecimal.ZERO;
    }

    /**
     * 使用Haversine公式计算直线距离
     */
    private Double calculateHaversineDistance(BigDecimal lat1, BigDecimal lng1,
                                            BigDecimal lat2, BigDecimal lng2)
    {
        final int R = 6371; // 地球半径（公里）

        double lat1Rad = Math.toRadians(lat1.doubleValue());
        double lat2Rad = Math.toRadians(lat2.doubleValue());
        double deltaLatRad = Math.toRadians(lat2.doubleValue() - lat1.doubleValue());
        double deltaLngRad = Math.toRadians(lng2.doubleValue() - lng1.doubleValue());

        double a = Math.sin(deltaLatRad / 2) * Math.sin(deltaLatRad / 2) +
                   Math.cos(lat1Rad) * Math.cos(lat2Rad) *
                   Math.sin(deltaLngRad / 2) * Math.sin(deltaLngRad / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return R * c;
    }

}
