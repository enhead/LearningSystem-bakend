package com.ruanxie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//TODO 无法调试：Exception in thread "main" java.lang.ClassNotFoundException: kotlinx.coroutines.debug.AgentPremain
//  找不到这个设置：https://blog.csdn.net/qq_32419139/article/details/139613771
@SpringBootApplication
public class IntelligentServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(IntelligentServerApplication.class, args);
    }

}
