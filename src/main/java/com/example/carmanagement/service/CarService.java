package com.example.carmanagement.service;

import com.example.carmanagement.dto.CarDto;
import com.example.carmanagement.model.CarStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CarService {
    CarDto create(CarDto dto);
    CarDto update(Long id, CarDto dto);
    CarDto getById(Long id);
    void delete(Long id);
    Page<CarDto> listAll(Pageable pageable, CarStatus status, String search);

    // helper: get id by vin (throws if not found)
    Long getByIdByVin(String vin);
}
