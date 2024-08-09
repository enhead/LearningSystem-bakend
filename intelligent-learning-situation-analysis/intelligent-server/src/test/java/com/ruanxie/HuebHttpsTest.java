package com.ruanxie;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.ruanxie.constant.HuebConstant.HuebResponseJsonConstant;
import com.ruanxie.json.jsonconverter.HuebStudentJsonConverter;
import com.ruanxie.json.jsonconverter.HuebTeachingPlanInfoJsonConverter;
import com.ruanxie.properties.CollegeProperties;
import com.ruanxie.properties.WebDriverProperties;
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

}
