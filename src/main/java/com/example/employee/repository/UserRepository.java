package com.example.employee.repository;

import com.example.employee.entities.user;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

//    public int save(user u) {
//        String sql = "INSERT INTO users (name, email, password, dob) VALUES (?, ?, ?, ?)";
//        return jdbcTemplate.update(sql, u.getName(), u.getEmail(), u.getPassword(), u.getDob());
//    }
//
//    public user findByEmailAndPassword(String email, String password) {
//        String sql = "SELECT id, name, email, password, dob FROM users WHERE email = ? AND password = ?";
//        List<user> list = jdbcTemplate.query(sql, (rs, rowNum) -> {
//            user u = new user();
//            u.setName(rs.getString("name"));
//            u.setEmail(rs.getString("email"));
//            u.setPassword(rs.getString("password"));
//            u.setDob(rs.getString("dob"));
//            return u;
//        }, email, password);
//        return list.isEmpty() ? null : list.get(0);
//    }

    public int updatePasswordByEmail(String email, String newPassword) {
        String sql = "UPDATE users SET password = ? WHERE email = ?";
        return jdbcTemplate.update(sql, newPassword, email);
    }
}
