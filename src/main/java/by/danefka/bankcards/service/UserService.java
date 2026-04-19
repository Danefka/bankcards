package by.danefka.bankcards.service;

import by.danefka.bankcards.dto.user.CreateUserRequest;
import by.danefka.bankcards.dto.user.UpdateUserRequest;
import by.danefka.bankcards.dto.user.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface UserService {
    UserResponse createUser(CreateUserRequest request);
    UserResponse update(UpdateUserRequest request, UUID id);
    UserResponse getById(UUID id);
    Page<UserResponse> getAll(Pageable pageable);
    void delete(UUID id);
}
