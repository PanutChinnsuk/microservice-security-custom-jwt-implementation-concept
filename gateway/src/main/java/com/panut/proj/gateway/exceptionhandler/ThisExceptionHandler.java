package com.panut.proj.userservice.infrastructure;

import jakarta.ws.rs.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ThisExceptionHandler {



    public Mono<ResponseEntity<Map<String,String>>> handleError(Throwable t,
                                                                ServerWebExchange e,
                                                                HttpStatus httpStatus) {
        Map map = new HashMap();
        ServerHttpRequest request = e.getRequest();


        map.put("Exception", t.getClass().getSimpleName());
        map.put("Path", e.getRequest().getURI().toString());

        t.printStackTrace();

        return Mono.just(new ResponseEntity<>(map, httpStatus));
    }


    @ExceptionHandler(Exception.class)
    public Mono<ResponseEntity<Map<String,String>>> handle(Exception e,
                                                           ServerWebExchange w) {
        return handleError(e, w, HttpStatus.BAD_REQUEST);
    }
}
