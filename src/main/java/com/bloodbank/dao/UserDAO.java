package com.bloodbank.dao;
import com.bloodbank.model.User; import com.bloodbank.util.DBConnection; import org.mindrot.jbcrypt.BCrypt;
import java.sql.*;
public class UserDAO {
    public User findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username); ResultSet rs = ps.executeQuery();
            if (rs.next()) { User u = new User(); u.setId(rs.getInt("id")); u.setUsername(rs.getString("username"));
                u.setPasswordHash(rs.getString("password_hash")); u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email")); u.setRole(rs.getString("role")); return u; }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
    public void save(User user) {
        String sql = "INSERT INTO users (username, password_hash, full_name, email, role) VALUES (?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, user.getUsername()); ps.setString(2, user.getPasswordHash());
            ps.setString(3, user.getFullName()); ps.setString(4, user.getEmail()); ps.setString(5, user.getRole());
            ps.executeUpdate(); ResultSet rs = ps.getGeneratedKeys(); if (rs.next()) user.setId(rs.getInt(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
