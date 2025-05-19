package com.dhi.store.service.registration;


import org.springframework.stereotype.Service;

@Service
public class UserRegistrationService implements IUserRegistrationService{

    @Override
    public void registerUser(String name, String email, String password) {
        System.out.println("Insert user in data base");
        System.out.println("User registered with name: " + name + ", email: " + email);
    }
}
