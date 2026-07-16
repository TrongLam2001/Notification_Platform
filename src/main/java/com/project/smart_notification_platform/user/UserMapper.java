package com.project.smart_notification_platform.user;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserEntity dtoToEntity(UserDTO userDTO);

    UserDTO entityToDto(UserEntity userEntity);
}
