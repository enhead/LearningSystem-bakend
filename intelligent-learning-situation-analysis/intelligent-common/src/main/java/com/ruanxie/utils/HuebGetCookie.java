package com.ruanxie.utils;


import net.lightbody.bmp.BrowserMobProxy;
import net.lightbody.bmp.BrowserMobProxyServer;
import net.lightbody.bmp.client.ClientUtil;
import net.lightbody.bmp.core.har.Har;
import net.lightbody.bmp.proxy.CaptureType;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Set;

//@Component
//模拟登录获取cookie
public class HuebGetCookie {
    //浏览器内核（谷歌,edge,火狐）
        //这里因为有多个浏览器，这里就用edge了,理论上是可以配置多个的
    private String browserDriver="webdriver.edge.driver";
    private String browserURL="src/main/resources/edgedriver_win64/msedgedriver.exe";
    //抓包工具
    private BrowserMobProxy proxy;
    //浏览器驱动的配置
    DesiredCapabilities capabilities;

    //浏览器驱动
    private WebDriver driver;

    //教务系统
        //这里原本想存下登录请求地址和验证码请求地址，但是想想其实这里复用性，不是很强，很多网站都是不一样的
        //验证码存储地址
    private String captchaImgPath="captcha.jpg";


    /**
     * 主要就是配置信息
     */
    public void init(){
        //下面这些就是selenium和proxy一堆基本配置
            //最好就是要会点英语，网上关于java使用的资料其实不太全
        // 设置 Microsoft Edge WebDriver 的路径
        System.setProperty(browserDriver,browserURL);//这里其实是能放在配置文件中，这里为了图省事了
        //创建BrowserMob Proxy抓包工具实例
        proxy=new BrowserMobProxyServer();
        proxy.start();//这里会运行在一个随机的端口
        proxy.setHarCaptureTypes(CaptureType.RESPONSE_CONTENT);
        proxy.enableHarCaptureTypes(CaptureType.RESPONSE_BINARY_CONTENT);
        //配置代理浏览器
        //在Selenium中，所需的能力是一种可选配置选项，用于自定义和控制不同浏览器的行为。
                /*一堆我还没有接触到的功能：随便举几个感兴趣的：
                    1.网络请求、
                    2.IP伪装和地理位置模拟
                    还有一堆*/
        //创建一个Selenium代理对象，这个proxy能够定义端口
        Proxy seleniumProxy= ClientUtil.createSeleniumProxy(proxy);//别导错包
            //这个别看很多余，但是少了这个是会报错的
        capabilities=new DesiredCapabilities();
        capabilities.setCapability(CapabilityType.PROXY,seleniumProxy);
        capabilities.setAcceptInsecureCerts(true);//一定要设置这个不然会警告

        //创建一个HAR，会给捕获的东西创建一个名字
            //HAR（HTTP Archive）是一种用于记录和存储HTTP会话的格式
            //就是你看到网络请求中的各种信息
        proxy.newHar("com.hueb");
    }

    //这里没扫描到会报错，主要就是放在这个test的锅
    @Autowired
    private Base64Util base64Util;
    /**
     * 获取当前登录界面的验证码
     */
    public void getCaptcha(){
        //开启一个浏览器，来模拟登录
        driver=new EdgeDriver(capabilities);
        //打开教务系统的登录界面
        driver.get("https://jwxt.webvpn.hueb.edu.cn/jwglxt/xtgl/index_initMenu.html?jsdm=&_t=1711540059835");
        Har har=proxy.getHar();
        // 遍历请求条目请输出请求
            //最后就是List
        har.getLog().getEntries().forEach(entry -> {
            String requestUrl = entry.getRequest().getUrl();
            if (requestUrl.startsWith("https://cas-443.webvpn.hueb.edu.cn/authserver/getCaptcha.htl")) {//验证码的请求开头
                base64Util.saveImg(entry.getResponse().getContent().getText(),captchaImgPath);
            }
        });
    }

    /**
     * 从当前浏览器中获取请求体中的cookies形式
     * @return
     */
    public String changeCoookies(){
        Set<Cookie> localDriverCookies = driver.manage().getCookies();
        String cookies="";
        for(Cookie cookie:localDriverCookies){
            cookies+=cookie.getName();
            cookies+='=';
            cookies+=cookie.getValue();
            cookies+=";";
        }
        return cookies;
    }

    //TODO 输入账号信息
    /*
    public String getCookies(HuebAccount huebAccount)  {
        //定位到账号密码验证码
        WebElement captcha=driver.findElement((new By.ByXPath("//*[@id=\"captcha\"]")));
        captcha.sendKeys(huebAccount.getCapture());
        //填写账号密码
        WebElement username = driver.findElement(new By.ByXPath("//*[@id=\"username\"]"));
        WebElement password = driver.findElement(new By.ByXPath("//*[@id=\"password\"]"));
        username.sendKeys(huebAccount.getStuId());
        password.sendKeys(huebAccount.getPassword());
        //定位到提交组件
        WebElement submit=driver.findElement(new By.ByXPath("//*[@id=\"login_submit\"]"));
        submit.click();

        return changeCoookies();
    }
    */
}
