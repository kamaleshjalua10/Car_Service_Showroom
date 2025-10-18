package com.example.carmanagement.dto;

import com.example.carmanagement.model.CarStatus;
import jakarta.validation.constraints.*;

public class CarDto {

    private Long id;

    @NotBlank
    @Size(min = 11, max = 17)
    private String vin;

    @NotBlank
    private String make;

    @NotBlank
    private String model;

    @NotNull
    @Min(1900)
    private Integer year;

    @NotNull
    @Min(0)
    private Long mileage = 0L;

    private CarStatus status;

    
    public Long getId() {
         return id;
    }

    public void setId(Long id) { 
        this.id = id; 
    }

    public String getVin() {
         return vin;
    }

    public void setVin(String vin) {
         this.vin = vin; 
    }

    public String getMake() {
         return make; 
    }

    public void setMake(String make) {
         this.make = make; 
    }

    public String getModel() {
         return model; 
    }

    public void setModel(String model) {
         this.model = model; 
    }

    public Integer getYear() {
         return year; 
    }

    public void setYear(Integer year) { 
        this.year = year; 
    }

    public Long getMileage() { 
        return mileage; 
    }

    public void setMileage(Long mileage) { 
        this.mileage = mileage; 
    }

    public CarStatus getStatus() { 
        return status; 
    }

    public void setStatus(CarStatus status) { 
        this.status = status; 
    }
}
