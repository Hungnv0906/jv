package com.mycompany.smart_home.dao.impl;

import com.mycompany.smart_home.dao.DeviceDAO;
import com.mycompany.smart_home.models.Device;
import com.mycompany.smart_home.utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DeviceDAOImpl implements DeviceDAO{

    @Override
    public List<Device> getAllDevices(){
        List<Device> deviceList = new ArrayList<>();
        String sql = "SELECT * FROM devices";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()){

            while(rs.next()){
                Device device = new Device();

                device.setDeviceId(rs.getInt("device_id"));
                device.setDeviceName(rs.getString("device_name"));
                device.setDeviceType(rs.getString("device_type"));
                device.setMacAddress(rs.getString("mac_address"));
                device.setMqttTopic(rs.getString("mqtt_topic"));
                device.setCurrentStatus(rs.getString("current_status"));
                device.setLastUpdated(rs.getTimestamp("last_updated"));

                deviceList.add(device);
            }
        }catch(SQLException e){
            System.err.println("Lỗi khi lấy danh sách thiết bị: " + e.getMessage());
        }
        return deviceList;
    }

    @Override
    public boolean updateDeviceStatus(int deviceId, String newStatus){
        String sql = "UPDATE devices SET current_status = ? WHERE device_id = ?";
        
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, newStatus);
            pstmt.setInt(2, deviceId);
            
            return pstmt.executeUpdate() > 0;
            
        }catch (SQLException e){
            System.err.println("Lỗi khi cập nhật trạng thái thiết bị: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean addDevice(Device device){
        String sql = "INSERT INTO devices (device_name, device_type, mac_address, mqtt_topic, current_status) VALUES (?, ?, ?, ?, ?)";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, device.getDeviceName());
            pstmt.setString(2, device.getDeviceType());
            pstmt.setString(3, device.getMacAddress());
            pstmt.setString(4, device.getMqttTopic());
            pstmt.setString(5, device.getCurrentStatus());
            
            return pstmt.executeUpdate() > 0;
        }catch (SQLException e){
            System.err.println("Lỗi khi thêm thiết bị mới: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteDevice(int deviceId){
        String sql = "DELETE FROM devices WHERE device_id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setInt(1, deviceId);
            
            return pstmt.executeUpdate() > 0;
            
        }catch(SQLException e){
            System.err.println("Lỗi khi xóa thiết bị: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateStatusByTopic(String topic, String newStatus){
        String sql = "UPDATE devices SET current_status = ? WHERE mqtt_topic = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, newStatus);
            pstmt.setString(2, topic);
            
            return pstmt.executeUpdate() > 0;
            
        }catch (SQLException e){
            System.err.println("Lỗi khi cập nhật trạng thái qua MQTT Topic: " + e.getMessage());
            return false;
        }
    }
}