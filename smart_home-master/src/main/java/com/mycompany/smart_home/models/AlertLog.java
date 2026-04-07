package com.mycompany.smart_home.models;

import java.sql.Timestamp;

public class AlertLog{
    private int alertId;
    private int deviceId;
    private String alertType;
    private String alertMessage;
    private Timestamp alertTime;

    public AlertLog(){}
    
    public AlertLog(int alertId, int deviceId, String alertType, String alertMessage, Timestamp alertTime){
        this.alertId = alertId;
        this.deviceId = deviceId;
        this.alertType = alertType;
        this.alertMessage = alertMessage;
        this.alertTime = alertTime;
    }

    public int getAlertId(){
        return alertId;
    }

    public void setAlertId(int alertId){
        this.alertId = alertId;
    }

    public int getDeviceId(){
        return deviceId;
    }

    public void setDeviceId(int deviceId){
        this.deviceId = deviceId;
    }

    public String getAlertType(){
        return alertType;
    }

    public void setAlertType(String alertType){
        this.alertType = alertType;
    }

    public String getAlertMessage(){
        return alertMessage;
    }

    public void setAlertMessage(String alertMessage){
        this.alertMessage = alertMessage;
    }

    public Timestamp getAlertTime(){
        return alertTime;
    }

    public void setAlertTime(Timestamp alertTime){
        this.alertTime = alertTime;
    }
}
