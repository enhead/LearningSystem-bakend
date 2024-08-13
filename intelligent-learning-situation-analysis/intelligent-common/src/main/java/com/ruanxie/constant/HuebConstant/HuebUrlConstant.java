package com.ruanxie.constant.HuebConstant;

/**
 * 存储河北经贸大学的各种请求路径
 */
public class HuebUrlConstant {
    public static final String CAPTCHA="https://cas-443.webvpn.hueb.edu.cn/authserver/getCaptcha.htl";
    public static final String LOGIN_URL=//"https://cas-443.webvpn.hueb.edu.cn/authserver/login?service=https%3A%2F%2Fjwxt.webvpn.hueb.edu.cn%2Fjwglxt%2Fxtgl%2Findex_initMenu.html%3Fjsdm%3D%26_t%3D1711540059835";
                                            "https://cas-443.webvpn.hueb.edu.cn/authserver/login";
    public static final String LOGOUT="https://cas-443.webvpn.hueb.edu.cn/cas/logout?service=https://webvpn.heuet.edu.cn";
    public static final String EDUCATIONA_ADMINISTRATION_MANAGEMENT_SYSTEM=//"https://ehall-443.webvpn.hueb.edu.cn/xs/index.html#/ServiceShow?isMobile=2&wid=1076884413272760320";
//            "https://jwxt.webvpn.hueb.edu.cn/jwglxt/xtgl/index_initMenu.html?jsdm=&_t=1711540059835";//发现是我自己独有的
    "https://jwxt.webvpn.hueb.edu.cn/jwglxt/xtgl/index_initMenu.html";//这里修改成这个

            //跳转到这个界面会自动跳转到登录界面，但是有个缺点就是登录成功后，没法再次登录

    // 课表查询 URL
    public static final String COURCES_SCHEDULE_OF_STUDENT_URL = "https://jwxt.webvpn.hueb.edu.cn/jwglxt/kbcx/xskbcx_cxXsgrkb.html?gnmkdm=N2151";
    //教学执行计划的专业URL
    public static final String TEACHING_PLAN_INFO_URL="https://jwxt.webvpn.hueb.edu.cn/jwglxt/jxzxjhgl/jxzxjhck_cxJxzxjhckIndex.html?doType=query&gnmkdm=N153540";
    //教学执行计划的专业课程信息URL
    public static final String TEACHING_PLAN_COURSE_INFO_URL="https://jwxt.webvpn.hueb.edu.cn/jwglxt/jxzxjhgl/jxzxjhkcxx_cxJxzxjhkcxxIndex.html?doType=query&gnmkdm=N153540";
    //成绩查询
    public static final String COURCES_GRADE_OF_STUDENT_URL="https://jwxt.webvpn.hueb.edu.cn/jwglxt/cjcx/cjcx_cxXsgrcj.html?doType=query&gnmkdm=N305005";

}
