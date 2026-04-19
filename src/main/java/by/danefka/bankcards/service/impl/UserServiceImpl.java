package by.danefka.bankcards.service.impl;


import by.danefka.bankcards.dto.user.CreateUserRequest;
import by.danefka.bankcards.dto.user.UpdateUserRequest;
import by.danefka.bankcards.dto.user.UserResponse;
import by.danefka.bankcards.entity.User;
import by.danefka.bankcards.exception.exceptions.EntityNotFoundException;
import by.danefka.bankcards.exception.exceptions.UserAlreadyExistsException;
import by.danefka.bankcards.mapper.UserMapper;
import by.danefka.bankcards.repository.UserRepository;
import by.danefka.bankcards.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new UserAlreadyExistsException(
                    "User with username '%s' already exists".formatted(request.getUsername())
            );
        }

        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setCreatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    @Override
    public UserResponse update(UpdateUserRequest request, UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "User with id %s not found".formatted(id)
                ));

        userMapper.updateUserFromDto(request, user);

        User updatedUser = userRepository.save(user);
        return userMapper.toResponse(updatedUser);
    }

    @Override
    public UserResponse getById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "User with id %s not found".formatted(id)
                ));
        return userMapper.toResponse(user);
    }

    @Override
    public Page<UserResponse> getAll(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(userMapper::toResponse);
    }

    @Override
    public void delete(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "User with id %s not found".formatted(id)
                ));
        userRepository.delete(user);
    }
}
