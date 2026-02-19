package com.ruoyi.cargo.domain.dto;

import java.math.BigDecimal;
import java.util.List;

/**
 * 散货询价请求对象
 * 
 * @author A1
 * @date 2025-01-24
 */
public class BulkQuotationRequest
{
    /** 运输类型：0标准1加快2直送 */
    private Integer transportType;

    /** 提货地址信息 */
    private AddressInfo pickupAddress;

    /** 送货地址信息 */
    private AddressInfo deliveryAddress;

    /** 货物信息列表 */
    private List<CargoInfo> cargoList;

    /** 额外需求 */
    private ExtraRequirements extraRequirements;

    /** 操作类型：0仅询价，1确认下单 */
    private Integer operationType;

    /** 取货日期 */
    private String pickUpDate;

    /** 是否需要今天取件：0否1是 */
    private Integer isPickUpToday;

    /** 送货日期 */
    private String deliveryDate;

    /** 是否需要中性派送：0否1是 */
    private Integer isNeutralShipping;

    /** 取货城市 */
    private String pickUpLocation;

    /** 送货城市 */
    private String deliveryLocation;

    /**
     * 地址信息内部类
     */
    public static class AddressInfo {
        /** 公司名称 */
        private String companyName;
        /** 公司街道地址 */
        private String companyStreetNumber;
        /** 公司邮编 */
        private String companyPostalCode;
        /** 公司城市 */
        private String companyCity;
        /** 公司国家 */
        private String companyCountry;
        /** 联系人姓名 */
        private String customerName;
        /** 联系人邮箱 */
        private String customerEmail;
        /** 联系人电话区号 */
        private String customerPhonePrefix;
        /** 联系人电话 */
        private String customerPhone;
        /** 联系人信息 */
        private String customerInformation;
        /** 凭证码 */
        private String reference;

        // Getters and Setters
        public String getCompanyName() { return companyName; }
        public void setCompanyName(String companyName) { this.companyName = companyName; }
        public String getCompanyStreetNumber() { return companyStreetNumber; }
        public void setCompanyStreetNumber(String companyStreetNumber) { this.companyStreetNumber = companyStreetNumber; }
        public String getCompanyPostalCode() { return companyPostalCode; }
        public void setCompanyPostalCode(String companyPostalCode) { this.companyPostalCode = companyPostalCode; }
        public String getCompanyCity() { return companyCity; }
        public void setCompanyCity(String companyCity) { this.companyCity = companyCity; }
        public String getCompanyCountry() { return companyCountry; }
        public void setCompanyCountry(String companyCountry) { this.companyCountry = companyCountry; }
        public String getCustomerName() { return customerName; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }
        public String getCustomerEmail() { return customerEmail; }
        public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
        public String getCustomerPhonePrefix() { return customerPhonePrefix; }
        public void setCustomerPhonePrefix(String customerPhonePrefix) { this.customerPhonePrefix = customerPhonePrefix; }
        public String getCustomerPhone() { return customerPhone; }
        public void setCustomerPhone(String customerPhone) { this.customerPhone = customerPhone; }
        public String getCustomerInformation() { return customerInformation; }
        public void setCustomerInformation(String customerInformation) { this.customerInformation = customerInformation; }
        public String getReference() { return reference; }
        public void setReference(String reference) { this.reference = reference; }
    }

    /**
     * 货物信息内部类
     */
    public static class CargoInfo {
        /** 货物件数 */
        private Integer cargoCount;
        /** 包装类型 */
        private String packageType;
        /** 货物长度(cm) */
        private Double cargoLength;
        /** 货物宽度(cm) */
        private Double cargoWidth;
        /** 货物高度(cm) */
        private Double cargoHeight;
        /** 单个货物重量(kg) */
        private Double cargoUnitWeight;
        /** 是否堆叠：0否1是 */
        private Integer isStack;

        /** 危险品信息列表 */
        private List<AdrInfo> adrList;

