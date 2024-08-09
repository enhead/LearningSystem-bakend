package com.ruanxie.json.jsonconverter;

import com.alibaba.fastjson.annotation.JSONField;

/**
 * 完整的教学执行计划的查询（包含记录：课程表和教学计划课程信息表）
 */
public class HuebTeachingPlanCourseInfoJsonConverter {
    //课程的一些属性
    @JSONField(name = "kch")
    private String courseId;

    @JSONField(name = "kcmc")
    private String courseName;

    @JSONField(name = "xf")
    private Float credit;

    @JSONField(name = "kcxzmc")
    private String courseNature;

    @JSONField(name = "kcxzdm")
    private String courseType;

    @JSONField(name = "kclbmc")
    private String courseCategoryName;

    @JSONField(name = "kcgsmc")//这个字段还需要额外从课表中获取
    private String courseOwnershipName;

    @JSONField(name = "xsdm_01")
    private Integer totalTheoryHours;

    @JSONField(name = "xsdm_02")
    private Integer totalLabHours;

    @JSONField(name="xsdm_04")
    private Integer totalPraticeHours;








}
