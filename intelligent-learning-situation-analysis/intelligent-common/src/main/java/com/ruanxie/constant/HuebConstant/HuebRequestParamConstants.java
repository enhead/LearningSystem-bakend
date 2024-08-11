package com.ruanxie.constant.HuebConstant;

public class HuebRequestParamConstants {
    // 学年参数名称
    public static final String SCHOOL_YEAR_PARAM = "xnm";
    // 学期参数名称
    public static final String TERM_PARAM = "xqm";
    // 年级代码id名称
    public static final String YEAR_OF_ENTRY_ID_PARAM="njdm_id";
    //专业号id名称
    public static final String MAJOR_ID_PARAM="zyh_id";

    //教学执行计划对应的id名称
    public static final String TEACHING_PLAN_INFO_ID_PARAM="jxzxjhxx_id";
    // 审核状态参数名称（本字段只有在查询 教学执行计划课程信息 时需要用到）
    public static final String REVIEW_STATUS_PARAM = "shzt";

    //一次分页查询的个数
    public static final String QUERY_MODEL_SHOW_COUNT_PARAM="queryModel.showCount";
    //查询个数一个尽可能大的值
    public static final String QUERY_MODEL_SHOW_COUNT_PARAM_MAX_VALUE="200";
}
