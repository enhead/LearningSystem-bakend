package com.ruanxie.controller.teaching;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 教学管理端
 */
@RestController
@RequestMapping("/teaching")
@Slf4j
public class TeachingController {
    @RequestMapping("/test")
    public String test(){

        return "success";
    }


}
