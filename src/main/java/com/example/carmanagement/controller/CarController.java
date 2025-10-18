package com.example.carmanagement.controller;

import com.example.carmanagement.dto.CarDto;
import com.example.carmanagement.model.CarStatus;
import com.example.carmanagement.service.CarService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    @Autowired
    private CarService carService;

    @PostMapping
    public ResponseEntity<CarDto> create(@Valid @RequestBody CarDto dto) {
        CarDto created = carService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarDto> get(@PathVariable Long id) {
        return ResponseEntity.ok(carService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarDto> update(@PathVariable Long id, @Valid @RequestBody CarDto dto) {
        return ResponseEntity.ok(carService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        carService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<CarDto>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String sort,
            @RequestParam(required = false) CarStatus status,
            @RequestParam(required = false) String search
    ) {
        String[] sortParts = sort.split(",");
        Sort.Direction dir = Sort.Direction.fromString(sortParts.length > 1 ? sortParts[1] : "asc");
        String prop = sortParts[0];
        Pageable pageable = PageRequest.of(page, size, Sort.by(dir, prop));
        Page<CarDto> result = carService.listAll(pageable, status, search);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/search")
    public ResponseEntity<CarDto> searchByVin(@RequestParam String vin) {
        Long id = carService.getByIdByVin(vin);
        return ResponseEntity.ok(carService.getById(id));
    }
}
