package booking_ms.demo.dto;

import booking_ms.demo.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDTO {
    private String fullName;

    @NotBlank
    @Email
    private String email;
    @NotBlank
    private String password;

    private Role role;

    private String companyName;

}
