package com.example.usercrudfinal.dao;

import com.example.usercrudfinal.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * UserDao：实现用户CRUD，适配SQL Server语法
 * 注解@Repository：标记为数据访问层组件，Spring自动扫描并创建实例
 */
@Repository
public class UserDao {

    // 注入JdbcTemplate（Spring Boot自动配置，直接用）
    @Autowired
    private JdbcTemplate jdbcTemplate;

    // 1. 实现insert方法（新增教师用户）
    public int insert(User user) {
        // SQL Server插入语法：表名加[]（避免关键字冲突），字段匹配你的表
        String sql = "INSERT INTO [user](username, password, nickname, role) VALUES (?, ?, ?, ?)";
        // jdbcTemplate.update：执行增删改，返回受影响行数
        return jdbcTemplate.update(
                sql,
                user.getUsername(),   // 第一个?：用户名
                user.getPassword(),   // 第二个?：密码
                user.getNickname(),   // 第三个?：昵称
                user.getRole() == null ? "teacher" : user.getRole() // 第四个?：角色，默认teacher
        );
    }

    // 2. 实现findById方法（根据ID查询）
    public User findById(Integer id) {
        String sql = "SELECT * FROM [user] WHERE id = ?";
        // queryForObject：查询单条数据，BeanPropertyRowMapper自动映射到User对象
        try {
            return jdbcTemplate.queryForObject(
                    sql,
                    new BeanPropertyRowMapper<>(User.class), // 结果集转User对象
                    id // 查询参数：用户ID
            );
        } catch (Exception e) {
            // 查不到数据时返回null，避免报错
            return null;
        }
    }

    // 3. 实现findByUsername方法（根据用户名查询，用于登录验证）
    public User findByUsername(String username) {
        String sql = "SELECT * FROM [user] WHERE username = ?";
        // query：查询多条数据，返回List
        List<User> userList = jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(User.class),
                username // 查询参数：用户名
        );
        // 用户名唯一，有数据返回第一个，无数据返回null
        return userList.isEmpty() ? null : userList.get(0);
    }

    // 4. 实现findAllTeachers方法（查询所有教师）
    public List<User> findAllTeachers() {
        String sql = "SELECT * FROM [user] WHERE role = 'teacher' ORDER BY id ASC";
        // 查询所有role=teacher的用户，返回List<User>
        return jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(User.class)
        );
    }

    // 5. 实现update方法（更新用户）
    public int update(User user) {
        String sql = "UPDATE [user] SET username=?, password=?, nickname=?, role=? WHERE id=?";
        return jdbcTemplate.update(
                sql,
                user.getUsername(),  // 新用户名
                user.getPassword(),  // 新密码
                user.getNickname(),  // 新昵称
                user.getRole(),      // 新角色
                user.getId()         // 要更新的用户ID（WHERE条件）
        );
    }

    // 6. 实现deleteById方法（根据ID删除用户）
    public int deleteById(Integer id) {
        String sql = "DELETE FROM [user] WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}