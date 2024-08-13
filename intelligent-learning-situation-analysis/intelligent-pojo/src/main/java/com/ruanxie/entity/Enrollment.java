package com.ruanxie.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Enrollment {
    private String teachingClassId;
    private String studentId;
    private String examType;
    private String grade;
    private String schoolYear;
    private String term;
}