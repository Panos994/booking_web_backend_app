package booking_ms.demo.entity;

import jakarta.persistence.*;

import lombok.*;


import java.time.LocalDateTime;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column
    private UUID id;

    @ManyToOne
    private ServiceOffering serviceOffering;

    @Column
    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    @ManyToOne
    private User customer;

    @ManyToOne
    private User provider;

    @Column
    private LocalDateTime startTime;

    @Column
    private LocalDateTime endTime;
    @Column
    private LocalDateTime createdAt;

}
