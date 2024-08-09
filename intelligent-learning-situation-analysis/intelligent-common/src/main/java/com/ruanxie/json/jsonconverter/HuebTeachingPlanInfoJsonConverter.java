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

    @JSONField(name = "bjgs")
    private String majorName;

    @JSONField(name = "njdm")
    private String yearOfEntry;

    @JSONField(name = "kcs")
    private String courseCount;

    @JSONField(name = "xz")
    private String educationSystem;

    @JSONField(name = "zdxf")
    private String minimumCredits;
}
