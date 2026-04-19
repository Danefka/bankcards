package by.danefka.bankcards.dto.user;

import by.danefka.bankcards.entity.enums.Role;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateUserRequest {

    @Size(max = 100)
    private String name;

    @Size(max = 100)
    private String surname;

    @NotNull
    private Role role;
}