        // Getters and Setters
        public Integer getCargoCount() { return cargoCount; }
        public void setCargoCount(Integer cargoCount) { this.cargoCount = cargoCount; }
        public String getPackageType() { return packageType; }
        public void setPackageType(String packageType) { this.packageType = packageType; }
        public Double getCargoLength() { return cargoLength; }
        public void setCargoLength(Double cargoLength) { this.cargoLength = cargoLength; }
        public Double getCargoWidth() { return cargoWidth; }
        public void setCargoWidth(Double cargoWidth) { this.cargoWidth = cargoWidth; }
        public Double getCargoHeight() { return cargoHeight; }
        public void setCargoHeight(Double cargoHeight) { this.cargoHeight = cargoHeight; }
        public Double getCargoUnitWeight() { return cargoUnitWeight; }
        public void setCargoUnitWeight(Double cargoUnitWeight) { this.cargoUnitWeight = cargoUnitWeight; }
        public Integer getIsStack() { return isStack; }
        public void setIsStack(Integer isStack) { this.isStack = isStack; }

        public List<AdrInfo> getAdrList() { return adrList; }
        public void setAdrList(List<AdrInfo> adrList) { this.adrList = adrList; }
    }

    /**
     * 额外需求内部类
     */
    public static class ExtraRequirements {
        /** 是否需要预约取件：0否1是 */
        private Integer isAppointmentCollection;
        /** 是否私人收货人：0否1是 */
        private Integer isPrivateConsignee;
        /** 是否预约配送：0否1是 */
        private Integer isAppointmentDelivery;
        /** 是否需要送货前致电：0否1是 */
        private Integer isCallBeforeDelivery;
        /** 是否发放卸货许可：0否1是 */
        private Integer isIssuePermission;
        /** 是否有保险：0否1是 */
        private Integer isInsurance;
        /** 保险金额 */
        private BigDecimal insuranceValue;
        /** 是否支持环境保护：0否1是 */
        private Integer isClimateProtectionContribution;
        /** 是否危险品：0否1是 */
        private Integer isAdr;
        /** 是否需要托盘置换：0否1是 */
        private Integer isPalletExchange;
        /** 托盘置换数量 */
        private Integer palletExchangeCount;

        // Getters and Setters
        public Integer getIsAppointmentCollection() { return isAppointmentCollection; }
        public void setIsAppointmentCollection(Integer isAppointmentCollection) { this.isAppointmentCollection = isAppointmentCollection; }
        public Integer getIsPrivateConsignee() { return isPrivateConsignee; }
        public void setIsPrivateConsignee(Integer isPrivateConsignee) { this.isPrivateConsignee = isPrivateConsignee; }
        public Integer getIsAppointmentDelivery() { return isAppointmentDelivery; }
        public void setIsAppointmentDelivery(Integer isAppointmentDelivery) { this.isAppointmentDelivery = isAppointmentDelivery; }
        public Integer getIsCallBeforeDelivery() { return isCallBeforeDelivery; }
        public void setIsCallBeforeDelivery(Integer isCallBeforeDelivery) { this.isCallBeforeDelivery = isCallBeforeDelivery; }
        public Integer getIsIssuePermission() { return isIssuePermission; }
        public void setIsIssuePermission(Integer isIssuePermission) { this.isIssuePermission = isIssuePermission; }
        public Integer getIsInsurance() { return isInsurance; }
        public void setIsInsurance(Integer isInsurance) { this.isInsurance = isInsurance; }
        public BigDecimal getInsuranceValue() { return insuranceValue; }
        public void setInsuranceValue(BigDecimal insurancePrice) { this.insuranceValue = insurancePrice; }
        public Integer getIsClimateProtectionContribution() { return isClimateProtectionContribution; }
        public void setIsClimateProtectionContribution(Integer isClimateProtectionContribution) { this.isClimateProtectionContribution = isClimateProtectionContribution; }
        public Integer getIsAdr() { return isAdr; }
        public void setIsAdr(Integer isAdr) { this.isAdr = isAdr; }
        public Integer getIsPalletExchange() { return isPalletExchange; }
        public void setIsPalletExchange(Integer isPalletExchange) { this.isPalletExchange = isPalletExchange; }
        public Integer getPalletExchangeCount() { return palletExchangeCount; }
        public void setPalletExchangeCount(Integer palletExchangeCount) { this.palletExchangeCount = palletExchangeCount; }
    }

