package com.ruoyi.user.domain.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

/**
 * 带验证码的企业用户注册DTO
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CompanyUserRegistrationWithCodeDto 
{
    /** 企业信息 */
    
    /** 抬头 */
    @NotBlank(message = "抬头不能为空")
    private String header;

    /** 公司名称 */
    @NotBlank(message = "公司名称不能为空")
    private String companyName;

    /** 公司主要联系邮箱 */
    @NotBlank(message = "公司主要联系邮箱不能为空")
    @Email(message = "公司主要联系邮箱格式不正确")
    private String contactEmail;

    /** 公司联系电话 */
    @NotBlank(message = "公司联系电话不能为空")
    private String companyPhoneNumber;

    /** 财务部门专用邮箱 */
    @Email(message = "财务部门专用邮箱格式不正确")
    private String financeEmail;

    /** 公司所在地区 */
    @NotBlank(message = "公司所在地区不能为空")
    private String companyLocation;

    /** 公司所在地区详细地址 */
    @NotBlank(message = "公司详细地址不能为空")
    private String locationDetail;

    /** 所属行业，对应行业类型编码 */
    @NotBlank(message = "所属行业不能为空")
    private String industryType;

    /** 如果选择其他行业，备注信息 */
    private String industryTypeInfo;

    /** 个人信息 */
    
    /** 个人邮箱 */
    @NotBlank(message = "个人邮箱不能为空")
    @Email(message = "个人邮箱格式不正确")
    private String email;

    /** 密码 */
    @NotBlank(message = "密码不能为空")
    private String password;

    /** 用户姓名 */
    @NotBlank(message = "用户姓名不能为空")
    private String name;

    /** 联系电话 */
    @NotBlank(message = "联系电话不能为空")
    private String phone;

    /** 部门 */
    private String apartment;

    /** 用户名 */
    @NotBlank(message = "用户名不能为空")
    private String userName;

    /** 职位 */
    private String position;
    
    /** 验证码 */
    @NotBlank(message = "验证码不能为空")
    private String verificationCode;

    // Getters and Setters
    public String getHeader() {
        return header;
    }

    public void setHeader(String header) {
        this.header = header;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getCompanyPhoneNumber() {
        return companyPhoneNumber;
    }

    public void setCompanyPhoneNumber(String companyPhoneNumber) {
        this.companyPhoneNumber = companyPhoneNumber;
    }

    public String getFinanceEmail() {
        return financeEmail;
    }

    public void setFinanceEmail(String financeEmail) {
        this.financeEmail = financeEmail;
    }

    public String getCompanyLocation() {
        return companyLocation;
    }

    public void setCompanyLocation(String companyLocation) {
        this.companyLocation = companyLocation;
    }

    public String getLocationDetail() {
        return locationDetail;
    }

    public void setLocationDetail(String locationDetail) {
        this.locationDetail = locationDetail;
    }

    public String getIndustryType() {
        return industryType;
    }

    public void setIndustryType(String industryType) {
        this.industryType = industryType;
    }

    public String getIndustryTypeInfo() {
        return industryTypeInfo;
    }

    public void setIndustryTypeInfo(String industryTypeInfo) {
        this.industryTypeInfo = industryTypeInfo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getApartment() {
        return apartment;
    }

    public void setApartment(String apartment) {
        this.apartment = apartment;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getVerificationCode() {
        return verificationCode;
    }

    public void setVerificationCode(String verificationCode) {
        this.verificationCode = verificationCode;
    }
}
