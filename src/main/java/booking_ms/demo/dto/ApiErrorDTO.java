package booking_ms.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@Builder
public class ApiErrorDTO {
    private int status;
    private String error;
    private String message;
    private String path;
    private LocalDateTime timeStamp;

}
