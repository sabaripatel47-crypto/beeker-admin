package com.ruoyi.user.domain.dto;

import com.ruoyi.common.annotation.Excel;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

/**
 * 企业用户注册DTO
 * 
 * @author A1
 * @date 2025-01-27
 */
public class CompanyUserRegistrationDto
{
    /** 企业信息 */
    
    /** 抬头 */
    @NotBlank(message = "抬头不能为空")
    @Excel(name = "抬头")
    private String header;

    /** 公司名称 */
    @NotBlank(message = "公司名称不能为空")
    @Excel(name = "公司名称")
    private String companyName;

    /** 公司主要联系邮箱 */
    @NotBlank(message = "公司主要联系邮箱不能为空")
    @Email(message = "公司主要联系邮箱格式不正确")
    @Excel(name = "公司主要联系邮箱")
    private String contactEmail;

    /** 公司联系电话 */
    @NotBlank(message = "公司联系电话不能为空")
    @Excel(name = "公司联系电话")
    private String companyPhoneNumber;

    /** 财务部门专用邮箱 */
    @Email(message = "财务部门专用邮箱格式不正确")
    @Excel(name = "财务部门专用邮箱")
    private String financeEmail;

    /** 公司所在地区 */
    @NotBlank(message = "公司所在地区不能为空")
    @Excel(name = "公司所在地区")
    private String companyLocation;

    /** 公司所在地区详细地址 */
    @NotBlank(message = "公司详细地址不能为空")
    @Excel(name = "公司详细地址")
    private String locationDetail;

    /** 所属行业，对应行业类型编码 */
    @NotBlank(message = "所属行业不能为空")
    @Excel(name = "所属行业，对应行业类型编码")
    private String industryType;

    /** 如果选择其他行业，备注信息 */
    @Excel(name = "如果选择其他行业，备注信息")
    private String industryTypeInfo;

    /** 个人信息 */
    
    /** 个人邮箱 */
    @NotBlank(message = "个人邮箱不能为空")
    @Email(message = "个人邮箱格式不正确")
    @Excel(name = "个人邮箱")
    private String email;

    /** 密码 */
    @NotBlank(message = "密码不能为空")
    @Excel(name = "密码")
    private String password;

    /** 用户姓名 */
    @NotBlank(message = "用户姓名不能为空")
    @Excel(name = "用户姓名")
    private String name;

    /** 联系电话 */
    @NotBlank(message = "联系电话不能为空")
    @Excel(name = "联系电话")
    private String phone;

    /** 部门 */
    @Excel(name = "部门")
    private String apartment;

    /** 用户名 */
    @NotBlank(message = "用户名不能为空")
    @Excel(name = "用户名")
    private String userName;

    /** 职位 */
    @Excel(name = "职位")
    private String position;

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
}
