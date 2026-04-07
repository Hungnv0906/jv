package com.mycompany.smart_home.service;

import com.mycompany.smart_home.models.AlertLog;
import java.util.List;

public interface AlertLogService {
    List<AlertLog> getRecentAlerts(int limit);
    boolean createAlert(int deviceId, String alertType, String message);
    boolean markAsRead(int alertId);
}