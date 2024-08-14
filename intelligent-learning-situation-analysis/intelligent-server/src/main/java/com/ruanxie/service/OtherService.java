package com.ruanxie.service;

import com.ruanxie.entity.Student;
import com.ruanxie.vo.user.UserLoginVO;

public interface OtherService {
    /**
     * 检验token
     * @param token
     * @return
     */
    UserLoginVO getUserByToken(String token);
}
