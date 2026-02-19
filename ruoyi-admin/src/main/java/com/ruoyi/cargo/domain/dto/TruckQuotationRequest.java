package com.ruoyi.cargo.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 集卡询价请求DTO
 *
 * @author A1
 * @date 2025-01-24
 */
public class TruckQuotationRequest
{

    /** 操作类型：0仅询价，1确认下单 */
    private Integer operationType;

    /** 客户邮箱 */
    private String customerEmail;

    /** 客户姓名 */
    private String customerName;

    /** 客户所属企业 */
    private String customerCompany;

    /** 运输类型：1进口，2出口，3中转 */
    private Long transportType;

    /** 是否多个集装箱：0否，1是 */
    private Long isMultiple;

    /** 路线信息 */
    private RouteInfo routeInfo;

    /** 货物信息 */
    private CargoInfo cargoInfo;

    /** 集装箱信息 */
    private ContainerInfo containerInfo;

    /** 客户额外需求列表（例如：平板拖车、侧面装卸车等） */
    private List<String> requirements;

    /** 路线信息内部类 */
    public static class RouteInfo {
        /** 提箱地址 */
        private String pickUpLocation;
        /** 提箱地址邮编 */
        private String pickUpPostalCode;
        /** 提箱起止时间 */
//        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
        private Date pickUpFrom;
//        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSX", timezone = "UTC")
        /** 提箱截至时间 */
//        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
        private Date pickUpUntil;
        /** 提箱凭证码 */
        private String pickUpReference;
        /** 提箱备注 */
        private String pickUpRemarks;
        /** 送货点客户名称 */
        private String deliveryCustomerName;
        /** 经停点地址 */
        private String loadLocation;
        /** 经停点地址邮编 */
        private String loadPostalCode;
        /** 经停点客户名称 */
        private String loadCustomerName;
        /** 经停点起始时间 */
//        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
        private Date loadFrom;
        /** 经停点截至时间 */
//        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
        private Date loadUntil;
        /** 经停点凭证码 */
        private String loadReference;
        /** 经停点备注 */
        private String loadRemarks;
        /** 送货地址 */
        private String deliveryLocation;
        /** 送货地址邮编 */
        private String deliveryPostalCode;
        /** 送货起始日期 */
//        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
        private Date deliveryFrom;
        /** 送货结束日期 */
//        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
        private Date deliveryUntil;
        /** 送货凭证码 */
        private String deliveryReference;
        /** 送货备注 */
        private String deliveryRemarks;
        /** 还箱地址 */
        private String dropLocation;
        /** 还箱地址邮编 */
        private String dropPostalCode;
        /** 还箱起止时间 */
//        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
        private Date dropFrom;
        /** 还箱截至时间 */
//        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
        private Date dropUntil;
        /** 还箱凭证码 */
        private String dropReference;
        /** 还箱备注 */
        private String dropRemarks;

        // Getters and Setters
        public String getPickUpLocation() { return pickUpLocation; }
        public void setPickUpLocation(String pickUpLocation) { this.pickUpLocation = pickUpLocation; }
        public String getPickUpPostalCode() { return pickUpPostalCode; }
        public void setPickUpPostalCode(String pickUpPostalCode) { this.pickUpPostalCode = pickUpPostalCode; }
        public Date getPickUpFrom() { return pickUpFrom; }
        public void setPickUpFrom(Date pickUpFrom) { this.pickUpFrom = pickUpFrom; }
        public Date getPickUpUntil() { return pickUpUntil; }
        public void setPickUpUntil(Date pickUpUntil) { this.pickUpUntil = pickUpUntil; }
        public String getPickUpReference() { return pickUpReference; }
        public void setPickUpReference(String pickUpReference) { this.pickUpReference = pickUpReference; }
        public String getPickUpRemarks() { return pickUpRemarks; }
        public void setPickUpRemarks(String pickUpRemarks) { this.pickUpRemarks = pickUpRemarks; }
        public String getDeliveryCustomerName() { return deliveryCustomerName; }
        public void setDeliveryCustomerName(String deliveryCustomerName) { this.deliveryCustomerName = deliveryCustomerName; }
        public String getLoadLocation() { return loadLocation; }
        public void setLoadLocation(String loadLocation) { this.loadLocation = loadLocation; }
        public String getLoadPostalCode() { return loadPostalCode; }
        public void setLoadPostalCode(String loadPostalCode) { this.loadPostalCode = loadPostalCode; }
        public String getLoadCustomerName() { return loadCustomerName; }
        public void setLoadCustomerName(String loadCustomerName) { this.loadCustomerName = loadCustomerName; }
        public Date getLoadFrom() { return loadFrom; }
        public void setLoadFrom(Date loadFrom) { this.loadFrom = loadFrom; }
        public Date getLoadUntil() { return loadUntil; }
        public void setLoadUntil(Date loadUntil) { this.loadUntil = loadUntil; }
        public String getLoadReference() { return loadReference; }
        public void setLoadReference(String loadReference) { this.loadReference = loadReference; }
        public String getLoadRemarks() { return loadRemarks; }
        public void setLoadRemarks(String loadRemarks) { this.loadRemarks = loadRemarks; }
        public String getDeliveryLocation() { return deliveryLocation; }
        public void setDeliveryLocation(String deliveryLocation) { this.deliveryLocation = deliveryLocation; }
        public String getDeliveryPostalCode() { return deliveryPostalCode; }
        public void setDeliveryPostalCode(String deliveryPostalCode) { this.deliveryPostalCode = deliveryPostalCode; }
        public Date getDeliveryFrom() { return deliveryFrom; }
        public void setDeliveryFrom(Date deliveryFrom) { this.deliveryFrom = deliveryFrom; }
        public Date getDeliveryUntil() { return deliveryUntil; }
        public void setDeliveryUntil(Date deliveryUntil) { this.deliveryUntil = deliveryUntil; }
        public String getDeliveryReference() { return deliveryReference; }
        public void setDeliveryReference(String deliveryReference) { this.deliveryReference = deliveryReference; }
        public String getDeliveryRemarks() { return deliveryRemarks; }
        public void setDeliveryRemarks(String deliveryRemarks) { this.deliveryRemarks = deliveryRemarks; }
        public String getDropLocation() { return dropLocation; }
        public void setDropLocation(String dropLocation) { this.dropLocation = dropLocation; }
        public String getDropPostalCode() { return dropPostalCode; }
        public void setDropPostalCode(String dropPostalCode) { this.dropPostalCode = dropPostalCode; }
        public Date getDropFrom() { return dropFrom; }
        public void setDropFrom(Date dropFrom) { this.dropFrom = dropFrom; }
        public Date getDropUntil() { return dropUntil; }
        public void setDropUntil(Date dropUntil) { this.dropUntil = dropUntil; }
        public String getDropReference() { return dropReference; }
        public void setDropReference(String dropReference) { this.dropReference = dropReference; }
        public String getDropRemarks() { return dropRemarks; }
        public void setDropRemarks(String dropRemarks) { this.dropRemarks = dropRemarks; }
    }

