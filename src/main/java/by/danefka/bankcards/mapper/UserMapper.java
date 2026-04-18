package by.danefka.bankcards.mapper;

import by.danefka.bankcards.dto.auth.RegisterRequest;
import by.danefka.bankcards.dto.auth.RegisterResponse;
import by.danefka.bankcards.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(RegisterRequest request);

    RegisterResponse toResponse(User user);
}
