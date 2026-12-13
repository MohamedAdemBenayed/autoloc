package tn.esprit.autolocapi.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.autolocapi.service.*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        String methode = joinPoint.getSignature().getDeclaringType().getSimpleName()
                + "." + joinPoint.getSignature().getName();

        long debut = System.currentTimeMillis();
        Object resultat = joinPoint.proceed();
        long duree = System.currentTimeMillis() - debut;

        log.info("[PERFORMANCE] {} exécutée en {} ms", methode, duree);
        if (duree > SEUIL_MS) {
            log.warn("[PERFORMANCE] ATTENTION : {} a dépassé {} ms ({} ms)", methode, SEUIL_MS, duree);
        }
        return resultat;
    }
}
