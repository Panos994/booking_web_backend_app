package booking_ms.demo.controller;

import booking_ms.demo.dto.BookingResponseDTO;
import booking_ms.demo.dto.CreateBookingDTO;
import booking_ms.demo.dto.PageResponseDTO;
import booking_ms.demo.entity.Booking;
import booking_ms.demo.entity.BookingStatus;
import booking_ms.demo.service.BookingService;
import booking_ms.demo.utils.PageMapper;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.UUID;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }


    @PostMapping("/customer/{customerId}")
    public ResponseEntity<BookingResponseDTO> createBooking(@Valid @RequestBody CreateBookingDTO createBookingDTO, @PathVariable UUID customerId){
        Booking booking = bookingService.createBooking(customerId,createBookingDTO);
        BookingResponseDTO bookingResponseDTO = BookingResponseDTO.builder()
                .id(booking.getId())
                .serviceOfferingId(booking.getServiceOffering().getId())
                .providerId(booking.getProvider().getId())
                .serviceName(booking.getServiceOffering().getServiceName())
                .customerId(booking.getCustomer().getId())
                .status(booking.getStatus())
                .startTime(booking.getStartTime())
                .endTime(booking.getEndTime())
                .createdAt(booking.getCreatedAt())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(bookingResponseDTO);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<PageResponseDTO<BookingResponseDTO>> getCustomerBookings(@PathVariable UUID customerId, Pageable pageable){
        Page<BookingResponseDTO> bookingResponseDTOPage = bookingService.listCustomerBookings(customerId, pageable).map(this::mapToResponse);
        PageResponseDTO<BookingResponseDTO> pageResponseDTO = PageMapper.toResponse(bookingResponseDTOPage);

        return ResponseEntity.ok(pageResponseDTO);

    }

    @GetMapping("/provider/{providerId}")
    public ResponseEntity<PageResponseDTO<BookingResponseDTO>> getProviderBookings(@PathVariable UUID providerId,
                                                                                   Pageable pageable){
        Page<BookingResponseDTO> bookingResponseDTOPage = bookingService.listProviderBookings(providerId, pageable).map(this::mapToResponse);
        PageResponseDTO<BookingResponseDTO> pageResponseDTO = PageMapper.toResponse(bookingResponseDTOPage);

        return ResponseEntity.ok(pageResponseDTO);

    }


    @PatchMapping("/{bookingId}/cancel/customer/{customerId}")
    public ResponseEntity<BookingResponseDTO> cancelBooking(@PathVariable UUID bookingId, @PathVariable UUID customerId){
        Booking booking = bookingService.cancelBooking(bookingId, customerId);
        return ResponseEntity.ok(mapToResponse(booking));
    }

    private BookingResponseDTO mapToResponse(Booking booking) {
        return BookingResponseDTO.builder()
                .id(booking.getId())
                .serviceOfferingId(booking.getServiceOffering().getId())
                .providerId(booking.getProvider().getId())
                .serviceName(booking.getServiceOffering().getServiceName())
                .customerId(booking.getCustomer().getId())
                .status(booking.getStatus())
                .startTime(booking.getStartTime())
                .endTime(booking.getEndTime())
                .createdAt(booking.getCreatedAt())
                .build();
    }


}
