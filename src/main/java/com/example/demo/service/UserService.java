package com.example.demo.service;

import com.example.demo.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    // 保存用户
    User saveUser(User user);
    
    // 根据id查询用户
    Optional<User> getUserById(Long id);
    
    // 查询所有用户
    List<User> getAllUsers();
    
    // 更新用户
    User updateUser(User user);
    
    // 删除用户
    void deleteUser(Long id);
}
