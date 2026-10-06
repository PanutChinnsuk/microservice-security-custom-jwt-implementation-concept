package com.panut.micro.micronaughti.exception.handler;

import com.panut.micro.micronaughti.exception.*;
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
public class MonoGlobalExceptionHandler {




    public Mono<ResponseEntity<Map<String,String>>> handleError(Throwable t,
                                                                ServerWebExchange e,
                                                                HttpStatus httpStatus) {
        Map map = new HashMap();
        ServerHttpRequest request = e.getRequest();


        map.put("Exception", t.getClass().getSimpleName());
        map.put("Message", t.getLocalizedMessage());
        map.put("Path", e.getRequest().getURI().toString());
        t.printStackTrace();

        return Mono.just(new ResponseEntity<>(map, httpStatus));
    }


    @ExceptionHandler({Conflict.class, BusinessException.class})
    public Mono<ResponseEntity<Map<String,String>>> handleConflict(Exception e,
                                                           ServerWebExchange w) {
        return handleError(e, w, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(RateLimitExceeded.class)
    public Mono<ResponseEntity<Map<String,String>>> handleRateLimit(RateLimitExceeded e,
                                                                    ServerWebExchange w) {
        return handleError(e, w, HttpStatus.TOO_MANY_REQUESTS);
    }

    @ExceptionHandler(Forbidden.class)
    public Mono<ResponseEntity<Map<String,String>>> handleForbidden(Conflict e,
                                                                   ServerWebExchange w) {
        return handleError(e, w, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler({InvalidCredential.class,
    Unauthorized.class})
    public Mono<ResponseEntity<Map<String,String>>> handleUnauthorized(Exception e,
                                                                    ServerWebExchange w) {
        return handleError(e, w, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler({ServerError.class,
            ServiceError.class})
    public Mono<ResponseEntity<Map<String,String>>> handleServerError(Exception e,
                                                                       ServerWebExchange w) {
        return handleError(e, w, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(NotFound.class)
    public Mono<ResponseEntity<Map<String,String>>> handleNotFound(NotFound e,
                                                                      ServerWebExchange w) {
        return handleError(e, w, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(SystemMisused.class)
    public Mono<ResponseEntity<Map<String,String>>> handleSystemMisused(SystemMisused e,
                                                                   ServerWebExchange w) {
        return handleError(e, w, HttpStatus.NOT_ACCEPTABLE);
    }


    @ExceptionHandler(Exception.class)
    public Mono<ResponseEntity<Map<String,String>>> handleMain(Exception e,
                                                           ServerWebExchange w) {
        return handleError(e, w, HttpStatus.BAD_REQUEST);
    }
}
