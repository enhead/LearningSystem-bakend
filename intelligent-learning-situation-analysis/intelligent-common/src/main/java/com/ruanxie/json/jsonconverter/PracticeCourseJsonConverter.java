package com.ruanxie.json.jsonconverter;

import com.alibaba.fastjson.annotation.JSONField;

import java.util.List;

public class PracticeCourseJsonConverter {
    @JSONField(name = "jsxm")
    private String teacherName;

    @JSONField(name = "jxbzh")
    private String teachingClassComposition;

    @JSONField(name = "kcmc")
    private String courseName;

    @JSONField(name = "qsjsz")
    private String start_end_week;

    @JSONField(name = "xf")
    private Float credit;
}
