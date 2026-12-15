package com.tiendaxyz.atributos.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

@Entity
// Nombre de la tabla en el gestor de BD
@Table(name = "colores")
public class Color {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    // Nombre de la columna en el gestor de BD
    @Column(name = "id_color")
    // Columna en Java
    private Integer id;

    // Validaciones de los nombres en Java
    @NotBlank(message = "El nombre del color es obligatorio")
    @Size(max = 50, message = "El nombre no puede superar los 50 caracteres")
    @Pattern(regexp = "^[\\p{L} ]+$", message = "El nombre solo puede contener letras y espacios")

    // Nombre y restricciones de la columna en el gestor de BD
    @Column(name = "nombre_color", length = 50, nullable = false, unique = true)
    private String nombre;

    // Validaciones de los códigos en Java
    @NotBlank(message = "El código hexadecimal es obligatorio")
    @Pattern(regexp = "^#[0-9A-Fa-f]{6}$", message = "El código hexadecimal debe tener el formato #RRGGBB")

    // Nombre y restricciones de la columna en el gestor de BD
    @Column(name = "codigo_hex", length = 7, nullable = false, unique = true)
    private String codigoHex;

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

    public String getCodigoHex() {
        return codigoHex;
    }

    public void setCodigoHex(String codigoHex) {
        this.codigoHex = codigoHex;
    }

}
