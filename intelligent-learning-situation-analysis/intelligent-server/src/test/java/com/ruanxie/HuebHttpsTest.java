package com.ruanxie;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruanxie.constant.HuebConstant.HuebRequestParamConstants;
import com.ruanxie.constant.HuebConstant.HuebResponseJsonConstant;
import com.ruanxie.constant.HuebConstant.HuebUrlConstant;
import com.ruanxie.json.jsonconverter.*;
import com.ruanxie.properties.CollegeProperties;
import com.ruanxie.properties.WebDriverProperties;
import com.ruanxie.service.StudentService;
import com.ruanxie.utils.HuebUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.message.BasicNameValuePair;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


@SpringBootTest
@Slf4j
public class HuebHttpsTest {
    Scanner scanner=new Scanner(System.in);

    @Autowired
    CollegeProperties collegeProperties;

    /**
     * 这里用一个其实可以不设为全局参数，只是设了比较简单
     */
    @Test
    void testCollegeGlobalParameters(){
        System.out.println(collegeProperties);
    }

    @Autowired
    CloseableHttpClient httpClient;

    /**
     * 测试通过httpclient+fastjson获取到大学数据
     * 前置操作：获取cookie并输入
     * @throws IOException
     */
    @Test
    public void testHuebHttps() throws IOException {
        HttpPost httpPost = new HttpPost("https://jwxt.webvpn.hueb.edu.cn/jwglxt/kbcx/xskbcx_cxXsgrkb.html?gnmkdm=N2151");
        List<NameValuePair> params = new ArrayList<>();
        //这里发现需要获取到学年名，虽然还是有挺多种方法可以获取，或者设置，但是这里选择直接从学号解析出来（这样其实是有一定风险的）
        params.add(new BasicNameValuePair("xnm","2023"));
        params.add(new BasicNameValuePair("xqm","12"));
        // 将参数编码为表单实体
        httpPost.setEntity(new UrlEncodedFormEntity(params));

        httpPost.setHeader("cookie",scanner.next());
        // 执行 HTTP Post 请求
        HttpResponse response = httpClient.execute(httpPost);


        // 获取响应状态码
        int statusCode = response.getStatusLine().getStatusCode();
        System.out.println("Response Code: " + statusCode);
        // 处理响应
        HttpEntity entity = response.getEntity();
        BufferedReader rd = new BufferedReader(new InputStreamReader(entity.getContent()));
//        System.out.println(rd.readLine());
        String courseSchedule=rd.readLine();

        //处理成类
        JSONObject jsonObject= JSONObject.parseObject(courseSchedule);
        HuebStudentJsonConverter huebStudentJsonConverter =jsonObject.getObject("xsxx", HuebStudentJsonConverter.class);
        System.out.println(huebStudentJsonConverter);

    }

    @Autowired
    private WebDriverProperties webDriverProperties;

    @Test
    public void testWebDriverProperties(){
        System.out.println(webDriverProperties);
    }

    @Test
    public void testFastJson(){
        String responseJsonString=scanner.next();
        JSONObject jsonObject = JSON.parseObject(responseJsonString);
        JSONArray itemsArray = jsonObject.getJSONArray(HuebResponseJsonConstant.RESULT_NAME);
        List<HuebTeachingPlanInfoJsonConverter> teachingPlanInfoJsonConverterList = itemsArray.toJavaList(HuebTeachingPlanInfoJsonConverter.class);
        System.out.println(teachingPlanInfoJsonConverterList);
    }

    /**
     * 测试通过httpclient获取到教学执行计划中专业相关的信息封装后的方法
     * 测试成功
     *
     */
    @Autowired
    HuebUtil huebUtil;
    @Test
    public void testHuebUtilGetHuebTeachingPlanInfoJsonConverter() throws IOException {
        HuebTeachingPlanInfoJsonConverter huebTeachingPlanInfoJsonConverter = huebUtil.getHuebTeachingPlanInfoJsonConverter(scanner.next(), "2022", "4551");
        System.out.println(huebTeachingPlanInfoJsonConverter);

    }

