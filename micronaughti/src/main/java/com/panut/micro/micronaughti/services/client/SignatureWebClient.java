package com.panut.micro.micronaughti.services.client;

import com.panut.micro.micronaughti.services.signature.jwt.JwtTokenHeader;
import com.panut.micro.micronaughti.services.signature.ServiceJwtSignature;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.WebClient;



@Slf4j
public class SignatureWebClient {
    private final WebClient.Builder anyBuilder;
    private final ServiceJwtSignature serviceJwtSignature;


    public SignatureWebClient( WebClient.Builder anyBuilder,
                              ServiceJwtSignature serviceJwtSignature) {
        this.anyBuilder = anyBuilder;
        this.serviceJwtSignature = serviceJwtSignature;
    }


    public WebClient getWebClientWithAuthority() {
        return anyBuilder
                .filter((r, e) -> {
                    ClientRequest newClient = ClientRequest.from(r)
                            .header(JwtTokenHeader.SERVICE_AUTH_HEADER,
                                    serviceJwtSignature.getServiceSignature())
                            .build();

                    log.info("ServiceAuthorization Header.");
                    return e.exchange(newClient);
                })
                .build();
    }




}
