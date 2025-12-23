package ru.klimov.highloadmicroservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import ru.klimov.highloadmicroservice.dto.UserRequestDto;
import ru.klimov.highloadmicroservice.dto.UserResponseDto;
import ru.klimov.highloadmicroservice.entity.User;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {

    User toUser(UserRequestDto userRequestDto);

    User toUser(@MappingTarget User user, UserRequestDto userRequestDto);

    UserResponseDto toUserResponseDto(User user);
}
