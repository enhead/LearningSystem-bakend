package com.ruanxie.json.jsonconverter;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;


//TODO 待完善：教学执行计划中没有的数据，需要补充
@Data
public class HuebCourseGradeOfStudentJsonConvert {
    @JSONField(name = "jxb_id")
    private String teachingClassId;

    @JSONField(name = "jxbmc")
    private String teachingClassName;

    @JSONField(name = "kch_id")
    private String courseId;

//    @JSONField(name = "bj")
//    private String teachingClassComposition;
    //在成绩表中没有这个

    @JSONField(name = "xh")
    private String studentId;

    @JSONField(name = "ksxz")
    private String examType;

    @JSONField(name = "cj")
    private String grade;

    @JSONField(name = "xnm")//这个修改的更符合需求
    private String schoolYear;

    @JSONField(name = "xqmmc")
    private String term;

    @JSONField(name = "kcmc")
    private String courseName;

    @JSONField(name = "xf")
    private Float credit;

    @JSONField(name = "kcxzmc")
    private String courseNature;

    @JSONField(name = "kcbj")
    private String courseType;

    @JSONField(name = "kclbmc")
    private String courseCategoryName;

    @JSONField(name = "kcgsmc")
    private String courseOwnershipName;
}
