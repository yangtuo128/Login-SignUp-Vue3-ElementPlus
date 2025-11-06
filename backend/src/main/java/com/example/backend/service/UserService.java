package com.example.backend.service;

import com.example.backend.entity.User;

public interface UserService {
    // 注册用户
    boolean register(User user);
    
    // 登录
    User login(String username, String password);
    
    // 根据ID获取用户信息
    User getUserById(Integer id);
    
    // 更新用户信息
    boolean updateUser(User user);
    
    // 删除用户
    boolean deleteUser(Integer id);
}