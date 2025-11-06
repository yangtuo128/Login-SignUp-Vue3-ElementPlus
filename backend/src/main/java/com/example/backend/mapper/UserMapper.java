package com.example.backend.mapper;

import com.example.backend.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    // 注册用户
    int insertUser(User user);
    
    // 根据手机号查询用户
    User selectUserByPhone(String phone);
    
    // 根据用户名查询用户
    User selectUserByName(String name);
    
    // 根据ID查询用户
    User selectUserById(Integer id);
    
    // 更新用户信息
    int updateUser(User user);
    
    // 删除用户
    int deleteUser(Integer id);
}