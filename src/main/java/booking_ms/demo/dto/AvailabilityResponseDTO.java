package booking_ms.demo.dto;

import booking_ms.demo.entity.User;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.time.LocalTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AvailabilityResponseDTO {

    private UUID providerId;
    private java.time.DayOfWeek dayOfWeek;
    private LocalTime startTimeLocal;
    private LocalTime endTimeLocal;
}
