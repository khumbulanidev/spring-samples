package com.khumbu.spring.samples.spring.samples.repository;

import com.khumbu.spring.samples.spring.samples.models.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
}
