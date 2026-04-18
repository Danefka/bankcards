package by.danefka.bankcards.dto.auth;

import by.danefka.bankcards.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
public class RegisterResponse {

    private UUID id;
    private String username;
    private String name;
    private String surname;
    private Role role;
    private boolean enabled;
    private LocalDateTime createdAt;
}