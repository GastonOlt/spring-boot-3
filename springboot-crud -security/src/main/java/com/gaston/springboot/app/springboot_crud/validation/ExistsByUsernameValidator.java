package com.gaston.springboot.app.springboot_crud.validation;

import org.springframework.beans.factory.annotation.Autowired;

import com.gaston.springboot.app.springboot_crud.services.UserService;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ExistsByUsernameValidator  implements ConstraintValidator<ExistsByUsername,String>{

    @Autowired
    private UserService service;

   
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
          if(service == null) {
            return true; 
        }
        return !service.existsByUsername(value);
    }

}
