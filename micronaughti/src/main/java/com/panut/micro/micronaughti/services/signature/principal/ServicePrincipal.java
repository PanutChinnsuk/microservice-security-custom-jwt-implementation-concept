package com.panut.micro.micronaughti.services.signature.principal;

import reactor.core.publisher.Mono;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ServicePrincipal {
    private Set<String> authority;

    public ServicePrincipal(List<String> authority) {
        this.authority = new HashSet<>(authority);
    }

    public Set<String> getAuthority() {
        return authority;
    }

    public static Mono<ServicePrincipal> toNew(List<String> authority) {
        return Mono.just(new ServicePrincipal(authority));
    }


    public boolean hasAuthority(String authority) {
        return authority.contains(authority);
    }
}
