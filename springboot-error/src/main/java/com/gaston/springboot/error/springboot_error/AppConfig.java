package com.gaston.springboot.error.springboot_error;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.gaston.springboot.error.springboot_error.models.domain.User;

@Configuration
public class AppConfig {

    @Bean
    List<User> show(){
        List<User> users = new ArrayList<>();
        users.add(new User(1L,"pepe","gonzales"));
        users.add(new User(2L,"nombre 2","apellido 2"));
        users.add(new User(3L,"nombre 3","apellido 3"));
        users.add(new User(4L,"juan","Perez"));

        return users;
    }

}
