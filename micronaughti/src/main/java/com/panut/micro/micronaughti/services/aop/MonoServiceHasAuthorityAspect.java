package com.panut.micro.micronaughti.services.aop;


import com.panut.micro.micronaughti.exception.Unauthorized;
import com.panut.micro.micronaughti.services.aop.anno.MonoServiceHasAuthority;
import com.panut.micro.micronaughti.services.signature.principal.ServicePrincipal;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import reactor.core.publisher.Mono;

@Aspect
public class MonoServiceHasAuthorityAspect {


    @Around("@annotation(anno)")
    public Object aspectThisBitch(ProceedingJoinPoint jp,
                                       MonoServiceHasAuthority anno) throws Throwable {
        return Mono.deferContextual(c -> {
            ServicePrincipal principal = c.get(ServicePrincipal.class);

            if (principal.hasAuthority(anno.value()))
                return Mono.error(() -> new Unauthorized("Unauthorized service call."));

            try {
                return (Mono<?>) jp.proceed();
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        });
    }
}
