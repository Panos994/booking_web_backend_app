package booking_ms.demo.service;

import booking_ms.demo.dto.CreateAvailabilityRequestDTO;
import booking_ms.demo.entity.Availability;
import booking_ms.demo.entity.Role;
import booking_ms.demo.entity.User;
import booking_ms.demo.repository.AvailabilityRepository;
import booking_ms.demo.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.UUID;

@Service
public class AvailabilityService {
    private final AvailabilityRepository availabilityRepository;

    private final UserRepository userRepository;

    public AvailabilityService(AvailabilityRepository availabilityRepository, UserRepository userRepository) {
        this.availabilityRepository = availabilityRepository;
        this.userRepository = userRepository;
    }

    public Availability createAvailability(UUID providerId, CreateAvailabilityRequestDTO createAvailabilityRequestDTO){
        Availability availability = new Availability();
        User provider = userRepository.findById(providerId).orElseThrow(()-> new RuntimeException("User does not exists with this id! "));
        if(provider.getRole() != Role.ROLE_PROVIDER){
            throw new RuntimeException("It should have a role provider to create available spots for services! ");
        }

        if(!createAvailabilityRequestDTO.getStartTimeLocal().isBefore(createAvailabilityRequestDTO.getEndTimeLocal())){
            throw new RuntimeException("Start time must be before end time!");
        }
        if(availabilityRepository.existsByProvider_IdAndDayOfWeekAndStartTimeLocalLessThanEqualAndEndTimeLocalGreaterThanEqual(providerId, createAvailabilityRequestDTO.getDayOfWeek(), createAvailabilityRequestDTO.getEndTimeLocal(), createAvailabilityRequestDTO.getStartTimeLocal())){
            throw new RuntimeException("Availability overlaps with an existing slot");
        }
        availability.setProvider(provider);
        availability.setDayOfWeek(createAvailabilityRequestDTO.getDayOfWeek());
        availability.setStartTimeLocal(createAvailabilityRequestDTO.getStartTimeLocal());
        availability.setEndTimeLocal(createAvailabilityRequestDTO.getEndTimeLocal());


        return availabilityRepository.save(availability);
    }

    public Page<Availability> listProviderAvailabilities(UUID providerId, Pageable pageable){
        return availabilityRepository.findByProvider_Id(providerId, pageable);

    }
}
