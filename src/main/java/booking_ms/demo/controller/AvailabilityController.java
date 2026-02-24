package booking_ms.demo.controller;

import booking_ms.demo.dto.AvailabilityResponseDTO;
import booking_ms.demo.dto.CreateAvailabilityRequestDTO;
import booking_ms.demo.dto.PageResponseDTO;
import booking_ms.demo.entity.Availability;
import booking_ms.demo.service.AvailabilityService;
import booking_ms.demo.utils.PageMapper;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/availabilities")
public class AvailabilityController {

    private final AvailabilityService availabilityService;

    public AvailabilityController(AvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
    }

    @PreAuthorize("hasRole('PROVIDER')")
    @PostMapping("/provider/{providerId}")
    public ResponseEntity<AvailabilityResponseDTO> createAvailability(@Valid @RequestBody CreateAvailabilityRequestDTO createAvailabilityRequestDTO, @PathVariable UUID providerId){
        Availability availability = availabilityService.createAvailability(providerId, createAvailabilityRequestDTO);

         AvailabilityResponseDTO availabilityResponseDTO = AvailabilityResponseDTO.builder()
                 .providerId(availability.getProvider().getId())
                .dayOfWeek(availability.getDayOfWeek())
                .startTimeLocal(availability.getStartTimeLocal())
                .endTimeLocal(availability.getEndTimeLocal())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(availabilityResponseDTO);
    }


    @GetMapping("/provider/{providerId}")
    public ResponseEntity<PageResponseDTO<AvailabilityResponseDTO>> getAvailabilities(Pageable pageable, @PathVariable UUID providerId){
        Page<AvailabilityResponseDTO> availabilityResponseDTOPage = availabilityService.listProviderAvailabilities(providerId, pageable).map(this::mapToResponse);

        PageResponseDTO<AvailabilityResponseDTO> pageResponseDTO = PageMapper.toResponse(availabilityResponseDTOPage);

        return ResponseEntity.ok(pageResponseDTO);

    }

    //helper method mapToResponse
    private AvailabilityResponseDTO mapToResponse(Availability availability) {
        return AvailabilityResponseDTO.builder()
                .providerId(availability.getProvider().getId())
                .startTimeLocal(availability.getStartTimeLocal())
                .endTimeLocal(availability.getEndTimeLocal())
                .dayOfWeek(availability.getDayOfWeek())
                .build();
    }
}
