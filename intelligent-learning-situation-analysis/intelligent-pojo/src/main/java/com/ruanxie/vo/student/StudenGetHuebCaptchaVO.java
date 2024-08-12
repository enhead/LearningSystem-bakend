package com.ruanxie.vo.student;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "学生获取河北经贸大学验证码返回的数据格式")
public class StudenGetHuebCaptchaVO implements Serializable {
    @ApiModelProperty("验证码")
    String captcha;
}
