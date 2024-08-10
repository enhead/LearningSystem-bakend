package com.ruanxie.json.jsonconverter;

import com.alibaba.fastjson.annotation.JSONField;

import java.util.List;

public class CourseScheduleOfStudentJsonConvert {
    @JSONField(name = "xjkList")
    private List<PracticeCourseJsonConverter> PracticeCourseJsonConverter;

    @JSONField(name = "kbList")
    private List<CourseListJsonConverter> CourseListJsonConverter;
}
