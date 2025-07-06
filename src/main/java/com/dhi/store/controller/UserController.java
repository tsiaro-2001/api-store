package com.dhi.store.controller;

import com.dhi.store.model.dtos.user.UserDto;
import com.dhi.store.model.dtos.user.UserRequest;
import com.dhi.store.model.ApiResponse;
import com.dhi.store.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

        ApiResponse apiResponse = ApiResponse.builder()
                .code(200)
                .message("User created successfully")
                .build();
        //apiResponse.setCode(200);
        //apiResponse.setMessage("User created successfully");
        return users;
    }

    @PostMapping("/users")
    public ResponseEntity createUser(@Valid @RequestBody UserRequest userRequest) {
       return userService.createUser(userRequest);
    }

}
