package com.tiendaxyz.atributos.services;

import org.springframework.stereotype.Service;
import java.util.List;
import com.tiendaxyz.atributos.models.Talla;
import com.tiendaxyz.atributos.repositories.TallaRepository;

@Service
public class TallaService {
    // Declara el repositorio que utilizará el servicio
    private final TallaRepository tallaRepository;

    public TallaService(TallaRepository tallaRepository) {
        this.tallaRepository = tallaRepository;
    }

    // Obtiene todas las tallas registradas
    public List<Talla> listarTallas() {
        return tallaRepository.findAll();
    }

    // Crea una talla nueva
    public Talla crearTalla(Talla nuevaTalla) {

        // Obtiene el nombre de la talla recibida
        String nombre = nuevaTalla.getNombre();

        // Comprueba si ya existe una talla con el mismo nombre
        if (tallaRepository.existsByNombreIgnoreCase(nombre)) {
            throw new IllegalArgumentException("Ya existe una talla con ese nombre");
        }
        // Almacena y devuelve la nueva talla
        return tallaRepository.save(nuevaTalla);
    }

    // Elimina una talla por su identificador
    public void eliminarTalla(Integer id) {

        // Comprueba si existe una talla con el identificador indicado
        if (!tallaRepository.existsById(id)) {
            throw new IllegalArgumentException("La talla no existe");
        }

        // Elimina la talla
        tallaRepository.deleteById(id);
    }

}
