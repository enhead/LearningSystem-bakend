package com.ruanxie.dto.user;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@ApiModel(description = "用户登录时传递的数据模型")
public class UserLoginDTO implements Serializable {
    @ApiModelProperty("账号")
    private String accountId;
    @ApiModelProperty("密码")
    private String password;
    @ApiModelProperty("角色id")
    private String role;
}
