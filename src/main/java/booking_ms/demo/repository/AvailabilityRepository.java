package booking_ms.demo.repository;

import booking_ms.demo.entity.Availability;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AvailabilityRepository extends JpaRepository<Availability, UUID> {
    Page<Availability> findByProvider_Id(UUID providerId, Pageable pageable);
    List<Availability> findByProvider_IdAndDayOfWeek(UUID providerId, DayOfWeek dayOfWeek);

    boolean existsByProvider_IdAndDayOfWeekAndStartTimeLocalLessThanEqualAndEndTimeLocalGreaterThanEqual(UUID providerId, DayOfWeek dayOfWeek, LocalTime bookingStartTime,
                                                                                                         LocalTime bookingEndTime);
}
