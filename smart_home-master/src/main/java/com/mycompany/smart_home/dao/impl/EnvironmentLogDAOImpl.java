package com.mycompany.smart_home.dao.impl;

import com.mycompany.smart_home.dao.EnvironmentLogDAO;
import com.mycompany.smart_home.models.EnvironmentLog;
import com.mycompany.smart_home.utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EnvironmentLogDAOImpl implements EnvironmentLogDAO {

    @Override
    public boolean addLog(EnvironmentLog log) {
        Connection conn = null;
        PreparedStatement ps = null;
        boolean result = false;
        
        try {
            // Lay ket noi tu DatabaseConnection
            conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO environment_logs (temperature, humidity, recorded_at) VALUES (?, ?, ?)";
            ps = conn.prepareStatement(sql);
            
            // Truyen tham so cho cau lenh SQL
            ps.setFloat(1, log.getTemperature());
            ps.setFloat(2, log.getHumidity());
            ps.setTimestamp(3, log.getRecordedAt());
            
            int rows = ps.executeUpdate();
            if (rows > 0) {
                result = true;
                System.out.println("Them log thanh cong!");
            }
        } catch (SQLException e) {
            System.out.println("Loi khi them log: " + e.getMessage());
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return result;
    }

    @Override
    public List<EnvironmentLog> getLatestLogs(int limit) {
        List<EnvironmentLog> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM environment_logs ORDER BY recorded_at DESC LIMIT ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, limit);
            
            rs = ps.executeQuery();
            while (rs.next()) {
                EnvironmentLog log = new EnvironmentLog();
                log.setLogId(rs.getInt("log_id"));
                log.setTemperature(rs.getFloat("temperature"));
                log.setHumidity(rs.getFloat("humidity"));
                log.setRecordedAt(rs.getTimestamp("recorded_at"));
                
                list.add(log);
            }
        } catch (SQLException e) {
            System.out.println("Loi khi lay danh sach log: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return list;
    }

    @Override
    public boolean deleteOldLogs(int daysLimit) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "DELETE FROM environment_logs WHERE recorded_at < (NOW() - INTERVAL ? DAY)";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, daysLimit);
            
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Loi khi xoa log: " + e.getMessage());
            return false;
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}