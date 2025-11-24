package com.parking.smart_car_parking_system.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParkingSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String slotNumber;

    private boolean available;

    // To store car number parked in this slot
    private String carNumber;

    // Custom constructor for initial slot creation
    public ParkingSlot(String slotNumber, boolean available) {
        this.slotNumber = slotNumber;
        this.available = available;
        this.carNumber = null;
    }
}
