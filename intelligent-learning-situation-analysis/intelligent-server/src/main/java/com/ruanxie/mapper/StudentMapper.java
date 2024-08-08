package com.ruanxie.mapper;

import com.ruanxie.entity.Course;
import com.ruanxie.entity.Student;
import com.ruanxie.entity.Teachingplancourseinfo;
import com.ruanxie.entity.Teachingplaninfo;
import org.apache.ibatis.annotations.Mapper;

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
     * @param teachingplancourseinfo
     */
    void saveTeachingplancourseinfo(Teachingplancourseinfo teachingplancourseinfo);

    /**
     * 插入教学执行计划信息
     * @param teachingplaninfo
     */
    void saveTeachingplaninfo(Teachingplaninfo teachingplaninfo);
}
