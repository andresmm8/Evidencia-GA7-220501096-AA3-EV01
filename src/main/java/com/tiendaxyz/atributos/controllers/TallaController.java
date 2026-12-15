package com.tiendaxyz.atributos.controllers;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.tiendaxyz.atributos.models.Talla;
import com.tiendaxyz.atributos.services.TallaService;

@RestController
@RequestMapping("/api/tallas")
public class TallaController {

    // Declara el servicio que utilizará el controlador
    private final TallaService tallaService;

    public TallaController(TallaService tallaService) {
        this.tallaService = tallaService;
    }

    // Responde las solicitudes de listado de tallas
    @GetMapping
    public List<Talla> listarTallas() {
        return tallaService.listarTallas();
    }

    // Responde las solicitudes de creación de tallas
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Talla crearTalla(@Valid @RequestBody Talla nuevaTalla) {
        return tallaService.crearTalla(nuevaTalla);
    }

    // Responde las solicitudes de eliminación de tallas
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarTalla(@PathVariable("id") Integer id) {
        tallaService.eliminarTalla(id);
    }
}