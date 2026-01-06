package com.gaston.springboot.app.springboot_crud.validation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.gaston.springboot.app.springboot_crud.services.ProductService;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

@Component 
public class isExistsDbValidation implements ConstraintValidator<isExistsDb, String> {

    @Autowired
    private ProductService service;
   
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(service == null) {
            return true; 
        }
        return !service.existsBySku(value);
    }

}
