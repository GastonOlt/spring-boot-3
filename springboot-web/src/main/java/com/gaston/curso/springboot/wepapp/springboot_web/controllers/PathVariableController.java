package com.gaston.curso.springboot.wepapp.springboot_web.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gaston.curso.springboot.wepapp.springboot_web.models.User;
import com.gaston.curso.springboot.wepapp.springboot_web.models.dto.ParamDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/var")
public class PathVariableController {

    @Value("${config.username}")
    private String username;
   /*  @Value("${config.message}")
    private String message; */
    @Value("${config.listOfValues}")
    private List<String> listOfValues;
    @Value("${loqe.code}")
    private int code;

    @Value("#{'${config.listOfValues}'.split(',')}")
    private List<String> valueList;

    @Value("#{'${config.listOfValues}'.toUpperCase()}")
    private String valueString;

    @Value("#{${config.valuesMap}}")
    private Map<String,Object> valuesMap;
    
    @Value("#{${config.valuesMap}.product}")
    private String product;
    
    @Value("#{${config.valuesMap}.price}")
    private Long price;

    @Autowired
    private Environment environment;

    @GetMapping("/baz/{message}")
    public ParamDto vas(@PathVariable String message){

        ParamDto param = new ParamDto();
        param.setMessage(message);

        return param;
    }

    @GetMapping("mix/{id}/{product}")
    public Map<String,Object> PathMix(@PathVariable String product , @PathVariable Long id) {

        Map<String , Object> listado = new HashMap<>();
        listado.put("id",id);
        listado.put("producto", product);
        
        return listado;
    }
    
    @PostMapping("create")
    public User create(@RequestBody User user) {

        user.setName(user.getName().toUpperCase());
    
        return user;
    }

    @GetMapping("/values")
    public Map<String,Object> values(@Value("${config.message}") String message){
        Map<String,Object> values = new HashMap<>();

        Long code2 = environment.getProperty("loqe.code", Long.class);
        
        values.put("code", code);
        values.put("code2",code2);
        values.put("code3", environment.getProperty("loqe.code",Long.class));
        values.put("username", username);
        values.put("message", message);
        values.put("message2",environment.getProperty("config.message"));
        values.put("listOfValues", listOfValues);
        values.put("valuesString", valueString);
        values.put("valuesList", valueList);
        values.put("valuesMap",valuesMap); 
        values.put("product",product); 
        values.put("price",price); 

        return values;
    }
    
}
  