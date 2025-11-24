package com.parking.smart_car_parking_system.repository;

import com.parking.smart_car_parking_system.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    // Car number se search karne ke liye (useful for parking logic)
    Car findByCarNumber(String carNumber);

    boolean existsByCarNumber(String carNumber);
}
