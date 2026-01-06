package com.gaston.springboot.app.interceptor.springboot_interceptor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    
    @Autowired
    @Qualifier("timeInterceptor")
    private HandlerInterceptor timeInterceptor;
    
    @Override
    public void addInterceptors(@SuppressWarnings("null") InterceptorRegistry registry) {
        // registry.addInterceptor(timeInterceptor).addPathPatterns("/app/bar","/app/foo");
        //con doble asterisco se ejecutan en todas las rutas que tengan como base app , o se puede usar , /** para todas las rutas del controlador 
        registry.addInterceptor(timeInterceptor).addPathPatterns("/app/**");
        // registry.addInterceptor(timeInterceptor).excludePathPatterns("/app/bar","/app/foo");
        
    }
    
    //PROBAR QUE PASA SI NO PONGO QUALIFIER , SUPUESTAMENTE ERRRO PORQUE HANDLERINTER.. LA INTERFAZ SE APLICA A VARIAS IMPLEMENTEACIONES
    
}
