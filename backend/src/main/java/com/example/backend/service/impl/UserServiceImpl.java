package com.example.backend.service.impl;

import com.example.backend.entity.User;
import com.example.backend.mapper.UserMapper;
import com.example.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Override
    public boolean register(User user) {
        // 检查手机号是否已存在
        User existingUser = userMapper.selectUserByPhone(user.getPhone());
        if (existingUser != null) {
            return false;
        }
        // 注册用户
        int result = userMapper.insertUser(user);
        return result > 0;
    }
    
    @Override
    public User login(String username, String password) {
        // 先尝试通过手机号登录
        User user = userMapper.selectUserByPhone(username);
        if (user == null) {
            // 再尝试通过用户名登录
            user = userMapper.selectUserByName(username);
        }
        // 检查密码是否正确
        if (user != null && user.getPassword().equals(password)) {
            // 登录成功，返回用户信息（不包含密码）
            user.setPassword(null);
            return user;
        }
        return null;
    }
    
    @Override
    public User getUserById(Integer id) {
        User user = userMapper.selectUserById(id);
        if (user != null) {
            user.setPassword(null); // 不返回密码
        }
        return user;
    }
    
    @Override
    public boolean updateUser(User user) {
        int result = userMapper.updateUser(user);
        return result > 0;
    }
    
    @Override
    public boolean deleteUser(Integer id) {
        int result = userMapper.deleteUser(id);
        return result > 0;
    }
}