package com.ruanxie.utils;


import com.ruanxie.constant.HuebConstant.HuebLoginFormXpathConstant;
import com.ruanxie.constant.HuebConstant.HuebUrlConstant;
import io.netty.handler.codec.http.HttpResponse;
import lombok.extern.slf4j.Slf4j;
import net.lightbody.bmp.BrowserMobProxy;
import net.lightbody.bmp.core.har.Har;
import net.lightbody.bmp.filters.RequestFilter;
import org.openqa.selenium.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Set;

/**
 *  模拟登录获取到河北经贸大学的cookie
 *  （这里不在按一开始功能设计那样的设计了，这里要加入各种spring的东西）
 *  作用：(后续会利用这个cookie获取到各种数据)
 *  设计：这里只打算用一个浏览器对象（其实是能new多个的，但是又不是很有必要，所以作为了bean对象了（默认单例））
 *  尝试优化：配置多个浏览器驱动
 */
@Component
@Slf4j
public class HuebUtil {//TODO 尝试：优化：配置多个浏览器驱动
    //大部分东西都已经在bean对象配置了，直接依赖注入就行

    //抓包工具
    @Autowired
    private BrowserMobProxy browserMobProxy;//TODO 这里会添加过滤器，只抓特定请求
    //浏览器驱动(配置过的)
    @Autowired
    private WebDriver webDriver;

    //教务系统
        //这里原本想存下登录请求地址和验证码请求地址，但是想想其实这里复用性，不是很强，很多网站都是不一样的
        //验证码存储地址
    private String captchaImgPath="captcha.jpg";


    //验证码使用的的是Base64编码，所以需要这个工具类
    @Autowired
    private Base64Util base64Util;//这里没扫描到会报错，主要就是放在这个test的锅

    /**
     * 获取当前登录界面的验证码
     */
    public void getCaptcha(){
        log.info("正在获取到河北经贸大学的验证码...");
        browserMobProxy.newHar();//用来抓取各种请求响应的格式
        // 添加过滤器只抓取特定的验证码请求
        browserMobProxy.addRequestFilter((RequestFilter) (request, contents, messageInfo) -> {
            if (request.getUri().startsWith(HuebUrlConstant.CAPTCHA)) {
               return (HttpResponse) request;//继续请求
            } else {
                return null; // 忽略其他请求
            }
        });
        //当前请求的对应的操作
            //对响应拦截不需要，有这个反倒会有异常
//        browserMobProxy.addResponseFilter((ResponseFilter) (response, contents, messageInfo) -> {
//            String requestUrl = messageInfo.getUrl();
//            System.out.println(requestUrl);
//            if (requestUrl.startsWith(HuebUrlConstant.CAPTCHA)) {
////                base64Util.saveImg(contents.getTextContents(), captchaImgPath);
////                log.info(contents.getTextContents());
//                System.out.println(contents.getTextContents());
//
//            }
//        });


        //打开教务系统的登录界面
        webDriver.get(HuebUrlConstant.LOGIN_URL);
        Har har=browserMobProxy.getHar();
        // 遍历请求条目请输出请求
            //最后就是List
        har.getLog().getEntries().forEach(entry -> {
            String requestUrl = entry.getRequest().getUrl();
            log.info(requestUrl);
            if (requestUrl.startsWith(HuebUrlConstant.CAPTCHA)) {//验证码的请求开头
                base64Util.saveImg(entry.getResponse().getContent().getText(),captchaImgPath);
//                log.info(entry.getResponse().getContent().getText());
                System.out.println(requestUrl+"\n"+entry.getResponse().getContent().getText());
            }
        });
    }

    /**
     * 从当前浏览器中获取请求体中的cookies形式
     * @return
     */
    public String changeCoookies(){
        Set<Cookie> localDriverCookies = webDriver.manage().getCookies();
        String cookies="";
        for(Cookie cookie:localDriverCookies){
            cookies+=cookie.getName();
            cookies+='=';
            cookies+=cookie.getValue();
            cookies+=";";
        }
        return cookies;
    }

    //DONE 输入账号信息

    /**
     * 输入学生的账号信息，并且获取到cookie
     * @param studentId:学号
     * @param password:密码
     * @param captcha:验证码
     * @return : 河北经贸大学的cookie信息
     */
    public String getCookies(String studentId,String password,String captcha)  {
        log.info("正在填入账号信息...");
        //定位到账号密码验证码
        WebElement captchaWebElement=webDriver.findElement(new By.ByXPath(HuebLoginFormXpathConstant.CAPTCHA_XPATH));
                                        //((new By.ByXPath("//*[@id=\"captcha\"]")));
        captchaWebElement.sendKeys(captcha);
        //填写账号密码
        WebElement usernameWebElement = webDriver.findElement(new By.ByXPath(HuebLoginFormXpathConstant.USERNAME_XPATH));
                                        //(new By.ByXPath("//*[@id=\"username\"]"));
        WebElement passwordWebElement = webDriver.findElement(new By.ByXPath(HuebLoginFormXpathConstant.PASSWORD_XPATH));
                                        //(new By.ByXPath("//*[@id=\"password\"]"));
        usernameWebElement.sendKeys(studentId);
        passwordWebElement.sendKeys(password);
        //定位到提交组件
        WebElement submitWebElement = webDriver.findElement(new By.ByXPath("//*[@id=\"login_submit\"]"));
        submitWebElement.click();
        return changeCoookies();
    }

}
