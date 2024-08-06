package com.ruanxie.dto.student;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.checkerframework.checker.units.qual.A;

import java.io.Serializable;

@Data
@ApiModel(description = "学生使用教务导入时传递的数据模型")
public class StudentHuebImportDTO implements Serializable {
    @ApiModelProperty("学号")
    private String studentId;
    @ApiModelProperty("密码")
    private String password;
    @ApiModelProperty("当前会话验证码")
    private String captcha;
}
