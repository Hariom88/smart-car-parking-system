package com.parking.smart_car_parking_system.controller;

import com.parking.smart_car_parking_system.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class UiController {

    private final ParkingService parkingService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("slots", parkingService.getAllSlots());
        return "index";
    }

    @PostMapping("/park")
    public String parkCar(@RequestParam String carNumber, Model model) {
        String message = parkingService.parkCar(carNumber);
        model.addAttribute("message", message);
        model.addAttribute("slots", parkingService.getAllSlots());
        return "index";
    }

    @PostMapping("/remove")
    public String removeCar(@RequestParam Long slotId, Model model) {
        String message = parkingService.removeCar(slotId);
        model.addAttribute("message", message);
        model.addAttribute("slots", parkingService.getAllSlots());
        return "index";
    }
}
