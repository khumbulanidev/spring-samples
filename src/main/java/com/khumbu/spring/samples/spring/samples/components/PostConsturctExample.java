package com.khumbu.spring.samples.spring.samples.components;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class PostConsturctExample {
    private final Logger LOGGER = LoggerFactory.getLogger(PostConsturctExample.class);
    @PostConstruct
    public void postConstructed(){
        LOGGER.info("*************************Beans initialized***********************");
    }

    @PreDestroy
    public void preDestroyed(){
        LOGGER.info("*************************Before Beans are destroyed***********************");
    }
}
