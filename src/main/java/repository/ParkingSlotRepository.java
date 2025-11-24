package com.parking.smart_car_parking_system.repository;

import com.parking.smart_car_parking_system.model.ParkingSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Long> {

    // Sabse pehla available slot find karne ke liye
    ParkingSlot findFirstByAvailableTrue();

    // Slot number se search karne ke liye
    ParkingSlot findBySlotNumber(String slotNumber);
}
