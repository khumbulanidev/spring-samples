package com.khumbu.spring.samples.spring.samples.service;

import com.khumbu.spring.samples.spring.samples.models.Car;
import com.khumbu.spring.samples.spring.samples.repository.JPAAccountRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class AccountService {


    private JpaRepository jpaRepository;

    //Two JPARepository implementations exist
    public AccountService(@Qualifier("jpaAccountRepository") JpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }
}
