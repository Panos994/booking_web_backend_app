package booking_ms.demo.repository;

import booking_ms.demo.entity.Booking;
import booking_ms.demo.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.UUID;

@Repository
public interface BookingRepository extends JpaRepository<Booking, UUID> {
    Page<Booking> findByCustomer_Id(UUID customerId, Pageable pageable);
    Page<Booking> findByProvider_Id(UUID providerId, Pageable pageable);

    boolean existsByCustomer_IdAndStartTimeLessThanAndEndTimeGreaterThan(UUID customerId, LocalDateTime endTime, LocalDateTime startTime);
    boolean existsByProvider_IdAndStartTimeLessThanAndEndTimeGreaterThan(UUID providerId, LocalDateTime endTime, LocalDateTime startTime);

}
