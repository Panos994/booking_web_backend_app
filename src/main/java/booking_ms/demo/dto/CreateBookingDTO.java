package booking_ms.demo.dto;

import booking_ms.demo.entity.BookingStatus;
import booking_ms.demo.entity.ServiceOffering;
import booking_ms.demo.entity.User;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateBookingDTO {
    @NotNull
    private UUID serviceOfferingId;
    @NotNull
    private LocalDateTime startTime;

}