    //测试导入教务执行计划 课程信息
    @Test
    public void getHuebTeachingPlanCourseInfoJsonConverterList() throws Exception{
        //设置对应的请求体
        List<NameValuePair> params = new ArrayList<>();
        params.add(new BasicNameValuePair(HuebRequestParamConstants.TEACHING_PLAN_INFO_ID_PARAM,"20224511"));
        params.add(new BasicNameValuePair(HuebRequestParamConstants.REVIEW_STATUS_PARAM,null));

//        System.out.println('1');
        System.out.println(huebUtil.getHuebJsonConverterObject(HuebUrlConstant.TEACHING_PLAN_COURSE_INFO_URL,scanner.next(),params, HuebTeachingPlanCourseInfoJsonConverter.class));
//        List<HuebTeachingPlanCourseInfoJsonConverter> huebJsonConverterObjectList = huebUtil.getHuebJsonConverterObject(HuebUrlConstant.TEACHING_PLAN_COURSE_INFO_URL, scanner.next(), params, HuebTeachingPlanCourseInfoJsonConverter.class);
//        for(HuebTeachingPlanCourseInfoJsonConverter huebTeachingPlanCourseInfoJsonConverter:huebJsonConverterObjectList){
//            System.out.println(huebTeachingPlanCourseInfoJsonConverter.getSuggestedTerm());
//        }

    }

    @Autowired
    StudentService studentService;

    /**
     * 经过测试和debug，发现httpclient必须要释放连接否则会进入阻塞状态
     * @throws IOException
     */
    @Test
    public void testHuebUtilGetHuebTeachingPlanCourseInfoJsonConverterList() throws IOException {
//        System.out.println(huebUtil.getHuebTeachingPlanCourseInfoJsonConverterList(scanner.next(), "20224511"));
        String huebCookie= scanner.next();
        for(int i=0;i<10;++i){
            studentService.huebImportAllMajorCourceAndPlan(huebCookie, "20224511");
        }
    }

    /**
     * 将实体类转换为json，但是发现失败了，这里不想让@JSONField(name = "")生效，但是它一直会生效
     * @throws IOException
     */
    @Test void testHuebUtilGetHuebCourseScheduleOfStudentJsonConvert() throws IOException {
//        TODO 未解决：这里又用Jackson的原因是因为，fastjson序列化时，没办法忽视@JSONField注解，还是会按这个序列化，而不是按原来的属性名
        String huebCookie= scanner.next();
//        //获取到对应课表数据
        HuebCourseScheduleOfStudentJsonConvert huebCourseScheduleOfStudentJsonConvert = huebUtil.getHuebCourseScheduleOfStudentJsonConvert(huebCookie);
//        //将课表数据转化为json格式
//        SerializeConfig serializeConfig = new SerializeConfig();
//        serializeConfig.setAsmEnable(false);
////        String courseScheduleJson = JSON.toJSONString(huebCourseScheduleOfStudentJsonConvert,serializeConfig, SerializerFeature.WriteNonStringKeyAsString);
//        // 将课表数据转化为 JSON 格式
//        String courseScheduleJson = JSON.toJSONString(huebCourseScheduleOfStudentJsonConvert, serializeConfig, SerializerFeature.WriteMapNullValue, SerializerFeature.UseSingleQuotes);
//        //设置完第二个参数：`fastjson 会使用类中的属性名而不是 @JSONField 注解中的名字。

        ObjectMapper objectMapper = new ObjectMapper();
        String courseScheduleJson = objectMapper.writeValueAsString(huebCourseScheduleOfStudentJsonConvert);
        System.out.println(courseScheduleJson);
    }

    @Test
    public void test_huebImportCourseScheduleOfStudent() throws IOException {
        studentService.huebImportCourseScheduleOfStudent(scanner.next());

    }

    @Test
    public void test_HuebUtil_getCurrentHuebCourseGradeOfStudentJsonConvertList() throws IOException {
        String huebCookie= scanner.next();
        List<HuebCourseGradeOfStudentJsonConvert> currentHuebCourseGradeOfStudentJsonConvertList = huebUtil.getHuebCourseGradeOfStudentJsonConvertList(huebCookie,null,null);
        System.out.println(currentHuebCourseGradeOfStudentJsonConvertList);

    }

    /**
     * 完善和debug，把null存为0
     * @throws IOException
     */
    @Test
    public void test_HuebCourse() throws IOException {
        String huebCookie= scanner.next();
        List<HuebTeachingPlanCourseInfoJsonConverter> huebTeachingPlanCourseInfoJsonConverterList = huebUtil.getHuebTeachingPlanCourseInfoJsonConverterList(huebCookie, "20224511");
        System.out.println(huebTeachingPlanCourseInfoJsonConverterList);
    }
}
