package com.ruanxie.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseList{

    private String courseName;

    private String teacherName;

    private String venueName;

    private String dayOfWeek;

    private String weekRange;

    private String classTime;

    private Float credit;

    private Integer rebuildMark;

    private String teacherId;

    private String teachingClassName;

    private String teachingClassId;

    private String courseId;

    private String teachingClassComposition;

    private String courseNature;

    private String classHourMark;

}
