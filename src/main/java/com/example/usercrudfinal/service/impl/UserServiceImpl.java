package com.example.usercrudfinal.service.impl;

import com.example.usercrudfinal.dao.UserDao;
import com.example.usercrudfinal.entity.User;
import com.example.usercrudfinal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * UserService实现类：调用Dao层方法，处理业务逻辑
 * 注解@Service：标记为业务层组件，Spring自动扫描
 */
@Service
public class UserServiceImpl implements UserService {

    // 注入UserDao（Spring自动装配）
    @Autowired
    private UserDao userDao;

    // 新增用户：直接调用Dao的insert方法
    @Override
    public int addUser(User user) {
        return userDao.insert(user);
    }

    // 根据ID查询：调用Dao的findById方法
    @Override
    public User getUserById(Integer id) {
        return userDao.findById(id);
    }

    // 根据用户名查询：调用Dao的findByUsername方法
    @Override
    public User getUserByUsername(String username) {
        return userDao.findByUsername(username);
    }

    // 查询所有教师：调用Dao的findAllTeachers方法
    @Override
    public List<User> getAllTeachers() {
        return userDao.findAllTeachers();
    }

    // 更新用户：调用Dao的update方法
    @Override
    public int updateUser(User user) {
        return userDao.update(user);
    }

    // 删除用户：调用Dao的deleteById方法
    @Override
    public int deleteUser(Integer id) {
        return userDao.deleteById(id);
    }
}