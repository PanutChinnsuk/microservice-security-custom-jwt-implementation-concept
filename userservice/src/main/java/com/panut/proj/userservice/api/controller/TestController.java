package com.panut.proj.userservice.api.controller;

import com.panut.micro.servicemaps.paths.EncoderServiceMaps;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/testhash")
public class TestController {
    private final WebClient webClient;

    public TestController(WebClient webClient) {
        this.webClient = webClient;
    }


    @GetMapping("/hash")
    public Mono<ResponseEntity<String>> ass() {
        return webClient
                .post()
                .uri(EncoderServiceMaps.hash, "hashedw")
                .retrieve()
                .bodyToMono(String.class)
                .map(ResponseEntity::ok);



    }
}
