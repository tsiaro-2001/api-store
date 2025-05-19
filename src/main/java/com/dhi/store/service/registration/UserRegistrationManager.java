package com.dhi.store.service.registration;


import com.dhi.store.service.notification.NotificationManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserRegistrationManager {

    @Autowired
    NotificationManager notificationManager;

    @Autowired
    UserRegistrationService userRegistrationService;


    public void registerUser(String name, String email, String password) {
        userRegistrationService.registerUser(name, email, password);
        notificationManager.sendNotification("User registered with name: " + name + ", email: " + email);
    }
}
