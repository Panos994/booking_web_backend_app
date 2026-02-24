package booking_ms.demo.repository;

import booking_ms.demo.entity.ServiceOffering;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ServiceOfferingRepository extends JpaRepository<ServiceOffering, UUID> {
    Page<ServiceOffering> findByProvider_Id(UUID providerId, Pageable pageable);
}
