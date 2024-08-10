package com.ruanxie.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PracticeCourse {
    private String teacherName;

    private String teachingClassComposition;

    private String courseName;

    private String start_end_week;

    private Float credit;
}
