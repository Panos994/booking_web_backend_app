package booking_ms.demo.dto;

import booking_ms.demo.entity.User;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceOfferingResponseDTO {

    private UUID id;
    private String serviceName;
    private int durationMinutes;

    private BigDecimal price;
    private UUID providerId;


}
