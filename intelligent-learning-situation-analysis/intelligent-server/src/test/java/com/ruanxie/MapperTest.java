package com.ruanxie;

import com.ruanxie.mapper.StudentMapper;
import com.ruanxie.vo.student.StudentCourseGradeVO;
import com.ruanxie.vo.student.StudentGetCourseScheduleOfStudentVO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class MapperTest {
    @Autowired
    StudentMapper studentMapper;
    @Test
    public void test_getCourseGradeOfStudent(){
        List<StudentCourseGradeVO> courseGradeOfStudentList = studentMapper.getCourseGradeOfStudent("202222450342", "2023", "1", null);
        System.out.println(courseGradeOfStudentList);
        System.out.println("测试git");
    }
}
