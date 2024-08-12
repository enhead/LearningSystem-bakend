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
@ApiModel(description = "学生使用教务导入时返回的数据模型")
public class StudentHuebImportVO implements Serializable {
    @ApiModelProperty("教务系统的cookie:这里目前是不太需要，主要还是担心后续会有变动，所以先以防万一一波")
    private String huebCookie;
}