    /** 货物信息内部类 */
    public static class CargoInfo {
        /** 货物总重量 */
        private BigDecimal cargoGrossWeight;
        /** 是否危险品：1是，0否 */
        private Long isAdr;
        /** 危险品号码 */
        private String unCode;
        /** 货物描述信息 */
        private String description;
        /** 司机语言、平板拖车等额外需求 */
        private String otherRequirements;
        /** 其他信息 */
        private String additionalInformation;

        // Getters and Setters
        public BigDecimal getCargoGrossWeight() { return cargoGrossWeight; }
        public void setCargoGrossWeight(BigDecimal cargoGrossWeight) { this.cargoGrossWeight = cargoGrossWeight; }
        public Long getIsAdr() { return isAdr; }
        public void setIsAdr(Long isAdr) { this.isAdr = isAdr; }
        public String getUnCode() { return unCode; }
        public void setUnCode(String unCode) { this.unCode = unCode; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getOtherRequirements() { return otherRequirements; }
        public void setOtherRequirements(String otherRequirements) { this.otherRequirements = otherRequirements; }
        public String getAdditionalInformation() { return additionalInformation; }
        public void setAdditionalInformation(String additionalInformation) { this.additionalInformation = additionalInformation; }
    }

    /** 集装箱信息内部类 */
    public static class ContainerInfo {
        /** 集装箱组名称 */
        private String groupName;
        /** 集装箱数量 */
        private Long containerCount;
        /** 集装箱类型 */
        private String containerType;
        /** 集装箱标准信息 */
        private String isoType;
        /** 航运公司 */
        private String shippingLine;
        /** 集装箱号码 */
        private String containerNumber;
        /** 海关锁号码 */
        private String seal;

        // Getters and Setters
        public String getGroupName() { return groupName; }
        public void setGroupName(String groupName) { this.groupName = groupName; }
        public Long getContainerCount() { return containerCount; }
        public void setContainerCount(Long containerCount) { this.containerCount = containerCount; }
        public String getContainerType() { return containerType; }
        public void setContainerType(String containerType) { this.containerType = containerType; }
        public String getIsoType() { return isoType; }
        public void setIsoType(String isoType) { this.isoType = isoType; }
        public String getShippingLine() { return shippingLine; }
        public void setShippingLine(String shippingLine) { this.shippingLine = shippingLine; }
        public String getContainerNumber() { return containerNumber; }
        public void setContainerNumber(String containerNumber) { this.containerNumber = containerNumber; }
        public String getSeal() { return seal; }
        public void setSeal(String seal) { this.seal = seal; }
    }

    // Main class Getters and Setters
    public Integer getOperationType() { return operationType; }
    public void setOperationType(Integer operationType) { this.operationType = operationType; }
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getCustomerCompany() { return customerCompany; }
    public void setCustomerCompany(String customerCompany) { this.customerCompany = customerCompany; }
    public Long getTransportType() { return transportType; }
    public void setTransportType(Long transportType) { this.transportType = transportType; }
    public Long getIsMultiple() { return isMultiple; }
    public void setIsMultiple(Long isMultiple) { this.isMultiple = isMultiple; }
    public RouteInfo getRouteInfo() { return routeInfo; }
    public void setRouteInfo(RouteInfo routeInfo) { this.routeInfo = routeInfo; }
    public CargoInfo getCargoInfo() { return cargoInfo; }
    public void setCargoInfo(CargoInfo cargoInfo) { this.cargoInfo = cargoInfo; }
    public ContainerInfo getContainerInfo() { return containerInfo; }
    public void setContainerInfo(ContainerInfo containerInfo) { this.containerInfo = containerInfo; }
    public List<String> getRequirements() { return requirements; }
    public void setRequirements(List<String> requirements) { this.requirements = requirements; }
}
