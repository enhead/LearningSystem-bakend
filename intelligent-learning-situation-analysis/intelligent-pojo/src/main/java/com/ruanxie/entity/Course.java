package com.ruanxie.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Course {
    private String courseId;
    private String courseName;
    private float credit;
    private String courseNature;
    private String courseType;
    private String courseCategoryName;
    private String courseOwnershipName;
    private int totalLabHours;
    private int totalTheoryHours;
    private int totalPracticeHours;
}
