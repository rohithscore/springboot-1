package com.rohiths.pvr.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Value("${person.name}")
    private String personName;

    @GetMapping("/home")
    public String Home() {
        return "Hello," + personName + " from spring boot by rohith";
    }    
    
    @GetMapping("/greet")
    public String Greet() {
        return "Greetings from spring boot by rohith";
    }  
}
