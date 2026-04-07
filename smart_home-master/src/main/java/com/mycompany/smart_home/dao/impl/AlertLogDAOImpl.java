package com.mycompany.smart_home.dao.impl;

import com.mycompany.smart_home.dao.AlertLogDAO;
import com.mycompany.smart_home.models.AlertLog;
import com.mycompany.smart_home.utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlertLogDAOImpl implements AlertLogDAO {

    @Override
    public boolean addAlertLog(AlertLog log) {
        Connection conn = null;
        PreparedStatement ps = null;
        boolean result = false;

        try {
            conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO alert_logs (device_id, alert_type, alert_message, alert_time) VALUES (?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);

            ps.setInt(1, log.getDeviceId());
            ps.setString(2, log.getAlertType());
            ps.setString(3, log.getAlertMessage());
            ps.setTimestamp(4, log.getAlertTime());

            int row = ps.executeUpdate();
            if (row > 0) {
                result = true;
                System.out.println("Ghi nhật ký cảnh báo thành công!");
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi addAlertLog: " + e.getMessage());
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
    public List<AlertLog> getRecentAlerts(int limit) {
        List<AlertLog> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM alert_logs ORDER BY alert_time DESC LIMIT ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, limit);

            rs = ps.executeQuery();
            while (rs.next()) {
                AlertLog alert = new AlertLog();
                alert.setAlertId(rs.getInt("alert_id"));
                alert.setDeviceId(rs.getInt("device_id"));
                alert.setAlertType(rs.getString("alert_type"));
                alert.setAlertMessage(rs.getString("alert_message"));
                alert.setAlertTime(rs.getTimestamp("alert_time"));

                list.add(alert);
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi lấy nhật ký cảnh báo: " + e.getMessage());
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
    public boolean markAsRead(int alertId) {
        Connection conn = null;
        PreparedStatement ps = null;
        boolean result = false;

        try {
            conn = DatabaseConnection.getConnection();
            String sql = "UPDATE alert_logs SET status = 'READ' WHERE alert_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, alertId);

            int row = ps.executeUpdate();
            if (row > 0) {
                result = true;
                System.out.println("Đã đánh dấu cảnh báo là đã đọc.");
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi đánh dấu cảnh báo: " + e.getMessage());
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
}
