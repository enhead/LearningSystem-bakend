package com.ruanxie.vo.student;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@ApiModel(description = "学生端-获取到个人的课表")
public class StudentGetCourseScheduleOfStudentVO {
    @ApiModelProperty("学号")
    private String studentId;
    @ApiModelProperty("课表")
    private Object courseSchedule;
}
