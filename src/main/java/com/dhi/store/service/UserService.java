package com.dhi.store.service;


import com.dhi.store.model.dtos.user.UserDto;
import com.dhi.store.model.dtos.user.UserRequest;
import com.dhi.store.model.entity.User;
import com.dhi.store.mappers.UserMapper;
import com.dhi.store.model.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class UserService {
    UserRepository userRepository;
    UserMapper userMapper;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDto> getUser(String sort){
        if (!Set.of("name", "mail").contains(sort))
            sort = "name";

        //List<User> users = (List<User>) userRepository.findAll(Sort.by(sort));


        List<User> users = (List<User>) userRepository.findAll();


        //return users;
        //Change UserEntity to DTO
        /*
        return users
                .stream()
                .map(user -> new UserDto(user.getName(), user.getMail(), user.getFileLength()))
                .toList();

         */

        return users
                .stream()
                .map(userMapper::toDto)
                .toList();

    }

    // map(user -> userMapper.toDto(user))

    @Transactional
    public ResponseEntity createUser(UserRequest request){
        if(request == null){
            return ResponseEntity.badRequest().body("Invalid user data");
        }

        User user = User.builder()
                .name(request.getName())
                .mail(request.getMail())
                .fileLength(request.getFileLength())
                .password(request.getPassword())
                .build();

        userRepository.save(user);

        return ResponseEntity.ok().build();
    }


}
