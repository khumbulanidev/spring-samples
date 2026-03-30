package com.khumbu.spring.samples.spring.samples.controller;

import com.khumbu.spring.samples.spring.samples.models.Car;
import com.khumbu.spring.samples.spring.samples.service.CarService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/cars")
public class CarController {


    private final Logger LOGGER = LoggerFactory.getLogger(CarController.class);
    private CarService carService;
    private Environment environment;

    public CarController(CarService carService, Environment environment) {
        this.carService = carService;
        this.environment = environment;
    }

    @GetMapping
    public ResponseEntity<List<Car>> getAll(){
        return ResponseEntity.ok(carService.getAll());
    }

    // values are pulled from the properties file and you can get them from the Environment bean
    @PostMapping("/save")
    public ResponseEntity<Car> save(@Value("${developer.name}") String developerName,@RequestBody Car car){
        LOGGER.info("****************************Value injected from application properties******************************************");

        LOGGER.info("********************************************************* Developer name : "+developerName);
        LOGGER.info("****************************Value from environment bean******************************************");

        LOGGER.info("********************************************************* Developer  name Environment bean : "+developerName);
        return ResponseEntity.ok(carService.save(car));
    }
}
