package com.example.carmanagement.repository;

import com.example.carmanagement.model.Car;
import com.example.carmanagement.model.CarStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    Page<Car> findByStatus(CarStatus status, Pageable pageable);

    Page<Car> findByMakeContainingIgnoreCaseOrModelContainingIgnoreCase(String make, String model, Pageable pageable);

    java.util.Optional<Car> findByVin(String vin);
}