    // Getters and Setters
    public Integer getTransportType() { return transportType; }
    public void setTransportType(Integer transportType) { this.transportType = transportType; }
    public AddressInfo getPickupAddress() { return pickupAddress; }
    public void setPickupAddress(AddressInfo pickupAddress) { this.pickupAddress = pickupAddress; }
    public AddressInfo getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(AddressInfo deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    public List<CargoInfo> getCargoList() { return cargoList; }
    public void setCargoList(List<CargoInfo> cargoList) { this.cargoList = cargoList; }
    public ExtraRequirements getExtraRequirements() { return extraRequirements; }
    public void setExtraRequirements(ExtraRequirements extraRequirements) { this.extraRequirements = extraRequirements; }
    public Integer getOperationType() { return operationType; }
    public void setOperationType(Integer operationType) { this.operationType = operationType; }
    public String getPickUpDate() { return pickUpDate; }
    public void setPickUpDate(String pickUpDate) { this.pickUpDate = pickUpDate; }
    public Integer getIsPickUpToday() { return isPickUpToday; }
    public void setIsPickUpToday(Integer isCollectionToday) { this.isPickUpToday = isCollectionToday; }
    public String getDeliveryDate() { return deliveryDate; }
    public void setDeliveryDate(String deliveryDate) { this.deliveryDate = deliveryDate; }
    public Integer getIsNeutralShipping() { return isNeutralShipping; }
    public void setIsNeutralShipping(Integer isNeutralShipping) { this.isNeutralShipping = isNeutralShipping; }

    /**
     * 危险品信息内部类
     */
    public static class AdrInfo {
        /** 联合国编号 */
        private String unNumber;
        /** 数量 */
        private Integer quantity;
        /** 每件净重 */
        private Integer netWeightPerPiece;
        /** 每件毛重 */
        private Integer grossWeightPerPiece;
        /** 包装类型 */
        private String typeOfPackaging;
        /** 豁免数量 */
        private Integer exemptedQuantity;
        /** 有限数量 */
        private Integer limitedQuantity;
        /** 是否对环境有害，0否，1是 */
        private Integer environmentallyHazardous;

        // Getters and Setters
        public String getUnNumber() { return unNumber; }
        public void setUnNumber(String unNumber) { this.unNumber = unNumber; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
        public Integer getNetWeightPerPiece() { return netWeightPerPiece; }
        public void setNetWeightPerPiece(Integer netWeightPerPiece) { this.netWeightPerPiece = netWeightPerPiece; }
        public Integer getGrossWeightPerPiece() { return grossWeightPerPiece; }
        public void setGrossWeightPerPiece(Integer grossWeightPerPiece) { this.grossWeightPerPiece = grossWeightPerPiece; }
        public String getTypeOfPackaging() { return typeOfPackaging; }
        public void setTypeOfPackaging(String typeOfPackaging) { this.typeOfPackaging = typeOfPackaging; }
        public Integer getExemptedQuantity() { return exemptedQuantity; }
        public void setExemptedQuantity(Integer exemptedQuantity) { this.exemptedQuantity = exemptedQuantity; }
        public Integer getLimitedQuantity() { return limitedQuantity; }
        public void setLimitedQuantity(Integer limitedQuantity) { this.limitedQuantity = limitedQuantity; }
        public Integer getEnvironmentallyHazardous() { return environmentallyHazardous; }
        public void setEnvironmentallyHazardous(Integer environmentallyHazardous) { this.environmentallyHazardous = environmentallyHazardous; }
    }

    // Getter and Setter methods for new fields
    public String getPickUpLocation() { return pickUpLocation; }
    public void setPickUpLocation(String pickUpLocation) { this.pickUpLocation = pickUpLocation; }
    public String getDeliveryLocation() { return deliveryLocation; }
    public void setDeliveryLocation(String deliveryLocation) { this.deliveryLocation = deliveryLocation; }
}
