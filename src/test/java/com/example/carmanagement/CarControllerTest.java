package com.example.carmanagement;

import com.example.carmanagement.dto.CarDto;
import com.example.carmanagement.model.CarStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CarControllerTest {

    @Autowired
    private TestRestTemplate rest;

    @Test
    public void contextLoadsAndList() {
        ResponseEntity<String> resp = rest.getForEntity("/api/cars", String.class);
        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    public void createCar() {
        CarDto dto = new CarDto();
        dto.setVin("3CZRE4H59BG700001");
        dto.setMake("Honda");
        dto.setModel("CR-V");
        dto.setYear(2020);
        dto.setMileage(12000L);
        dto.setStatus(CarStatus.AVAILABLE);

        ResponseEntity<CarDto> resp = rest.postForEntity("/api/cars", dto, CarDto.class);
        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(resp.getBody().getId()).isNotNull();
    }
}
