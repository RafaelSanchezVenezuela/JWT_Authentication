package com.rsanchez.jwtImpl.controller;

import com.rsanchez.jwtImpl.model.Car;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/myapp_test")
public class MyAppTest {

    @GetMapping
    public ResponseEntity<?> getAllCars(){
        System.out.println("*********Controller getAllCars**************************");

        return ResponseEntity.ok(new Car("Toyota", "Corolla", 2020));
    }
}

