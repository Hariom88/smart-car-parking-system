package com.parking.smart_car_parking_system.service;

import com.parking.smart_car_parking_system.model.ParkingSlot;
//import com.parking.smart_car_parking_system.repository.ParkingSlotRepository;
import com.parking.smart_car_parking_system.repository.ParkingSlotRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class ParkingService {

    private final ParkingSlotRepository parkingSlotRepository;

    // Get all slots
    public List<ParkingSlot> getAllSlots() {
        return parkingSlotRepository.findAll();
    }

    // Add a new parking slot
    public ParkingSlot addSlot(ParkingSlot slot) {
        return parkingSlotRepository.save(slot);
    }

    // Get slot by ID
    public ParkingSlot getSlotById(Long id) {
        return parkingSlotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parking Slot not found with id: " + id));
    }

    // Update an existing slot
    public ParkingSlot updateSlot(Long id, ParkingSlot slotDetails) {
        ParkingSlot slot = getSlotById(id);

        if (slotDetails.getSlotNumber() != null) {
            slot.setSlotNumber(slotDetails.getSlotNumber());
        }

        slot.setAvailable(slotDetails.isAvailable());

        return parkingSlotRepository.save(slot);
    }

    // Delete slot
    public void deleteSlot(Long id) {
        ParkingSlot slot = getSlotById(id);
        parkingSlotRepository.delete(slot);
    }

    // Get first available slot
    public ParkingSlot getFirstAvailableSlot() {
        return parkingSlotRepository.findFirstByAvailableTrue();
    }

    // -------------------------------
    //      UI FUNCTIONALITY BELOW
    // -------------------------------

    // Park a car in first available slot
    public String parkCar(String carNumber) {

        ParkingSlot freeSlot = parkingSlotRepository.findFirstByAvailableTrue();

        if (freeSlot == null) {
            return "No available slots! Parking Full.";
        }

        freeSlot.setAvailable(false);
        freeSlot.setCarNumber(carNumber);

        parkingSlotRepository.save(freeSlot);

        return "Car parked at slot " + freeSlot.getSlotNumber();
    }

    // Remove a car from slot
    public String removeCar(Long slotId) {
        ParkingSlot slot = getSlotById(slotId);

        if (slot.isAvailable()) {
            return "Slot is already empty!";
        }

        slot.setAvailable(true);
        slot.setCarNumber(null);

        parkingSlotRepository.save(slot);

        return "Car removed from slot " + slot.getSlotNumber();
    }
}
