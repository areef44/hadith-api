package com.domain.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/actuator")
public class ActuatorController {

    @GetMapping("/first")
    public String myFirtstActuator() {
        return "Hello from Actuator Controller!";
    }

    @GetMapping("/second")
    public String mySecondActuator() {
        return "Hello from Actuator Controller!";
    }
}
