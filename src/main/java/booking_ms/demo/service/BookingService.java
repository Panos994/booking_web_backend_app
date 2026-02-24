package booking_ms.demo.service;


import booking_ms.demo.dto.CreateBookingDTO;
import booking_ms.demo.entity.*;
import booking_ms.demo.repository.AvailabilityRepository;
import booking_ms.demo.repository.BookingRepository;
import booking_ms.demo.repository.ServiceOfferingRepository;
import booking_ms.demo.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ServiceOfferingRepository serviceOfferingRepository;

    private final AvailabilityRepository availabilityRepository;

    public BookingService(BookingRepository bookingRepository, UserRepository userRepository, ServiceOfferingRepository serviceOfferingRepository, AvailabilityRepository availabilityRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.serviceOfferingRepository = serviceOfferingRepository;
        this.availabilityRepository = availabilityRepository;
    }
    @Transactional
    public Booking createBooking(UUID customerId, CreateBookingDTO createBookingDTO){
        User customer = userRepository.findById(customerId).orElseThrow(() -> new RuntimeException("User does not exist with this id!"));
        if(customer.getRole()!= Role.ROLE_CUSTOMER){
            throw new RuntimeException("Should has a customer role");
        }
        ServiceOffering serviceOffering = serviceOfferingRepository.findById(createBookingDTO.getServiceOfferingId()).orElseThrow(() -> new RuntimeException("The is no such Service offering"));
        LocalDateTime endTime = createBookingDTO.getStartTime().plusMinutes(serviceOffering.getDurationMinutes());
        DayOfWeek dayOfWeek = createBookingDTO.getStartTime().getDayOfWeek();
        LocalTime startTimeLocal = createBookingDTO.getStartTime().toLocalTime();
        LocalTime endTimeLocal = endTime.toLocalTime();
        boolean insideAvailability = availabilityRepository.existsByProvider_IdAndDayOfWeekAndStartTimeLocalLessThanEqualAndEndTimeLocalGreaterThanEqual(serviceOffering.getProvider().getId(), dayOfWeek, startTimeLocal,
                endTimeLocal);
        if(!insideAvailability) throw new RuntimeException("Provider is not available at that time");

        if(bookingRepository.existsByProvider_IdAndStartTimeLessThanAndEndTimeGreaterThan(serviceOffering.getProvider().getId(), endTime, createBookingDTO.getStartTime())){
            throw new RuntimeException("booking overlaps with provider bookings");
        }
        if(bookingRepository.existsByCustomer_IdAndStartTimeLessThanAndEndTimeGreaterThan(customerId, endTime, createBookingDTO.getStartTime())){
            throw new RuntimeException("booking overlaps with customer bookings");
        }

        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setServiceOffering(serviceOffering);
        booking.setProvider(serviceOffering.getProvider());
        booking.setStartTime(createBookingDTO.getStartTime());
        booking.setEndTime(endTime);
        booking.setStatus(BookingStatus.PENDING);
        booking.setCreatedAt(LocalDateTime.now());

        return bookingRepository.save(booking);
    }

    public Page<Booking> listCustomerBookings(UUID customerId, Pageable pageable){
        User customer = userRepository.findById(customerId).orElseThrow(()-> new RuntimeException("User does not exist with this id."));
        if(customer.getRole()!= Role.ROLE_CUSTOMER){
            throw new RuntimeException("user is not a customer.");
        }
        return bookingRepository.findByCustomer_Id(customerId, pageable);
    }

    public Page<Booking> listProviderBookings(UUID providerId, Pageable pageable){
        User provider = userRepository.findById(providerId).orElseThrow(() -> new RuntimeException("User does not exist with this id! "));
        if(provider.getRole() != Role.ROLE_PROVIDER){
            throw new RuntimeException("User is not a provider!");
        }
        return bookingRepository.findByProvider_Id(providerId, pageable);
    }
    @Transactional
    public Booking cancelBooking(UUID bookingId, UUID customerId){

        User customer = userRepository.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
        if(customer.getRole() != Role.ROLE_CUSTOMER){
            throw new RuntimeException("User is not a customer!");
        }

        Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
        if(!booking.getCustomer().getId().equals(customerId)){
           throw new RuntimeException("Booking does not belong to this customer!");
        }
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking is already cancelled");
        }
        booking.setStatus(BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }
}
