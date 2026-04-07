package com.mycompany.smart_home.dao.impl;

import com.mycompany.smart_home.dao.AccessLogDAO;
import com.mycompany.smart_home.models.AccessLog;
import com.mycompany.smart_home.utils.DatabaseConnection;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AccessLogDAOImpl implements AccessLogDAO{
    
    @Override
    public boolean addAccessLog(AccessLog log){
        String sql = "INSERT INTO access_log (rfid_tag, user_id, access_status) VALUES (?, ?, ?)";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, log.getRfidTag());
            pstmt.setInt(2, log.getUserId());
            pstmt.setString(3, log.getAccessStatus());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm lịch sử ra vào: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<AccessLog> getAllAccessLogs(){
        List<AccessLog> accessLogList = new ArrayList<>();
        String sql = "SELECT * FROM access_log";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()){
            
            while(rs.next()){
                AccessLog accessLog = new AccessLog();

                accessLog.setAccessId(rs.getInt("access_id"));
                accessLog.setRfidTag(rs.getString("rfid_tag"));
                accessLog.setUserId(rs.getInt("user_id"));
                accessLog.setAccessStatus(rs.getString("access_status"));
                accessLog.setAccessedAt(rs.getTimestamp("accessed_at"));

                accessLogList.add(accessLog);
            }
        }catch(SQLException e){
            System.err.println("Lỗi khi lấy lịch sử đăng nhập: " + e.getMessage());
        }
        return accessLogList;
    }

    @Override
    public List<AccessLog> getLogsByUser(int userId){
        List<AccessLog> accessLogList = new ArrayList<>();
        String sql = "SELECT * FROM access_log WHERE user_id = ?";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setInt(1, userId);

            try(ResultSet rs = pstmt.executeQuery()){

                while(rs.next()){
                    AccessLog accessLog = new AccessLog();

                    accessLog.setAccessId(rs.getInt("access_id"));
                    accessLog.setRfidTag(rs.getString("rfid_tag"));
                    accessLog.setUserId(rs.getInt("user_id"));
                    accessLog.setAccessStatus(rs.getString("access_status"));
                    accessLog.setAccessedAt(rs.getTimestamp("accessed_at"));

                    accessLogList.add(accessLog);
                }
            }  
        }catch(SQLException e){
            System.err.println("Lỗi khi lấy lịch sử ra vào của người dùng: " + e.getMessage());
        }
        return accessLogList;
    }
}
