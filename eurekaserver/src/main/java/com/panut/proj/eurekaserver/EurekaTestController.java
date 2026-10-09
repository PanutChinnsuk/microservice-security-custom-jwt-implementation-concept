package com.panut.proj.eurekaserver;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/euTest")
public class EurekaTestController {


    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return new ResponseEntity<>("Eureka response", HttpStatus.OK);
    }
}
