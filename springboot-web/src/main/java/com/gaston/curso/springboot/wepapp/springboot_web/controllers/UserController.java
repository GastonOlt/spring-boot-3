package com.gaston.curso.springboot.wepapp.springboot_web.controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.gaston.curso.springboot.wepapp.springboot_web.models.User;

@Controller
public class UserController {

    @GetMapping("/details")
    public String details(Model model){
        User user = new User("Gaston", "olt");
        user.setEmail("emailnuevo");
        model.addAttribute("title", "hola Mundo Spring Boot, usando model");
        model.addAttribute("user", user);

        return "details";
    }

    @GetMapping("/list")
    public String list(ModelMap model){
        // List<User> users = Arrays.asList(
        //                 new User("usuario1", "apellido1"),
        //                 new User("nombre 2","apellido 2","email@correro.c"), 
        //                 new User("nombre3","apelldio 3" ),
        //                 new User("usuario144", "apellido144","suus@mfkeowf.cp"),
        //                 new User("usuario155", "apellido5551"));
        // model.addAttribute("users",users);

        model.addAttribute("title","listado de usuarios !");
        return "list";
    }

    @ModelAttribute("users")
    public List<User> usersModel(){
        //  List<User> users = Arrays.asList(
        //                 new User("usuario1", "apellido1"),
        //                 new User("nombre 2","apellido 2","email@correro.c"), 
        //                 new User("nombre3","apelldio 3" ),
        //                 new User("usuario144", "apellido144","suus@mfkeowf.cp"),
        //                 new User("usuario155", "apellido5551"));
        // return users;

        return Arrays.asList(
            new User("usuario1", "apellido1"),
            new User("nombre 2","apellido 2","email@correro.c"), 
            new User("nombre3","apelldio 3" ),
            new User("usuario144", "apellido144","suus@mfkeowf.cp"),
            new User("usuario155", "apellido5551"));
    }

}
 