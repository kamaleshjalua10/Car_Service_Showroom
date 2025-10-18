package com.example.carmanagement.service.impl;

import com.example.carmanagement.dto.CarDto;
import com.example.carmanagement.model.Car;
import com.example.carmanagement.model.CarStatus;
import com.example.carmanagement.repository.CarRepository;
import com.example.carmanagement.service.CarService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class CarServiceImpl implements CarService {

    @Autowired
    private CarRepository carRepository;

    private CarDto toDto(Car car) {
        CarDto dto = new CarDto();
        BeanUtils.copyProperties(car, dto);
        return dto;
    }

    private Car toEntity(CarDto dto) {
        Car car = new Car();
        BeanUtils.copyProperties(dto, car);
        if (dto.getStatus() == null) car.setStatus(CarStatus.AVAILABLE);
        return car;
    }

    @Override
    public CarDto create(CarDto dto) {
        // check duplicate VIN
        Optional<Car> existing = carRepository.findByVin(dto.getVin());
        if (existing.isPresent()) {
            throw new IllegalArgumentException("Car with VIN already exists");
        }
        Car car = toEntity(dto);
        Car saved = carRepository.save(car);
        return toDto(saved);
    }

    @Override
    public CarDto update(Long id, CarDto dto) {
        Car car = carRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Car not found"));
        // update allowed fields
        car.setMake(dto.getMake());
        car.setModel(dto.getModel());
        car.setMileage(dto.getMileage());
        car.setYear(dto.getYear());
        if (dto.getStatus() != null) car.setStatus(dto.getStatus());
        Car saved = carRepository.save(car);
        return toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public CarDto getById(Long id) {
        Car car = carRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Car not found"));
        return toDto(car);
    }

    @Override
    public void delete(Long id) {
        Car car = carRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Car not found"));
        carRepository.delete(car);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CarDto> listAll(Pageable pageable, CarStatus status, String search) {
        Page<Car> page;
        if (status != null) {
            page = carRepository.findByStatus(status, pageable);
        } else if (search != null && !search.isBlank()) {
            page = carRepository.findByMakeContainingIgnoreCaseOrModelContainingIgnoreCase(search, search, pageable);
        } else {
            page = carRepository.findAll(pageable);
        }
        return page.map(this::toDto);
    }

    @Override
    public Long getByIdByVin(String vin) {
        return carRepository.findByVin(vin).orElseThrow(() -> new IllegalArgumentException("Car with VIN not found")).getId();
    }
}
