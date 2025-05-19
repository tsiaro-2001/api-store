package com.dhi.store.service.notification;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class EmailNotificationService implements INotificationService{

    @Override
    public void sendNotification(String message) {
        System.out.println("Email notification sent: " + message);
    }
}
