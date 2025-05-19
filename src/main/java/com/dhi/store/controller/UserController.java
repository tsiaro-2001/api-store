package com.dhi.store.controller;

import com.dhi.store.dtos.UserDto;
import com.dhi.store.model.ApiResponse;
import com.dhi.store.model.UserRequest;
import com.dhi.store.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.dhi.store.entities.User;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<UserDto> getAllUser(@RequestParam(name = "sort", defaultValue = "name") String sort) {

        List<UserDto> users = userService.getUser(sort);

        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setCode(200);
        apiResponse.setMessage("User created successfully");
        return users;
    }

    @PostMapping("/users")
    public ApiResponse createUser(String name, String mail, Double fileLength, String password) {
        User user = new User();
        user.setName(name);
        user.setMail(mail);
        user.setPassword(password);
        user.setFileLength(fileLength);
        userService.createUser(user);


        System.out.println("User created: " + name + ", Email: " + mail + ", File Length: " + fileLength);

        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setCode(200);
        apiResponse.setMessage("User created successfully");
        return apiResponse;
    }

    @PostMapping("test/users")
    public ResponseEntity createUserTest(UserRequest userReq) {
        User user = new User();
        user.setName(userReq.getName());
        user.setMail(userReq.getMail());
        user.setPassword(userReq.getPassword());
        user.setFileLength(userReq.getFileLength());
        userService.createUser(user);

        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setCode(200);
        apiResponse.setMessage("User created successfully");
        return ResponseEntity.ok(apiResponse);
    }
}
