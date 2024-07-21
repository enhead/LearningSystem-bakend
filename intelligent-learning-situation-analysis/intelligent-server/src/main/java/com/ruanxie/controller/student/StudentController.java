package com.ruanxie.controller.student;

import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 学生端
 */
@RestController
@RequestMapping("/student")
@Slf4j
public class StudentController {
    @RequestMapping("/test")
    public String test(){
        return "success";
    }
}
