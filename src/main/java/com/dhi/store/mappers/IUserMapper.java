package com.dhi.store.mappers;


import com.dhi.store.model.dtos.user.UserDto;
import com.dhi.store.model.entity.User;

//@Mapper(componentModel = "spring")
public interface IUserMapper {
    public UserDto toDto(User user);
    public User toDao(UserDto userDto);
}