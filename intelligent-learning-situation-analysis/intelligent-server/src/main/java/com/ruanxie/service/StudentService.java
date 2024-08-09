package com.ruanxie.service;

import com.ruanxie.dto.student.StudentHuebImportDTO;
import com.ruanxie.entity.Course;
import com.ruanxie.entity.Student;
import com.ruanxie.entity.Teachingplancourseinfo;
import com.ruanxie.entity.Teachingplaninfo;
import com.ruanxie.json.jsonconverter.HuebStudentJsonConverter;

public interface StudentService {

    /**
     * 获取到河北经贸大学的验证码
     * @return
     */
    String getHuebCaptcha();

    /**
     * 获取到河北经贸大学当前登录的cookie
     * @return
     */
    String getHuebCookie(StudentHuebImportDTO studentHuebImportDTO);


    /**
     * 通过cookie，发起各种网络请求，获取到官网中的各种数据
     * @param huebCookie
     */
    void huebImportAllData(String huebCookie);

    /**
     * 导入学生基本信息
     *
     * @param huebCookie
     * @return
     */
    HuebStudentJsonConverter huebImportStudentData(String huebCookie);

    /**
     * 导入专业的教学执行计划所有的课程信息和计划(必修+选修)
     *
     * @param huebCookie
     * @param majorId
     */
    void huebImportAllMajorCourceAndPlan(String huebCookie, String majorId);

    /**
     * 插入课程信息
     * @param course
     */
    void save(Course course);

    /**
     * 插入学生信息
     * @param student
     */
    void save(Student student);

    /**
     * 插入教学执行计划课程信息
     * @param teachingplancourseinfo
     */
    void save(Teachingplancourseinfo teachingplancourseinfo);

    /**
     * 插入教学执行计划信息
     * @param teachingplaninfo
     */
    void save(Teachingplaninfo teachingplaninfo);


}
