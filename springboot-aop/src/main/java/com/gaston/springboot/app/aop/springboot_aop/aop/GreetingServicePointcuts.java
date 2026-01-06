package com.gaston.springboot.app.aop.springboot_aop.aop;

import org.aspectj.lang.annotation.Pointcut;

public class GreetingServicePointcuts {
    
    @Pointcut("execution(*  com.gaston.springboot.app.aop.springboot_aop.services.GreetingService.*(..))")
    public void greetingLoggerPointCut(){
    }
        
    @Pointcut("execution(*  com.gaston.springboot.app.aop.springboot_aop.services.GreetingService.*(..))")
    public void greetingFooLoggerPointCut(){
    }
}
