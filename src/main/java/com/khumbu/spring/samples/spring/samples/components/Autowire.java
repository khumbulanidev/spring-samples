package com.khumbu.spring.samples.spring.samples.components;

import com.khumbu.spring.samples.spring.samples.service.AutowiredService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/***
 * @Autowired example
 */
@Component
public class Autowire {

    private AutowiredService autowiredService;

    //By default required is set to true and if so if the bean being injected is not found the program will not run.
    //If you set it to false then the bean is optional and you won't get an error. This is not consistant and has issues
    @Autowired(required = false)
    public Autowire(AutowiredService autowiredService) {
        this.autowiredService = autowiredService;
    }


}
