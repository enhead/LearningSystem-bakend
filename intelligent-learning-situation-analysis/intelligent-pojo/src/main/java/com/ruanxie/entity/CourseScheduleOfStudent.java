package com.ruanxie.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseScheduleOfStudent {

    private List<PracticeCourse> PracticeCourse;

    private List<CourseList> CourseList;
}
