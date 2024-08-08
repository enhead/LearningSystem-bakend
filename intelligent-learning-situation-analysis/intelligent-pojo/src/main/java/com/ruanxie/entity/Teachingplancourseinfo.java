package com.ruanxie.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Teachingplancourseinfo {
    private String teachingPlanCourseInfoId; // 教学执行计划课程信息ID
    private String courseId;                 // 课程号ID
    private String teachingPlanInfoId;       // 教学执行计划信息ID
    private String suggestedYear;            // 建议修读学年
    private char suggestedTerm;              // 建议修读学期，这里使用char类型，因为数据库中定义为CHAR(1)
    private boolean coreCourseFlag;          // 专业核心课标记
}
