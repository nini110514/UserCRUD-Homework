package com.example.usercrudfinal.entity;

// 简单实体类，匹配SQL Server的[user]表字段
public class User {
    // 对应表的字段：id(自增主键)、username、password、nickname、role
    private Integer id;
    private String username;
    private String password;
    private String nickname; // 注意：你的表是nickname，不是name！
    private String role;

    // 无参构造（必须有，JdbcTemplate反射需要）
    public User() {}

    // 全参构造（可选，方便测试）
    public User(Integer id, String username, String password, String nickname, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.nickname = nickname;
        this.role = role;
    }

    // 所有字段的getter/setter（必须写，否则JdbcTemplate无法赋值）
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // 重写toString（方便打印查看数据）
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", nickname='" + nickname + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}