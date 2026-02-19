package com.ruoyi.user.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;

/**
 * 更新个人中心信息DTO
 * 
 * @author A1
 * @date 2025-01-27
 */
@ApiModel("更新个人中心信息DTO")
public class UpdatePersonalCenterDto {

    /** 用户名 */
    @ApiModelProperty("用户名")
    private String userName;

    /** 联系电话 */
    @ApiModelProperty("联系电话")
    private String phone;

    /** 旧密码 */
    @ApiModelProperty("旧密码")
    private String oldPassword;

    /** 新密码 */
    @ApiModelProperty("新密码")
    private String newPassword;

    public String getOldPassword() {
        return oldPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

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
}

