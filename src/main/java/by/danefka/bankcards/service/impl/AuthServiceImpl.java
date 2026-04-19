package by.danefka.bankcards.service.impl;

import by.danefka.bankcards.dto.auth.LoginRequest;
import by.danefka.bankcards.dto.auth.LoginResponse;
import by.danefka.bankcards.dto.auth.RefreshRequest;
import by.danefka.bankcards.exception.exceptions.InvalidCredentialsException;
import by.danefka.bankcards.security.jwt.JwtService;
import by.danefka.bankcards.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    @Override
    public LoginResponse login(LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );

        } catch (Exception e) {
            throw new InvalidCredentialsException("Invalid username or password");
        }

        return jwtService.generateAuthToken(request.getUsername());
    }

    @Override
    public LoginResponse refresh(RefreshRequest request) {
        return jwtService.refreshAuthToken(request.getRefreshToken());
    }
}
