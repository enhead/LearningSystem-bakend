package com.ruanxie.controller.teaching;

import com.ruanxie.entity.Student;
import com.ruanxie.service.TeachingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 教学管理端
 */
@RestController
@RequestMapping("/api/teaching")
@Slf4j
public class TeachingController {
    @Autowired
    private TeachingService teachingService;



}
