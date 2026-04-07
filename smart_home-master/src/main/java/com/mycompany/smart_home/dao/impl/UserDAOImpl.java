package com.mycompany.smart_home.dao.impl;

import com.mycompany.smart_home.dao.UserDAO;
import com.mycompany.smart_home.models.User;
import com.mycompany.smart_home.utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAOImpl implements UserDAO {
    @Override
    public User findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setUserId(rs.getInt("user_id"));
                    user.setUsername(rs.getString("username"));
                    user.setPasswordHash(rs.getString("password_hash"));
                    user.setRfidTag(rs.getString("rfid_tag"));
                    user.setFullName(rs.getString("full_name"));
                    user.setUserRole(rs.getString("user_role"));
                    
                    return user;
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm user: " + e.getMessage());
        }
        return new User();
    }

    @Override
    public User findByRfidTag(String rfidTag){
        String sql = "SELECT * FROM users WHERE rfid_tag = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, rfidTag);
            try(ResultSet rs = pstmt.executeQuery()){
                User user = new User();
                if(rs.next()){
                    user.setUsername(rs.getString("username"));
                    user.setFullName(rs.getString("full_name"));
                    user.setUserRole(rs.getString("user_role"));

                    return user;
                }
            }

        }catch(SQLException e){
            System.err.println("Lỗi khi tìm người dùng bằng rfid tag: " + e.getMessage());
        }
        return new User();
    }

    @Override
    public List<User> getAllUsers(){
        List<User> userList = new ArrayList<>();
        String sql = "SELECT user_id, username, rfid_tag, full_name, user_role FROM users";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()){

            while(rs.next()){
                User user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setRfidTag(rs.getString("rfid_tag"));
                user.setFullName(rs.getString("full_name"));
                user.setUserRole(rs.getString("user_role"));

                userList.add(user);
            }

        }catch(SQLException e){
            System.err.println("Lỗi khi lấy toàn bộ người dùng: " + e.getMessage());
        }
        return userList;
    }

    @Override
    public boolean addUser(User user){
        String sql = "INSERT INTO users (username, password_hash, rfid_tag, full_name, user_role) VALUES(?, ?, ?, ?, ?)";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPasswordHash());
            pstmt.setString(3, user.getRfidTag());
            pstmt.setString(4, user.getFullName());
            pstmt.setString(5, user.getUserRole());

            return pstmt.executeUpdate() > 0;
        }catch(SQLException e){
            System.err.println("Lỗi khi thêm người dùng: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateUser(User user){
        String sql = "UPDATE users SET username = ?, password_hash = ?, full_name = ?, user_role = ?, rfid_tag = ? WHERE user_id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPasswordHash());
            pstmt.setString(3, user.getFullName());
            pstmt.setString(4, user.getUserRole());
            pstmt.setString(5, user.getRfidTag());
            pstmt.setInt(6, user.getUserId());

            return pstmt.executeUpdate() > 0;

        } catch(SQLException e){
            System.err.println("Lỗi khi cập nhật người dùng: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteUser(int userId){
        String sql = "DELETE FROM users WHERE user_id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setInt(1, userId);

            return pstmt.executeUpdate() > 0;
        }catch(SQLException e){
            System.err.println("Lỗi khi xóa người dùng: " + e.getMessage());
            return false;
        }
    }
}
