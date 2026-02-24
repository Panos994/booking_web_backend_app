package booking_ms.demo.controller;

import booking_ms.demo.dto.BookingResponseDTO;
import booking_ms.demo.dto.UserRequestDTO;
import booking_ms.demo.dto.UserResponseDTO;
import booking_ms.demo.entity.Booking;
import booking_ms.demo.entity.User;
import booking_ms.demo.security.CustomerUserDetails;
import booking_ms.demo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;



    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> registerUser(@RequestBody UserRequestDTO userRequestDTO){
        User user = userService.registerUser(userRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapToResponse(user));
    }

    @GetMapping("/me")
    private ResponseEntity<UserResponseDTO> getUser(Authentication authentication){
        CustomerUserDetails user = (CustomerUserDetails) authentication.getPrincipal();
        //User user = userService.findByEmail(email).orElseThrow(() -> new RuntimeException("There is no such email for this user!"));

        return ResponseEntity.ok(mapToResponse(user.getUser()));
    }


    private UserResponseDTO mapToResponse(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .companyName(user.getCompanyName())
                .role(user.getRole())
                .build();
    }
}
