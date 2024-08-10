package com.ruanxie.entity;

import io.swagger.models.auth.In;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeachingPlanInfo  {
    private String teachingPlanInfoId; // 教学执行计划信息ID
    private String majorName;          // 专业名
    private String yearOfEntry;        // 年级
    private Integer courseCount;           // 课程数
    private Integer educationSystem;        // 学制
    private Integer minimumCredits;        // 最低学分
}
