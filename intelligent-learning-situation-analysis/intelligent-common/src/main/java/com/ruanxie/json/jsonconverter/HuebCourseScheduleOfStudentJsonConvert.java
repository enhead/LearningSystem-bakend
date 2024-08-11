package com.ruanxie.json.jsonconverter;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

@Data
public class HuebCourseScheduleOfStudentJsonConvert {
    @JSONField(name = "sjkList")
    private List<HuebPracticeCourseScheduleJsonConverter> huebPracticeCourseScheduleJsonConverter;

    @JSONField(name = "kbList")
    private List<HuebCourseScheduleJsonConverter> huebCourseScheduleJsonConverter;
}
