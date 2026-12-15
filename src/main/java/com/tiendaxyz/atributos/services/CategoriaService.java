package com.tiendaxyz.atributos.services;

import org.springframework.stereotype.Service;
import java.util.List;
import com.tiendaxyz.atributos.models.Categoria;
import com.tiendaxyz.atributos.repositories.CategoriaRepository;

@Service
public class CategoriaService {

    // Declara el repositorio que utilizará el servicio 
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    // Obtiene todas las categorías registradas
    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    // Crea una categoría nueva
    public Categoria crearCategoria(Categoria nuevaCategoria) {

        // Obtiene el nombre de la categoría recibida
        String nombre = nuevaCategoria.getNombre();

        // Comprueba si ya existe una categoría con el mismo nombre
        if (categoriaRepository.existsByNombreIgnoreCase(nombre)) {
            throw new IllegalArgumentException("Ya existe una categoría con ese nombre");
        }

        // Almacena y devuelve la nueva categoría
        return categoriaRepository.save(nuevaCategoria);
    }

    // Edita una categoría por su identificador
    public Categoria editarCategoria(Integer id, Categoria categoriaEditada) {

        // Obtiene la categoría que se desea editar
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("La categoría no existe"));

        // Obtiene el nuevo nombre
        String nombre = categoriaEditada.getNombre();

        // Comprueba si otra categoría tiene el mismo nombre
        if (categoriaRepository.existsByNombreIgnoreCaseAndIdNot(nombre, id)) {
            throw new IllegalArgumentException("Ya existe otra categoría con ese nombre");
        }

        // Modifica el nombre de la categoría existente
        categoria.setNombre(nombre);

        // Almacena y devuelve la categoría actualizada
        return categoriaRepository.save(categoria);
    }

    // Elimina una categoría por su identificador
    public void eliminarCategoria(Integer id) {

        // Comprueba si existe una categoría con el identificador indicado
        if (!categoriaRepository.existsById(id)) {
            throw new IllegalArgumentException("La categoría no existe");
        }

        // Elimina la categoría
        categoriaRepository.deleteById(id);
    }
}