package dev.said.gcp.mapper;

import dev.said.gcp.dto.request.UserCreateRequestDto;
import dev.said.gcp.dto.response.UserResponseDto;
import dev.said.gcp.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "isActive", ignore = true)
    User toEntity(UserCreateRequestDto dto);

    @Mapping(target = "isActive", source = "active")
    UserResponseDto toDto(User entity);
}
