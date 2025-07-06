package com.dhi.store.mappers;


import com.dhi.store.model.dtos.user.UserDto;
import com.dhi.store.model.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
//@Mapper(componentModel = "spring")
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
    //@Mapping(target = "name", source = "name")
    //@Mapping(target = "mail", source = "mail")
    //@Mapping(target = "fileLength", source = "fileLength")
    UserDto toDto(User user);
   // User toDao(UserDto userDto);
}

/*
@Mapper
public interface DistributionMapper {
    DistributionMapper INSTANCE = Mappers.getMapper(DistributionMapper.class);
    Distribution toEntity(DistributionDto dto);
    List<Distribution> toEntityList(List<DistributionDto> dtoList);
}

 */