package com.panut.proj.usecaseservice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/use")
public class Controller {



    @GetMapping("/get")
    public Mono<ResponseEntity<String>> get() {
        return Mono.just(new ResponseEntity<>("use case.",
                HttpStatus.OK));
    }
}
