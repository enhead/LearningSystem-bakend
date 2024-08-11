package com.ruanxie.json.jsonconverter;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class HuebPracticeCourseScheduleJsonConverter {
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
