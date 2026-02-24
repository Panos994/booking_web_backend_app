package booking_ms.demo.controller;

import booking_ms.demo.dto.LoginRequestDTO;
import booking_ms.demo.dto.LoginResponseDTO;
import booking_ms.demo.security.CustomerUserDetails;
import booking_ms.demo.service.JWTService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;

    private final JWTService jwtService;

    public AuthController(AuthenticationManager authenticationManager, JWTService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDTO.getEmail(), loginRequestDTO.getPassword()));
        CustomerUserDetails customUserDetails = (CustomerUserDetails) authentication.getPrincipal();

        String token = jwtService.generateToken(customUserDetails.getUser().getId(), customUserDetails.getUsername());

        return ResponseEntity.ok(LoginResponseDTO.builder().token(token).userId(customUserDetails.getUser().getId()).role(customUserDetails.getUser().getRole()).build());
    }
}
