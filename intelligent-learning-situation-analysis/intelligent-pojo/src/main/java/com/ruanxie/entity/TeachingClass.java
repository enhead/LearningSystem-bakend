package com.ruanxie.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeachingClass {
    private String teachingClassId;
    private String teachingClassName;
    private String courseId;
//    private String teachingClassComposition;
}
