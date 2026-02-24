package booking_ms.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column
    private UUID id;

    @Column
    private String fullName;

    @Column(unique = true, nullable = false)
    @NotBlank
    @Email
    private String email;

    @Column
    @NotBlank
    @Size(max = 255)
    private String password;


    @Column
    @Enumerated(EnumType.STRING)
    private Role role;


    @OneToMany(mappedBy = "provider", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Availability> availabilities;

    @OneToMany(mappedBy="provider",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<Booking> providerBookings;

    @OneToMany(mappedBy="customer",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<Booking> customerBookings;



    @Column(nullable = true)
    private String companyName;

    @OneToMany(mappedBy = "provider",fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<ServiceOffering> services;
}
