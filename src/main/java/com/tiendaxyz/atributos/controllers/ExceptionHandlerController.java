package com.tiendaxyz.atributos.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class ExceptionHandlerController {

    // Gestiona los errores producidos por las reglas de negocio
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String gestionarError(IllegalArgumentException ex) {
        return ex.getMessage();
    }
}