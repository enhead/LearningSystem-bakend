package com.ruanxie.json.jsonconverter;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class HuebStudentJsonConverter {
    @JSONField(name = "XH")
    private String studentId;

    @JSONField(name = "XM")
    private String studentName;

    @JSONField(name = "ZYH_ID")
    private String majorId;//TODO 考虑：这里主要还是请求时会用到所以加上了

    @JSONField(name = "ZYMC")//这里先这样放了，后续在考虑消除冗余了
    private String majorName;

    @JSONField(name = "BJMC")
    private String className;

    @JSONField(name = "NJDM_ID")
    private String yearOfEntry;

//    @JSONField(name = "XNMC")
//    private String nowSchoolYear;
//
//    @JSONField(name = "XQM")
//    private String nowTerm;
}
