package by.danefka.bankcards.service.impl;

import by.danefka.bankcards.dto.auth.LoginResponse;
import by.danefka.bankcards.dto.auth.RefreshRequest;
import by.danefka.bankcards.security.jwt.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private JwtService jwtService;


    @InjectMocks
    private AuthServiceImpl authService;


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