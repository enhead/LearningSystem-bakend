package com.ruanxie.mapper;


import com.ruanxie.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    /**
     * 通过账号、密码和角色id查询用户
     * @param selectUser
     * @return
     */
    @Select("select * from user where accountId=#{accountId} and password=#{password} and role=#{role}")
    User get(User selectUser);
}
