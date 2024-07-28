package com.ruanxie.vo.student;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentHuebImportVO {
    private String studentId;
    private String password;
    private String captcha;

}
