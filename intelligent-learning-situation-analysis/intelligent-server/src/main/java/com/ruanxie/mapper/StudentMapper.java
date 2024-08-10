package com.ruanxie.mapper;

import com.ruanxie.entity.Course;
import com.ruanxie.entity.Student;
import com.ruanxie.entity.TeachingPlanCourseInfo;
import com.ruanxie.entity.TeachingPlanInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StudentMapper {


    /**
     * 插入课程信息
     * @param course
     */
    void saveCourse(Course course);

    /**
     * 插入学生信息
     * @param student
     */
    void saveStudent(Student student);

      /**
       * 插入教学执行计划课程信息
       * @param teachingPlanCourseInfo
       */
    void saveTeachingPlanCourseInfo(TeachingPlanCourseInfo teachingPlanCourseInfo);

    /**
     * 插入教学执行计划信息
     * @param teachingPlanInfo
     */
    void saveTeachingPlanInfo(TeachingPlanInfo teachingPlanInfo);


    /**
     * 插入课程的记录列表
     * @param courseList
     */
    void saveCourseList(List<Course> courseList);

    /**
     * 插入教学执行计划课程信息列表
     * @param teachingPlanCourseInfoList
     */
    void saveTeachingPlanCourseInfoList(List<TeachingPlanCourseInfo> teachingPlanCourseInfoList);
}
