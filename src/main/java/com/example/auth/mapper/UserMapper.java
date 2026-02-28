package com.example.auth.mapper;

import com.example.auth.dto.request.RegisterRequestDto;
import com.example.auth.dto.request.UserUpdateRequestDto;
import com.example.auth.dto.response.UserResponseDto;
import com.example.auth.model.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    @Mapping(target = "password", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    User toEntity(RegisterRequestDto dto);

    UserResponseDto toDto(User user);

    List<UserResponseDto> toDtos(List<User> users);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toEntityFromDto(UserUpdateRequestDto dto ,@MappingTarget User user);
}
