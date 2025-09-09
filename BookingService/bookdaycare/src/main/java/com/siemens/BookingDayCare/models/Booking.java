package com.siemens.BookingDayCare.models;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String ownerUsername;
    private Long dogId;
    private LocalDate date;
    private String timeSlot;
    private String notes;

    @ManyToOne
    @JoinColumn(name = "daycare_center_id", nullable = false)
    private DaycareCenter daycareCenter;
}
