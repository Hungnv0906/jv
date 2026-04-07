package com.mycompany.smart_home.service.impl;

import com.mycompany.smart_home.dao.AlertLogDAO;
import com.mycompany.smart_home.dao.impl.AlertLogDAOImpl;
import com.mycompany.smart_home.models.AlertLog;
import com.mycompany.smart_home.service.AlertLogService;

import java.util.List;

public class AlertLogServiceImpl implements AlertLogService{
    private AlertLogDAO alertLogDAO = new AlertLogDAOImpl();

    @Override
    public List<AlertLog> getRecentAlerts(int limit){
        return alertLogDAO.getRecentAlerts(limit);
    }

    @Override
    public boolean createAlert(int deviceId, String alertType, String message){
        AlertLog alert = new AlertLog();
        
        alert.setDeviceId(deviceId);
        alert.setAlertType(alertType);
        alert.setAlertMessage(message);

        return alertLogDAO.addAlertLog(alert);
    }

    @Override
    public boolean markAsRead(int alertId){
        return alertLogDAO.markAsRead(alertId);
    }
}