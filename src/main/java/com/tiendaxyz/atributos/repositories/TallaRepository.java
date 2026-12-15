package com.tiendaxyz.atributos.repositories;

import com.tiendaxyz.atributos.models.Talla;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TallaRepository extends JpaRepository<Talla, Integer> {
    // Comprueba si existe una talla con el nombre indicado
    boolean existsByNombreIgnoreCase(String nombre);

}
