package com.ruoyi.user.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 企业用户个人中心信息VO
 * 
 * @author A1
 * @date 2025-01-27
 */
@ApiModel("企业用户个人中心信息")
public class CompanyPersonalCenter {

    /** 用户名 */
    @ApiModelProperty("用户名")
    private String userName;

    /** 联系电话 */
    @ApiModelProperty("联系电话")
    private String phone;

    /** 用户姓名 */
    @ApiModelProperty("用户姓名")
    private String name;

    /** 个人邮箱 */
    @ApiModelProperty("个人邮箱")
    private String email;

    /** 企业名称 */
    @ApiModelProperty("企业名称")
    private String companyName;

    /** 用户头像 */
    @ApiModelProperty("用户头像")
    private String avatar;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}
