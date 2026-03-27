package com.myorganization.eurekaservice1.controller;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class ServerController {
    @GetMapping
    public ResponseEntity<String> serverStaus() {
        return new ResponseEntity<>("Eureka Service-1 is Live ", HttpStatusCode.valueOf(200));
    }

    @GetMapping("/api")
    public ResponseEntity<String> serverApiStatus() {
        return new ResponseEntity<>("Eureka Service-1 Api is Live ", HttpStatusCode.valueOf(200));
    }
}
