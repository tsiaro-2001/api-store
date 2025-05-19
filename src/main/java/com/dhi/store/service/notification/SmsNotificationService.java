package com.dhi.store.service.notification;

import org.springframework.stereotype.Service;

@Service
public class SmsNotificationService implements INotificationService{

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS notification sent");
    }

}
