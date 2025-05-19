package com.dhi.store.service.notification;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationManager {

    INotificationService notificationService;

    public NotificationManager(INotificationService notificationService) {
        this.notificationService = notificationService;
    }


    public void sendNotification(String message) {
        notificationService.sendNotification(message);
    }

}
