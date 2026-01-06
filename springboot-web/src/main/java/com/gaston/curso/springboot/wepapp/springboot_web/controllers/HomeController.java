package com.gaston.curso.springboot.wepapp.springboot_web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    //clase 38 , seccion 2
    @GetMapping({"","/","home"})
    public String Home(){

        return "forward:/details";
       // return "redirect:/details";
    }
}
