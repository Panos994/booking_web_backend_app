package booking_ms.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateServiceOfferingDTO {
    @NotBlank
    private String serviceName;

    @Min(1)
    private int durationMinutes;
    @NotNull
    @Positive
    private BigDecimal price;
}
