package com.gaston.curso.springboot.wepapp.springboot_web;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

//property source permite que el archivo personalizado de properties este disponible en la aplicacion
// y sources permite tener mas de un archivo 

//value y encoding es para que no de error al usar ñ y acentos en la api de postman 

@Configuration
@PropertySources({
    @PropertySource(value="classpath:values.properties",encoding ="UTF-8")
})
public class ValuesConfig {

}
