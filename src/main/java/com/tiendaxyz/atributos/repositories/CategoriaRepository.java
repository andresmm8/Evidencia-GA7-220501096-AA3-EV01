package com.tiendaxyz.atributos.repositories;

import com.tiendaxyz.atributos.models.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository <Categoria, Integer>{ 
    // Comprueba si existe una categoría con el nombre indicado
    boolean existsByNombreIgnoreCase(String nombre);

    // Comprueba si existe una categoría con el nombre indicado excluyendo su ID
    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Integer id);

}
