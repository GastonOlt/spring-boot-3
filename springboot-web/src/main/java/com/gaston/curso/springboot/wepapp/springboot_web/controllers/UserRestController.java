package com.gaston.curso.springboot.wepapp.springboot_web.controllers;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gaston.curso.springboot.wepapp.springboot_web.models.User;
import com.gaston.curso.springboot.wepapp.springboot_web.models.dto.UserDto;


@RestController
@RequestMapping("/api")
public class UserRestController {

    @GetMapping("/details")
    public UserDto details(){
        
        User user = new User("Gaston", "olt");
        UserDto userDto = new UserDto();
        userDto.setUser(user);
        userDto.setTitle("hola Mundo Spring Boot, Ya no usando model");    

        return userDto ; 
    }

    @GetMapping("/list")
    public List<User> list(){
        User user = new User("nombre 1", "apellido 1");
        User user2 = new User("nombre 2", "apellido 2");
        User user3 = new User("nombre 3", "apellido 3");

        List<User> users = Arrays.asList(user,user2,user3);
        // List<User> users = new ArrayList<>();
        // users.add(user);
        // users.add(user2);
        // users.add(user3);

        return users;
    }

    @GetMapping("/details-Map")
    public  Map<String , Object> detailsMap(){
        User user = new User("Gaston", "olt");
        Map<String , Object> body = new HashMap<>();

        body.put("title", "hola Mundo Spring Boot, Ya no usando model"); 
        body.put("user",user);

        return body ; 
    }

}
 