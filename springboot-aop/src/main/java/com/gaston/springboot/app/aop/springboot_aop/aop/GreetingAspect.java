package com.gaston.springboot.app.aop.springboot_aop.aop;


import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(1)
@Aspect
@Component
public class GreetingAspect {

    private org.slf4j.Logger logger = LoggerFactory.getLogger(this.getClass());

    //con * es comofin para decirle que es cualquiera como por ej al principio es cualquier tipo de valor del metodo osea cualquier tipo de valor de retorno
    // y el * despues de la interfaz Greet.. dice que para cualquier metodo que esa interfaz implemente , (..) = culquier argumento 
    // tambien puede usarse * para decir que cualquier clase o interfaz dentro del paquete 
    // los .. = cualquier package subpackage dentro del principal 

    // @Before("execution(*  .*.*(..))")
    // @Before("execution(*  com.gaston.springboot.app.aop.springboot_aop..*.*(..))")

    @Before("GreetingServicePointcuts.greetingLoggerPointCut()")
    public void loggerBefore(JoinPoint joinPoint){

        String method = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());
        // String args =joinPoint.getArgs().toString(); no funcionaria 
        logger.info("Antes "+method+" con los argumentos "+args);
    }

    //se ejecuta siempre , si lanza excepcion o no 
    @After("GreetingServicePointcuts.greetingLoggerPointCut()")
    public void loggerAfter(JoinPoint joinPoint){

        String method = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());
        logger.info("Despues @After clase original "+method+" con los argumentos "+args);
    }

    // se ejecuta si el metodo se ejecuto correctamente , si dio error no se ejecuta
    @AfterReturning("GreetingServicePointcuts.greetingLoggerPointCut()")
    public void loggerAfterReturning(JoinPoint joinPoint){

        String method = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());
        logger.info("Despues de retornar @AfterReturning "+method+" con los argumentos "+args);
    }

    // se ejecuta si el metodo da error
    @AfterThrowing("GreetingServicePointcuts.greetingLoggerPointCut()")
    public void loggerAfterThrowing(JoinPoint joinPoint){

        String method = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());
        logger.info("Despues de lanzar una excepcion"+method+" con los argumentos "+args);
    }

    @Around("GreetingServicePointcuts.greetingLoggerPointCut()")
    public Object loggerAround(ProceedingJoinPoint joinPoint)throws Throwable{
        String method = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());

        Object result = null;
        try {
            logger.info("Around before , el metodo "+method+"() con los parametros "+args);
            result = joinPoint.proceed();
            logger.info("Around after , el metodo "+method+"() retorna los resultados "+result);
            return result;
        } catch (Exception e) {
            logger.error("Around , error en la llamada del metodo "+method+"()");
            return e;
        }
    }
    
}
