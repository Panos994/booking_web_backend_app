package booking_ms.demo.service;

import booking_ms.demo.dto.CreateServiceOfferingDTO;
import booking_ms.demo.entity.Role;
import booking_ms.demo.entity.ServiceOffering;
import booking_ms.demo.entity.User;
import booking_ms.demo.repository.ServiceOfferingRepository;
import booking_ms.demo.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.Optional;
import java.util.UUID;

@Service
public class ServiceOfferingService {

    private final ServiceOfferingRepository serviceOfferingRepository;
    private final UserRepository userRepository;

    public ServiceOfferingService(ServiceOfferingRepository serviceOfferingRepository, UserRepository userRepository) {
        this.serviceOfferingRepository = serviceOfferingRepository;
        this.userRepository = userRepository;
    }

    public ServiceOffering createServiceOffering(UUID providerId, CreateServiceOfferingDTO createServiceOfferingDTO){
        ServiceOffering serviceOffering = new ServiceOffering();
        User provider = userRepository.findById(providerId).orElseThrow(() -> new RuntimeException("User does not exist!"));
        if(provider.getRole() != Role.ROLE_PROVIDER){
            throw new RuntimeException("it should have a role provider to create an offering");
        }
        serviceOffering.setServiceName(createServiceOfferingDTO.getServiceName());
        serviceOffering.setPrice(createServiceOfferingDTO.getPrice());
        serviceOffering.setDurationMinutes(createServiceOfferingDTO.getDurationMinutes());
        serviceOffering.setProvider(provider);
        return serviceOfferingRepository.save(serviceOffering);
    }

    public Page<ServiceOffering> listProviderServices(UUID providerId, Pageable pageable){
        return serviceOfferingRepository.findByProvider_Id(providerId, pageable);
    }
}
