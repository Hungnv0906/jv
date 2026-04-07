package com.mycompany.smart_home.dao;

import com.mycompany.smart_home.models.AlertLog;
import java.util.List;

public interface AlertLogDAO {
    boolean addAlertLog(AlertLog log);
    List<AlertLog> getRecentAlerts(int limit);
    boolean markAsRead(int alertId);
}