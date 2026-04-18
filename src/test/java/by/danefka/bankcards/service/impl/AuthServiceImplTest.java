package by.danefka.bankcards.service.impl;

import by.danefka.bankcards.dto.auth.LoginResponse;
import by.danefka.bankcards.dto.auth.RefreshRequest;
import by.danefka.bankcards.dto.auth.RegisterRequest;
import by.danefka.bankcards.dto.auth.RegisterResponse;
import by.danefka.bankcards.entity.User;
import by.danefka.bankcards.mapper.UserMapper;
import by.danefka.bankcards.repository.UserRepository;
import by.danefka.bankcards.security.jwt.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private JwtService jwtService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthServiceImpl authService;

    @Test
    void register_shouldSaveNewUser() {
        RegisterRequest request = new RegisterRequest();
        request.setUsername("dan");
        request.setPassword("12345678");
        request.setName("Dan");
        request.setSurname("Efka");

        User user = new User();

        RegisterResponse response = RegisterResponse.builder()
                .username("dan")
                .name("Dan")
                .surname("Efka")
                .build();

        when(userRepository.existsByUsername("dan")).thenReturn(false);
        when(userMapper.toEntity(request)).thenReturn(user);
        when(passwordEncoder.encode("12345678")).thenReturn("hashed-password");
        when(userRepository.save(user)).thenReturn(user);
        when(userMapper.toResponse(user)).thenReturn(response);

        RegisterResponse actual = authService.register(request);

        assertNotNull(actual);
        assertEquals(response, actual);
        assertEquals("hashed-password", user.getPasswordHash());

        verify(userRepository).existsByUsername("dan");
        verify(userMapper).toEntity(request);
        verify(passwordEncoder).encode("12345678");
        verify(userRepository).save(user);
        verify(userMapper).toResponse(user);
    }

    @Test
    void register_shouldThrowWhenUserExists() {
        RegisterRequest request = new RegisterRequest();
        request.setUsername("dan");

        when(userRepository.existsByUsername("dan")).thenReturn(true);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> authService.register(request)
        );

        assertEquals("User already exists", exception.getMessage());
        verify(userRepository, never()).save(any());
        verify(userMapper, never()).toEntity(any());
    }

    @Test
    void refresh_shouldDelegateToJwtService() {
        RefreshRequest request = new RefreshRequest();
        request.setRefreshToken("refresh-token");

        LoginResponse response = LoginResponse.builder()
                .token("new-access")
                .refreshToken("refresh-token")
                .build();

        when(jwtService.refreshAuthToken("refresh-token")).thenReturn(response);

        LoginResponse actual = authService.refresh(request);

        assertNotNull(actual);
        assertEquals("new-access", actual.getToken());
        assertEquals("refresh-token", actual.getRefreshToken());

        verify(jwtService).refreshAuthToken("refresh-token");
    }
}