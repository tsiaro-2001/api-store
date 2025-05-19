package com.dhi.store.service;


import com.dhi.store.dtos.UserDto;
import com.dhi.store.entities.User;
import com.dhi.store.mappers.UserMapper;
import com.dhi.store.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Sort;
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

        List<User> users = (List<User>) userRepository.findAll(Sort.by(sort));
        return users
                .stream()
                .map(userMapper::toDto)
                .toList();
    }

    // map(user -> userMapper.toDto(user))

    @Transactional
    public void createUser(User user){
        userRepository.save(user);
    }


}
