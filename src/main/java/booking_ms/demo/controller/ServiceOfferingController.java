package booking_ms.demo.controller;

import booking_ms.demo.dto.CreateServiceOfferingDTO;
import booking_ms.demo.dto.PageResponseDTO;
import booking_ms.demo.dto.ServiceOfferingResponseDTO;
import booking_ms.demo.entity.ServiceOffering;
import booking_ms.demo.service.ServiceOfferingService;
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
@RequestMapping("/api/providers")
public class ServiceOfferingController {
    private final ServiceOfferingService serviceOfferingService;

    public ServiceOfferingController(ServiceOfferingService serviceOfferingService) {
        this.serviceOfferingService = serviceOfferingService;
    }

    @PreAuthorize("hasRole('PROVIDER')")
    @PostMapping("/{providerId}/services")
    public ResponseEntity<ServiceOfferingResponseDTO> createServiceOffering(@Valid @RequestBody CreateServiceOfferingDTO createServiceOfferingDTO, @PathVariable UUID providerId){
        ServiceOffering serviceOffering = serviceOfferingService.createServiceOffering(providerId,createServiceOfferingDTO);
        ServiceOfferingResponseDTO serviceOfferingResponseDTO = ServiceOfferingResponseDTO.builder()
                .id(serviceOffering.getId())
                .providerId(serviceOffering.getProvider().getId())
                .serviceName(serviceOffering.getServiceName())
                .durationMinutes(serviceOffering.getDurationMinutes())
                .price(serviceOffering.getPrice())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceOfferingResponseDTO);
    }

    @GetMapping("/{providerId}/services")
    public ResponseEntity<PageResponseDTO<ServiceOfferingResponseDTO>> getServiceOfferings(Pageable pageable, @PathVariable UUID providerId){
        Page<ServiceOfferingResponseDTO> serviceOfferingResponseDTOPage = serviceOfferingService.listProviderServices(providerId,pageable).map(this::mapToResponse);
        PageResponseDTO<ServiceOfferingResponseDTO> serviceOfferingResponseDTOPageResponseDTO = PageMapper.toResponse(serviceOfferingResponseDTOPage);

        return ResponseEntity.ok(serviceOfferingResponseDTOPageResponseDTO);

    }


    private ServiceOfferingResponseDTO mapToResponse(ServiceOffering serviceOffering) {
        return ServiceOfferingResponseDTO.builder()
                .id(serviceOffering.getId())
                .providerId(serviceOffering.getProvider().getId())
                .serviceName(serviceOffering.getServiceName())
                .durationMinutes(serviceOffering.getDurationMinutes())
                .price(serviceOffering.getPrice())
                .build();
    }
}
