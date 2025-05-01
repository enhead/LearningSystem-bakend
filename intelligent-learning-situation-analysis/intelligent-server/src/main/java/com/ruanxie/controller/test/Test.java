package com.ruanxie.controller.test;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import net.lightbody.bmp.BrowserMobProxy;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@Api(tags = "测试端")
@Slf4j
public class Test {
    @PostMapping("/abc")
    @ApiOperation("测试")
    public String test(){
        return "success";
    }


    /**
     * 本处测试能否打开浏览器
     */
    @Autowired
    WebDriver webDriver;
    @Autowired
    BrowserMobProxy browserMobProxy;
    @PostMapping("/seleniumAndProxy")
    @ApiOperation("测试selenium和Proxy")
    public String testSeleniumAndProxy() throws Exception{
        // 使用 ClassPathResource 来加载资源路径
        webDriver.get("https://www.example.com/");
        return "success";
    }
}
