package com.dhi.store.mappers;


import com.dhi.store.dtos.user.UserDto;
import com.dhi.store.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    //@Mapping(target = "name", source = "name")
    //@Mapping(target = "mail", source = "mail")
    //@Mapping(target = "fileLength", source = "fileLength")
    UserDto toDto(User user);
   // User toDao(UserDto userDto);
}
