package com.ruanxie.service;

import com.ruanxie.dto.user.UserLoginDTO;
import com.ruanxie.entity.User;

public interface UserService {
    /**
     * 用户登录
     * @param userLoginDTO
     * @return
     */
    User login(UserLoginDTO userLoginDTO);
}
