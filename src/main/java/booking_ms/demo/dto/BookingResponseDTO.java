package booking_ms.demo.dto;

import booking_ms.demo.entity.BookingStatus;
import booking_ms.demo.entity.ServiceOffering;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingResponseDTO {

    private UUID id;
    private UUID serviceOfferingId;
    private UUID providerId;
    private String serviceName;
    private UUID customerId;
    private BookingStatus status;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private LocalDateTime createdAt;
}
