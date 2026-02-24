package booking_ms.demo.service;

import booking_ms.demo.dto.UserRequestDTO;
import booking_ms.demo.entity.Role;
import booking_ms.demo.entity.User;
import booking_ms.demo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;


@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(UserRequestDTO userRequestDTO){
        User user = new User();
        user.setFullName(userRequestDTO.getFullName());
        if(userRepository.findByEmail(userRequestDTO.getEmail()).isPresent()){
            throw new RuntimeException("User with this email already exists! ");
        }
        user.setEmail(userRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));
        if(userRequestDTO.getRole() != null){
            user.setRole(userRequestDTO.getRole());
        } else {
            user.setRole(Role.ROLE_CUSTOMER);
        }
        if(user.getRole() == Role.ROLE_PROVIDER){
            if(userRequestDTO.getCompanyName() == null || userRequestDTO.getCompanyName().isBlank()) throw new RuntimeException("Provider should have a company Name");
            user.setCompanyName(userRequestDTO.getCompanyName());
        } else{
            user.setCompanyName(null);
        }
        return userRepository.save(user);
    }

    public Optional<User> findByEmail(String email){

        return userRepository.findByEmail(email);
    }
}
