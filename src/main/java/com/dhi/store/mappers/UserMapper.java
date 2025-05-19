package com.dhi.store.mappers;


import com.dhi.store.dtos.UserDto;
import com.dhi.store.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
   // User toDao(UserDto userDto);
}
