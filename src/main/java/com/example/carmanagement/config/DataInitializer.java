package com.example.carmanagement.config;

import com.example.carmanagement.model.Car;
import com.example.carmanagement.model.CarStatus;
import com.example.carmanagement.repository.CarRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CarRepository carRepository;

    public DataInitializer(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (carRepository.count() == 0) {
            Car c1 = new Car();
            c1.setVin("1HGCM82633A004352");
            c1.setMake("Honda");
            c1.setModel("Civic");
            c1.setYear(2018);
            c1.setMileage(35000L);
            c1.setStatus(CarStatus.AVAILABLE);

            Car c2 = new Car();
            c2.setVin("1C4RJFAG2FC625797");
            c2.setMake("Jeep");
            c2.setModel("Cherokee");
            c2.setYear(2016);
            c2.setMileage(78000L);
            c2.setStatus(CarStatus.MAINTENANCE);

            carRepository.save(c1);
            carRepository.save(c2);
        }
    }
}
