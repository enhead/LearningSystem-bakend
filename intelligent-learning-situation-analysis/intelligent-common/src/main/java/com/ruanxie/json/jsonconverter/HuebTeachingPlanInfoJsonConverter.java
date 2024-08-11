package com.ruanxie.json.jsonconverter;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
import org.checkerframework.checker.units.qual.A;

/**
 * 教学执行计划的基本信息查询的实体类
 */
@Data
public class HuebTeachingPlanInfoJsonConverter {
    @JSONField(name = "jxzxjhxx_id")
    private String teachingPlanInfoId;

    @JSONField(name = "zymc")
    private String majorName;

    @JSONField(name = "njdm")
    private String yearOfEntry;

    //跟json的类型不一致不用担心，会自动转换
    @JSONField(name = "kcs")
    private Integer courseCount;

    @JSONField(name = "xz")
    private Integer educationSystem;

    @JSONField(name = "zdxf")
    private Integer minimumCredits;
}
