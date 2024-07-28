package com.ruanxie.Info;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HuebAccountInfo {
    private String studentId;
    private String password;
    private String captcha;
}
