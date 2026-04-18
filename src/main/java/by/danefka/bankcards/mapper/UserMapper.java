package by.danefka.bankcards.mapper;

import by.danefka.bankcards.dto.auth.RegisterRequest;
import by.danefka.bankcards.dto.auth.RegisterResponse;
import by.danefka.bankcards.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    User toEntity(RegisterRequest request);

    RegisterResponse toResponse(User user);
}
