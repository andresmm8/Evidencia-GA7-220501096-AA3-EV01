package com.tiendaxyz.atributos.controllers;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.tiendaxyz.atributos.models.Color;
import com.tiendaxyz.atributos.services.ColorService;

@RestController
@RequestMapping("/api/colores")
public class ColorController {

    // Declara el servicio que utilizará el controlador
    private final ColorService colorService;

    public ColorController(ColorService colorService) {
        this.colorService = colorService;
    }

    // Responde las solicitudes de listado de colores
    @GetMapping
    public List<Color> listarColores() {
        return colorService.listarColores();
    }

    // Responde las solicitudes de creación de colores
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Color crearColor(@Valid @RequestBody Color nuevoColor) {
        return colorService.crearColor(nuevoColor);
    }

    // Responde las solicitudes de eliminación de colores
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarColor(@PathVariable("id") Integer id) {
        colorService.eliminarColor(id);
    }
}