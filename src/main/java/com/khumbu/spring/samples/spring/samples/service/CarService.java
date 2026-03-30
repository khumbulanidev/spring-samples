package com.khumbu.spring.samples.spring.samples.service;

import com.khumbu.spring.samples.spring.samples.models.Car;
import com.khumbu.spring.samples.spring.samples.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {


    private CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public List<Car> getAll(){
        return  carRepository.findAll();
    }

    public Car save(Car car){
    return  carRepository.save(car);
    }
}
