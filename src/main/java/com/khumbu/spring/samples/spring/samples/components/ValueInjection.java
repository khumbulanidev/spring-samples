package com.khumbu.spring.samples.spring.samples.components;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ValueInjection {


    private String name;

    public ValueInjection(@Value("${developer.name}") String name) {
        this.name = name;
    }
}
