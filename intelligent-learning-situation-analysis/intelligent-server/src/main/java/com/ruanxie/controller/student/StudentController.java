package com.ruanxie.controller.student;

import com.ruanxie.context.BaseContext;
import com.ruanxie.dto.student.StudentHuebImportDTO;
import com.ruanxie.entity.Course;
import com.ruanxie.entity.Student;
import com.ruanxie.result.Result;
import com.ruanxie.service.StudentService;
import com.ruanxie.vo.student.MajorTeachingPlanInfoVO;
import com.ruanxie.vo.student.StudenGetHuebCaptchaVO;
import com.ruanxie.vo.student.StudentHuebImportVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

/**
 * 学生端
 */
@RestController
@RequestMapping("/student")
@Slf4j
@Api(tags = "学生端")
public class StudentController {
    @Autowired
    private StudentService studentService;
    /**
     * 获取到河北经贸大学的验证码
     * (这里是通过selenium+proxy，模拟登录浏览器获取到的)
     * @return
     */
    @GetMapping("/getHuebCaptcha")
    @ApiOperation("获取到河北经贸大学的验证码")
    public Result<StudenGetHuebCaptchaVO> GetHuebCaptcha(){
        log.info("接到获取河北经贸大学的验证码的请求...");
        String captcha= studentService.getHuebCaptcha();
        StudenGetHuebCaptchaVO studenGetHuebCaptchaVO=new StudenGetHuebCaptchaVO(captcha);
        return Result.success(studenGetHuebCaptchaVO);
    }
    //TODO 直接一气呵成，还是分步完成
    //  可以分为获取cookie，再一步步获取其他数据

    /**
     * 导入河北经贸大学教务系统数据
     * @return
     */
    @PostMapping("/huebImport")
    @ApiOperation("导入河北经贸大学教务系统的数据")
    public Result<StudentHuebImportVO> HuebImport(@RequestBody StudentHuebImportDTO studentHuebImportDTO) throws IOException {
        log.info("接受到教务导入请求");
        String huebCookie=studentService.getHuebCookie(studentHuebImportDTO);
        StudentHuebImportVO studentHuebImportVO=new StudentHuebImportVO(huebCookie);

        //TODO 导入教务系统的所有数据，暂时先放在这里，后续也能分下模块
        studentService.huebImportAllData(huebCookie);

        return Result.success(studentHuebImportVO);
    }


    @Autowired
    WebDriver webDriver;


    /**
     * 查询专业教学执行计划
     * @return
     */
    @GetMapping("/getMajorTeachingPlanInfo")
    @ApiOperation("查询专业教学执行计划")
    public Result<MajorTeachingPlanInfoVO> getMajorTeachingPlanInfo(){
        MajorTeachingPlanInfoVO majorTeachingPlanInfoVO=studentService.getMajorTeachingPlanInfo();
        return Result.success(majorTeachingPlanInfoVO);
    }

}
