package booking_ms.demo.dto;

import booking_ms.demo.entity.Role;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponseDTO {

    private String token;
    private UUID userId;
    private Role role;
}
