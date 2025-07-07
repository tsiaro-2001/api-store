package com.dhi.store.mappers;

import com.dhi.store.model.dtos.user.UserDto;
import com.dhi.store.model.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper implements IUserMapper {

    @Override
    public UserDto toDto(User user) {
        if (user == null) {
            return null;
        }
        UserDto userDto = new UserDto();
        userDto.setName(user.getName());
        userDto.setMail(user.getMail());
        userDto.setFileLength(user.getFileLength());
        return userDto;
    }

    @Override
    public User toDao(UserDto userDto) {
        if (userDto == null) {
            return null;
        }
        User user = new User();
        user.setName(userDto.getName());
        user.setMail(userDto.getMail());
        user.setFileLength(userDto.getFileLength());
        return user;
    }
}
