package com.panut.micro.micronaughti.services.aop;


import com.panut.micro.micronaughti.exception.Unauthorized;
import com.panut.micro.micronaughti.services.aop.anno.FluxServiceHasAuthority;
import com.panut.micro.micronaughti.services.aop.anno.MonoServiceHasAuthority;
import com.panut.micro.micronaughti.services.signature.principal.ServicePrincipal;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Aspect
public class FluxServiceHasAuthorityAspect {


    @Around("@annotation(anno)")
    public Object fluxAspect(ProceedingJoinPoint jp,
                                       FluxServiceHasAuthority anno) throws Throwable {
        return Flux.deferContextual(c -> {
            ServicePrincipal principal = c.getOrDefault(ServicePrincipal.class,
                    ServicePrincipal.defaultWithAccess(anno.value()));

            if (!principal.hasAuthority(anno.value()))
                return Flux.error(() -> new Unauthorized("Unauthorized service call."));

            try {
                return (Flux<?>) jp.proceed();
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        });
    }
}
