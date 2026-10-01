package com.panut.proj.userservice.infrastructure.client;

import com.panut.micro.micronaughti.services.client.SignatureWebClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {


    @Bean("thisWebClientBuilder")
    @LoadBalanced
    public WebClient.Builder builder() {
        return WebClient.builder();
    }

    @Bean
    public WebClient webClient(SignatureWebClient signatureWebClient) {
        return signatureWebClient.getWebClientWithAuthority();
    }



}
