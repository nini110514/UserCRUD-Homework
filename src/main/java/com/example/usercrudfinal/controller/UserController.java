package com.example.usercrudfinal.controller;

import com.example.usercrudfinal.entity.User;
import com.example.usercrudfinal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户控制器：提供REST接口，供Postman测试
 * 注解@RestController：= @Controller + @ResponseBody，返回JSON数据
 * @RequestMapping("/api/user")：接口统一前缀
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    // 注入UserService
    @Autowired
    private UserService userService;

    // 1. 新增用户接口（POST请求）
    // 接口地址：http://localhost:8080/api/user/add
    @PostMapping("/add")
    public Map<String, Object> addUser(@RequestBody User user) {
        Map<String, Object> result = new HashMap<>(); // 返回结果封装成JSON
        try {
            int count = userService.addUser(user);
            result.put("code", 200); // 成功码
            result.put("msg", "新增用户成功");
            result.put("affectedRows", count); // 受影响行数
        } catch (Exception e) {
            result.put("code", 500); // 失败码
            result.put("msg", "新增用户失败：" + e.getMessage());
        }
        return result;
    }

    // 2. 根据ID查询用户接口（GET请求）
    // 接口地址：http://localhost:8080/api/user/1（1是用户ID）
    @GetMapping("/{id}")
    public Map<String, Object> getUserById(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        try {
            User user = userService.getUserById(id);
            result.put("code", 200);
            result.put("msg", "查询成功");
            result.put("data", user); // 返回查询到的用户数据
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "查询失败：" + e.getMessage());
        }
        return result;
    }

    // 3. 登录验证接口（POST请求）
    // 接口地址：http://localhost:8080/api/user/login
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User user) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 根据用户名查询用户
            User dbUser = userService.getUserByUsername(user.getUsername());
            if (dbUser == null) {
                result.put("code", 400);
                result.put("msg", "用户名不存在");
                return result;
            }
            // 验证密码（实际项目要加密，这里先简单对比）
            if (!dbUser.getPassword().equals(user.getPassword())) {
                result.put("code", 400);
                result.put("msg", "密码错误");
                return result;
            }
            result.put("code", 200);
            result.put("msg", "登录成功");
            result.put("userInfo", dbUser);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "登录失败：" + e.getMessage());
        }
        return result;
    }

    // 4. 查询所有教师接口（GET请求）
    // 接口地址：http://localhost:8080/api/user/teachers
    @GetMapping("/teachers")
    public Map<String, Object> getAllTeachers() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<User> teacherList = userService.getAllTeachers();
            result.put("code", 200);
            result.put("msg", "查询成功");
            result.put("teacherCount", teacherList.size()); // 教师数量
            result.put("data", teacherList); // 教师列表
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "查询失败：" + e.getMessage());
        }
        return result;
    }

    // 5. 更新用户接口（PUT请求）
    // 接口地址：http://localhost:8080/api/user/update
    @PutMapping("/update")
    public Map<String, Object> updateUser(@RequestBody User user) {
        Map<String, Object> result = new HashMap<>();
        try {
            int count = userService.updateUser(user);
            result.put("code", 200);
            result.put("msg", "更新用户成功");
            result.put("affectedRows", count);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "更新失败：" + e.getMessage());
        }
        return result;
    }

    // 6. 删除用户接口（DELETE请求）
    // 接口地址：http://localhost:8080/api/user/1（1是用户ID）
    @DeleteMapping("/{id}")
    public Map<String, Object> deleteUser(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        try {
            int count = userService.deleteUser(id);
            result.put("code", 200);
            result.put("msg", "删除用户成功");
            result.put("affectedRows", count);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "删除失败：" + e.getMessage());
        }
        return result;
    }
}