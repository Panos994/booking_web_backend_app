package booking_ms.demo.entity;

import jakarta.persistence.*;
import lombok.*;


import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="serviceofferings")
public class ServiceOffering {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column
    private UUID id;

    @Column
    private String serviceName;

    @Column
    private int durationMinutes;

    @Column
    private BigDecimal price;

    @ManyToOne
    private User provider;




}
