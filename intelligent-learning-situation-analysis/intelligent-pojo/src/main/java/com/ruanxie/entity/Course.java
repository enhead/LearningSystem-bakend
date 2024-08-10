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
    private Float credit;
    private String courseNature;
    private String courseType;
    private String courseCategoryName;
    private String courseOwnershipName;
    private Integer totalLabHours;
    private Integer totalTheoryHours;
    private Integer totalPracticeHours;
}
