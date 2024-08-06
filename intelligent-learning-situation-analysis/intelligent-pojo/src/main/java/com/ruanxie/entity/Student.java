package com.ruanxie.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    private String studentId;   // 学号
    private String studentName; // 学生姓名
    private String majorId;     // 专业号
    private String majorName;   // 专业名
    private String className;   // 班级，例如："软工22_1"
    private String yearOfEntry; // 年级
}
