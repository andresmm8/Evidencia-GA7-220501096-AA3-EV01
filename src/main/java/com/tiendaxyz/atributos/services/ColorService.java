package com.tiendaxyz.atributos.services;

import org.springframework.stereotype.Service;
import java.util.List;
import com.tiendaxyz.atributos.models.Color;
import com.tiendaxyz.atributos.repositories.ColorRepository;

@Service
public class ColorService {

    // Declara el repositorio que utilizará el servicio
    private final ColorRepository colorRepository;

    public ColorService(ColorRepository colorRepository) {
        this.colorRepository = colorRepository;
    }

    // Obtiene todos los colores registrados
    public List<Color> listarColores() {
        return colorRepository.findAll();
    }

    // Crea un color nuevo
    public Color crearColor(Color nuevoColor) {

        // Obtiene el nombre y el código hexadecimal del color recibido
        String nombre = nuevoColor.getNombre();
        String codigoHex = nuevoColor.getCodigoHex();

        // Comprueba si ya existe un color con el mismo nombre
        if (colorRepository.existsByNombreIgnoreCase(nombre)) {
            throw new IllegalArgumentException("Ya existe un color con ese nombre");
        }

        // Comprueba si ya existe un color con el mismo código hexadecimal
        if (colorRepository.existsByCodigoHexIgnoreCase(codigoHex)) {
            throw new IllegalArgumentException("Ya existe un color con ese código hexadecimal");
        }

        // Convierte el código hexadecimal a mayúsculas
        nuevoColor.setCodigoHex(codigoHex.toUpperCase());

        // Almacena y devuelve el nuevo color
        return colorRepository.save(nuevoColor);
    }

    // Elimina un color por su identificador
    public void eliminarColor(Integer id) {

        // Comprueba si existe un color con el identificador indicado
        if (!colorRepository.existsById(id)) {
            throw new IllegalArgumentException("El color no existe");
        }

        // Elimina el color
        colorRepository.deleteById(id);
    }
}