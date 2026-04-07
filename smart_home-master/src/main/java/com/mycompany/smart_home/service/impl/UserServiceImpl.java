package com.mycompany.smart_home.service.impl;

import com.mycompany.smart_home.dao.UserDAO;
import com.mycompany.smart_home.dao.impl.UserDAOImpl;
import com.mycompany.smart_home.models.User;
import com.mycompany.smart_home.service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService{
    private UserDAO userDAO = new UserDAOImpl();

    @Override
    public User login(String username, String rawPassword){
        User user = userDAO.findByUsername(username);
        
        if (user != null && user.getPasswordHash() != null) {
            if (user.getPasswordHash().equals(rawPassword)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public User loginByRfid(String rfidTag) {
        return userDAO.findByRfidTag(rfidTag);
    }

    @Override
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    @Override
    public boolean registerUser(User user) {
        if (userDAO.findByUsername(user.getUsername()) != null) {
            System.err.println("Username đã được sử dụng!");
            return false;
        }
        
        if (user.getRfidTag() != null && !user.getRfidTag().isEmpty()) {
            if (userDAO.findByRfidTag(user.getRfidTag()) != null) {
                System.err.println("Thẻ RFID này đã được đăng ký cho người khác!");
                return false;
            }
        }
        return userDAO.addUser(user);
    }

    @Override
    public boolean updateUser(User user) {
        return userDAO.updateUser(user);
    }

    @Override
    public boolean deleteUser(int userId) {
        return userDAO.deleteUser(userId);
    }
}