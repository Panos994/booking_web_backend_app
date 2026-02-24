package booking_ms.demo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateAvailabilityRequestDTO {

    @NotNull
    private java.time.DayOfWeek dayOfWeek;
    @NotNull
    private LocalTime startTimeLocal;
    @NotNull
    private LocalTime endTimeLocal;

}
