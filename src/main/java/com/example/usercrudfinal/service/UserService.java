package com.example.usercrudfinal.service;

import com.example.usercrudfinal.entity.User;

import java.util.List;

/**
 * 用户业务层接口：定义业务方法，和Dao的CRUD对应
 */
public interface UserService {
    // 新增用户
    int addUser(User user);

    // 根据ID查询用户
    User getUserById(Integer id);

    // 根据用户名查询用户（登录）
    User getUserByUsername(String username);

    // 查询所有教师
    List<User> getAllTeachers();

    // 更新用户
    int updateUser(User user);

    // 删除用户
    int deleteUser(Integer id);
}