package com.ruanxie.service.impl;

import com.ruanxie.dto.student.StudentHuebImportDTO;
import com.ruanxie.entity.Course;
import com.ruanxie.entity.Student;
import com.ruanxie.entity.Teachingplancourseinfo;
import com.ruanxie.entity.Teachingplaninfo;
import com.ruanxie.json.jsonconverter.HuebStudentJsonConverter;
import com.ruanxie.mapper.StudentMapper;
import com.ruanxie.service.StudentService;
import com.ruanxie.utils.HuebUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service//这个别忘了，声明是业务层，同时变为组件
@Slf4j
public class StudentServiceImpl implements StudentService {

    @Autowired
    private HuebUtil huebUtil;
    @Autowired
    private StudentMapper studentMapper;
    /**
     * 获取到河北经贸大学的验证码
     * @return
     */
    @Override
    public String getHuebCaptcha() {
        String captcha=huebUtil.getCaptcha();
        return captcha;
    }

    /**
     * 获取到河北经贸大学当前登录的cookie
     * @return
     */
    @Override
    public String getHuebCookie(StudentHuebImportDTO studentHuebImportDTO) {
        String huebCookie = huebUtil.getCookies(studentHuebImportDTO.getStudentId(), studentHuebImportDTO.getPassword(), studentHuebImportDTO.getCaptcha());

        return huebCookie;
    }


    /**
     * 通过cookie，发起各种网络请求，获取到官网中的各种数据
     * @param huebCookie
     */
    @Override
    public void huebImportAllData(String huebCookie) {
        HuebStudentJsonConverter huebStudentJsonConverter=huebImportStudentData(huebCookie);
//        huebImportAllMajorCourceAndPlan(huebCookie , huebStudentJsonConverter.getMajorId());

    }

    /**
     * 导入学上基本信息
     *
     * @param huebCookie
     * @return
     */
    @Override
    public HuebStudentJsonConverter huebImportStudentData(String huebCookie) {
        //保存下学生的信息
        HuebStudentJsonConverter huebStudentJsonConverter= null;
        try {
            huebStudentJsonConverter = huebUtil.getHuebStudentJsonConverter(huebCookie);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        log.info("获取到的学生信息:{}",huebStudentJsonConverter);
        Student student=new Student();
        BeanUtils.copyProperties(huebStudentJsonConverter,student);

        //完成：将student(学生信息)保存到数据库中
        studentMapper.saveStudent(student);

        //TODO 参考：有重复数据：https://segmentfault.com/a/1190000039912996


        return huebStudentJsonConverter;
    }

    /**
     * 导入专业的教学执行计划所有的课程信息和计划(必修+限选)
     * (这里直接就一起导入了)
     *
     * @param huebCookie
     * @param majorId
     */
    @Override
    public void huebImportAllMajorCourceAndPlan(String huebCookie, String majorId) {

    }

    /**
     * 插入学生信息
     * @param student
     */
    @Override
    public void save(Student student) {
        studentMapper.saveStudent(student);
    }

    /**
     * 插入教学执行计划课程信息
     * @param teachingplancourseinfo
     */
    @Override
    public void save(Teachingplancourseinfo teachingplancourseinfo) {
        studentMapper.saveTeachingplancourseinfo(teachingplancourseinfo);
    }

    /**
     * 插入教学执行计划信息
     * @param teachingplaninfo
     */
    @Override
    public void save(Teachingplaninfo teachingplaninfo) {
        studentMapper.saveTeachingplaninfo(teachingplaninfo);
    }

    /**
     * 插入课程信息
     * @param course
     */
    @Override
    public void save(Course course) {
        studentMapper.saveCourse(course);
    }

}
