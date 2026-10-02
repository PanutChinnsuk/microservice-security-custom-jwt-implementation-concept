package com.panut.micro.micronaughti.services.signature.principal;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

@Slf4j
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

        return this.authority.contains(authority);
    }


    public static ServicePrincipal defaultWithAccess(String toGrant) {
        return new ServicePrincipal(List.of(toGrant));
    }
}
