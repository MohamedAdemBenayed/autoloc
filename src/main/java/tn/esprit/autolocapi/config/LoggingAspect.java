package tn.esprit.autolocapi.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* tn.esprit.autolocapi.service.*.*(..))")
    public void logAvant(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().getDeclaringType().getSimpleName()
                + "." + joinPoint.getSignature().getName();
        log.info("[LOGGING] Appel de la méthode : {} | Paramètres : {}",
                methode, Arrays.toString(joinPoint.getArgs()));
    }

    @After("execution(* tn.esprit.autolocapi.service.*.*(..))")
    public void logApres(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().getDeclaringType().getSimpleName()
                + "." + joinPoint.getSignature().getName();
        log.info("[LOGGING] Fin d'exécution de la méthode : {}", methode);
    }
}
