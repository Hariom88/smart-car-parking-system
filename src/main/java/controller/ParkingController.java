package com.parking.smart_car_parking_system.controller;

import com.parking.smart_car_parking_system.model.ParkingSlot;
import com.parking.smart_car_parking_system.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/parking")
public class ParkingController {

    private final ParkingService parkingService;

    // Get all parking slots
    @GetMapping("/slots")
    public List<ParkingSlot> getAllSlots() {
        return parkingService.getAllSlots();
    }

    // Get parking slot by ID
    @GetMapping("/slots/{id}")
    public ParkingSlot getSlotById(@PathVariable Long id) {
        return parkingService.getSlotById(id);
    }

    // Add new parking slot
    @PostMapping("/slots")
    public ParkingSlot addSlot(@RequestBody ParkingSlot slot) {
        return parkingService.addSlot(slot);
    }

    // Update an existing parking slot
    @PutMapping("/slots/{id}")
    public ParkingSlot updateSlot(@PathVariable Long id, @RequestBody ParkingSlot slotDetails) {
        return parkingService.updateSlot(id, slotDetails);
    }

    // Delete slot by ID
    @DeleteMapping("/slots/{id}")
    public String deleteSlot(@PathVariable Long id) {
        parkingService.deleteSlot(id);
        return "Parking Slot deleted with ID: " + id;
    }
}
