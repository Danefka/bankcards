package by.danefka.bankcards.dto.user;

import by.danefka.bankcards.entity.enums.Role;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class UserResponse {

    private UUID id;
    private String username;
    private String name;
    private String surname;
    private Role role;
    private LocalDateTime createdAt;
}