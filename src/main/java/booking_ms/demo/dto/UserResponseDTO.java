package booking_ms.demo.dto;

import booking_ms.demo.entity.Role;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDTO {

    private UUID id;
    private String fullName;
    private String email;
    private String companyName;
    private Role role;
}
