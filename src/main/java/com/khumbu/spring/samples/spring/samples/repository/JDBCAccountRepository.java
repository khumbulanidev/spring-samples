package com.khumbu.spring.samples.spring.samples.repository;

import com.khumbu.spring.samples.spring.samples.models.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository("jdbcRepository")
public interface JDBCAccountRepository extends JpaRepository<Car, Long> {
}
