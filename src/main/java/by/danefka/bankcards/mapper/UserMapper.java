package by.danefka.bankcards.mapper;



import by.danefka.bankcards.dto.user.CreateUserRequest;
import by.danefka.bankcards.dto.user.UpdateUserRequest;
import by.danefka.bankcards.dto.user.UserResponse;
import by.danefka.bankcards.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    User toEntity(CreateUserRequest request);

    UserResponse toResponse(User user);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "username", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateUserFromDto(UpdateUserRequest request,@MappingTarget User user);
}