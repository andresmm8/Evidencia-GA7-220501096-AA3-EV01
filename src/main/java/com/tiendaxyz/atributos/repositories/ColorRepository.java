package com.tiendaxyz.atributos.repositories;

import com.tiendaxyz.atributos.models.Color;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ColorRepository extends JpaRepository<Color, Integer> {
    // Comprueba si existe un color con el nombre indicado
    boolean existsByNombreIgnoreCase(String nombre);

    // Comprueba si existe un color con el código hexadecimal indicado
    boolean existsByCodigoHexIgnoreCase(String codigoHex);
}
