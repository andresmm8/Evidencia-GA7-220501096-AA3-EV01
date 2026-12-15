package com.tiendaxyz.atributos.controllers;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.tiendaxyz.atributos.models.Categoria;
import com.tiendaxyz.atributos.services.CategoriaService;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    // Declara el servicio que utilizará el controlador
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    // Responde las solicitudes de listado de categorías
    @GetMapping
    public List<Categoria> listarCategorias() {
        return categoriaService.listarCategorias();
    }

    // Responde las solicitudes de creación de categorías
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Categoria crearCategoria(@Valid @RequestBody Categoria nuevaCategoria) {
        return categoriaService.crearCategoria(nuevaCategoria);
    }

    // Responde las solicitudes de edición de categorías
    @PutMapping("/{id}")
    public Categoria editarCategoria(@PathVariable("id") Integer id,
            @Valid @RequestBody Categoria categoriaEditada) {
        return categoriaService.editarCategoria(id, categoriaEditada);
    }

    // Responde las solicitudes de eliminación de categorías
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarCategoria(@PathVariable("id") Integer id) {
        categoriaService.eliminarCategoria(id);
    }
}