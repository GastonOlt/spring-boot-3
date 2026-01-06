package com.gaston.springboot.app.springboot_crud.validation;

import org.springframework.util.StringUtils;

import jakarta.validation.ConstraintValidator;

public class RequiredValidation implements ConstraintValidator<IsRequired, String> {

    @Override
    public boolean isValid(String value, jakarta.validation.ConstraintValidatorContext context) {
        // return (value != null && !value.isEmpty() && !value.isBlank());
        return  StringUtils.hasText(value);
        // las dos lineas anteriores son equivalentes, pero la segunda es mas legible y entendible
        // y ademas es la que se recomienda usar en la documentacion de spring
    }
    //todo esto en conjunto con la clase IsRequired es para validar que el campo no sea nulo, vacio o solo contenga espacios en blanco
    //si el campo es nulo, vacio o solo contiene espacios en blanco, se lanza una excepcion de validacion
    // basicamente seria como usar la anotacion @NotEmpty pero con un mensaje personalizado
}
