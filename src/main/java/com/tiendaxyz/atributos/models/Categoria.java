package com.tiendaxyz.atributos.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity

// Nombre de la tabla en el gestor de BD
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    // Nombre de la columna en el gestor de BD
    @Column(name = "id_categoria")
    // Columna en Java
    private Integer id;

    // Validaciones de los nombres en Java
    @NotBlank(message = "El nombre de la categoría es obligatorio")
    @Size(max = 50, message = "El nombre no puede superar los 50 caracteres")
    @Pattern(regexp = "^[\\p{L} ]+$", message = "El nombre solo puede contener letras y espacios")

    // Nombre y restricciones de la columna en el gestor de BD
    @Column(name = "nombre_categoria", length = 50, nullable = false, unique = true)
    // Columna en Java
    private String nombre;

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

}
