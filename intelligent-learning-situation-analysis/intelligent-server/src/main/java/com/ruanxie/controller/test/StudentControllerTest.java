package com.ruanxie.controller.test;

import com.ruanxie.entity.Course;
import com.ruanxie.entity.Student;
import com.ruanxie.entity.TeachingPlanCourseInfo;
import com.ruanxie.entity.TeachingPlanInfo;
import com.fasterxml.jackson.databind.ser.Serializers;
import com.ruanxie.context.BaseContext;
import com.ruanxie.dto.student.CoursePageQueryDTO;
import com.ruanxie.entity.*;

import com.ruanxie.result.PageResult;
import com.ruanxie.result.Result;
import com.ruanxie.service.StudentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/test")
@Slf4j
@Api(tags = "测试端")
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
     * @param teachingPlanCourseInfo
     * @return
     */
    @PostMapping("/teachingPlanCourseInfoSaveTest")
    @ApiOperation("教学执行计划课程信息插入测试")
    public String teachingPlanCourseInfoSaveTest(@RequestBody TeachingPlanCourseInfo teachingPlanCourseInfo){
        studentService.save(teachingPlanCourseInfo);
        return "success";
    }

    /**
     * 插入教学执行计划信息
     * @param teachingPlanInfo
     * @return
     */
    @PostMapping("/teachingPlanInfoSaveTest")
    @ApiOperation("教学执行计划信息插入测试")
    public String teachingPlanInfoSaveTest(@RequestBody TeachingPlanInfo teachingPlanInfo){
        studentService.save(teachingPlanInfo);
        return "success";
    }

    /**
     * 导入学生课程信息测试
     * @param courseSchedule
     * @return
     */
    @PostMapping("/courseScheduleOfStudentSaveTest")
    @ApiOperation("导入学生课程信息测试")
    public String courseScheduleOfStudentSaveTest(@RequestBody String courseSchedule){
        //TODO 使用了BaseContest类，可能会有修改
        String studentId=BaseContext.getCurrentId();
        studentService.save(studentId,courseSchedule);
        return "success";
    }

    /**
     * json数据存取测试
     * @param jsonString
     * @return
     */
    @PostMapping("/jsonSaveTest")
    @ApiOperation("json数据存取测试")
    public String jsonSaveTest(@RequestBody String jsonString){
        studentService.save(jsonString);
        return BaseContext.getCurrentId();
    }

    /**
     * 查询学生课程信息测试
     * @return
     */
    @GetMapping("/courseScheduleOfStudentSelectTest")
    @ApiOperation("查询学生课程信息测试")
    public CourseScheduleOfStudent courseScheduleOfStudentSelectTest(){
        return studentService.selectCourseScheduleOfStudent();
    }

//    @GetMapping("/coursePageQueryTest")
//    @ApiOperation("分页查询课程信息并依据条件自定义排序测试")
//    public Result<PageResult> coursePageQueryTest(CoursePageQueryDTO coursePageQueryDTO){
//
//        PageResult pageResult=studentService.coursePageQuery(coursePageQueryDTO);
//
//        return Result.success(pageResult);
//
//    }

}
