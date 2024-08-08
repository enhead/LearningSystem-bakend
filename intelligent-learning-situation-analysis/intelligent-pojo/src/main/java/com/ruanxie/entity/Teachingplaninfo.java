package com.ruanxie.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Teachingplaninfo {
    private String teachingPlanInfoId; // 教学执行计划信息ID
    private String majorName;          // 专业名
    private String yearOfEntry;        // 年级
    private int courseCount;           // 课程数
    private String educationSystem;    // 学制
    private int minimumCredits;        // 最低学分
}
