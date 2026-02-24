package booking_ms.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="availabilities")
public class Availability {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column
    private UUID id;

    @ManyToOne
    private User provider;

    @Column
    @Enumerated(EnumType.STRING)
    private java.time.DayOfWeek dayOfWeek;
    @Column
    private LocalTime startTimeLocal;

    @Column
    private LocalTime endTimeLocal;
}
