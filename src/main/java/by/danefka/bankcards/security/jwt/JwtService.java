package by.danefka.bankcards.security.jwt;

import by.danefka.bankcards.dto.auth.LoginResponse;
import by.danefka.bankcards.security.configuration.JwtProperties;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SecurityException;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtService {

    private final JwtProperties jwtProperties;

    public LoginResponse generateAuthToken(String username) {
        String token = generateJwtToken(username);
        String refreshToken = generateRefreshToken(username);

        return LoginResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .build();
    }

    public LoginResponse refreshAuthToken(String refreshToken) {
        if (!validateJwtToken(refreshToken)) {
            throw new IllegalArgumentException("Invalid refresh token");
        }

       String username = extractUsernameFromToken(refreshToken);

        String token = generateJwtToken(username);

        return LoginResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .build();
    }

    public String extractUsernameFromToken(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean validateJwtToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);

            return true;
        } catch (ExpiredJwtException e) {
            log.warn("JWT token expired: {}", e.getMessage());
        } catch (UnsupportedJwtException e) {
            log.warn("JWT token unsupported: {}", e.getMessage());
        } catch (MalformedJwtException e) {
            log.warn("JWT token malformed: {}", e.getMessage());
        } catch (SecurityException e) {
            log.warn("JWT signature invalid: {}", e.getMessage());
        } catch (IllegalArgumentException e) {
            log.warn("JWT claims string is empty or null: {}", e.getMessage());
        } catch (Exception e) {
            log.error("Unexpected error while validating JWT token", e);
        }

        return false;
    }

    private String generateJwtToken(String username) {
        Date now = new Date();
        Date expirationDate = new Date(System.currentTimeMillis() + jwtProperties.getExpirationAuthToken());

        return Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(expirationDate)
                .signWith(getSigningKey())
                .compact();
    }

    private String generateRefreshToken(String username) {
        Date now = new Date();
        Date expirationDate = new Date(System.currentTimeMillis() + jwtProperties.getExpirationRefreshToken());

        return Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(expirationDate)
                .signWith(getSigningKey())
                .compact();
    }

    private SecretKey getSigningKey() {
        byte[] bytes = Base64.getDecoder().decode(jwtProperties.getSecret());
        return Keys.hmacShaKeyFor(bytes);
    }
}