package com.ruanxie.controller.test;

import com.ruanxie.entity.Course;
import com.ruanxie.entity.Student;
import com.ruanxie.entity.Teachingplancourseinfo;
import com.ruanxie.entity.Teachingplaninfo;
import com.ruanxie.service.StudentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/studentTest")
@Slf4j
@Api(tags = "学生端测试")
public class StudentControllerTest {
    @Autowired
    private StudentService studentService;

    /**
     * 插入学生信息
     * @param student
     * @return
     */
    @PostMapping("/studentSavetest")
    @ApiOperation("学生插入测试")
    public String studentSavetest(@RequestBody Student student){
        studentService.save(student);
        return "success";
    }

    /**
     * 插入课程信息
     * @param course
     * @return
     */
    @PostMapping("/courseSaveTest")
    @ApiOperation("课程插入测试")
    public String courseSaveTest(@RequestBody Course course){
        studentService.save(course);
        return "success";
    }

    /**
     * 插入教学执行计划课程信息
     * @param teachingplancourseinfo
     * @return
     */
    @PostMapping("/TPcourseinfoSaveTest")
    @ApiOperation("教学执行计划课程信息插入测试")
    public String TpcourseinfoSaveTest(@RequestBody Teachingplancourseinfo teachingplancourseinfo){
        studentService.save(teachingplancourseinfo);
        return "success";
    }

    /**
     * 插入教学执行计划信息
     * @param teachingplaninfo
     * @return
     */
    @PostMapping("/TPinfoSaveTest")
    @ApiOperation("教学执行计划信息插入测试")
    public String TPinfoSaveTest(@RequestBody Teachingplaninfo teachingplaninfo){
        studentService.save(teachingplaninfo);
        return "success";
    }
}
