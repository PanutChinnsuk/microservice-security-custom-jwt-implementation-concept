package com.panut.proj.gateway;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/test")
public class Controller {
    private final DiscoveryClient discoveryClient;

    public Controller(DiscoveryClient discoveryClient) {
        this.discoveryClient = discoveryClient;
    }

    @GetMapping("/get")
    public ResponseEntity<String> responseEntity() {
        List<ServiceInstance> s = discoveryClient.getInstances("usecaseservice");


        return new ResponseEntity<>(s.getFirst().getUri().toString(),
                HttpStatus.OK);
    }
}
