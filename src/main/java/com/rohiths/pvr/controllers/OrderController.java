package com.rohiths.pvr.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class OrderController {
    
    @GetMapping("/order")
    public String order(@RequestParam(required = false) String item) {
        // in localhost http://localhost:8080/order?item=book
        return"Order placed for " + item + " is placed successfully";
    }
    
}
