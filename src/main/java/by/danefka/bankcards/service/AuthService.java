package by.danefka.bankcards.service;

import by.danefka.bankcards.dto.auth.*;

public interface AuthService {
    LoginResponse login(LoginRequest request);
    RegisterResponse register(RegisterRequest request);
    LoginResponse refresh(RefreshRequest request);

}
