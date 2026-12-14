package com.example.nominas.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Datos de un empleado que se intercambian con las vistas y con la API REST.
 * Las anotaciones de validación sustituyen a la antigua DatosNoCorrectosException.
 */
public class EmpleadoDTO {

    @NotBlank(message = "El DNI es obligatorio")
    @Size(min = 9, max = 9, message = "El DNI debe tener 9 caracteres")
    private String dni;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 20, message = "El nombre debe tener entre 2 y 20 caracteres")
    private String nombre;

    @NotBlank(message = "El sexo es obligatorio")
    @Pattern(regexp = "[MFmf]", message = "El sexo debe ser M o F")
    private String sexo;

    @NotNull(message = "La categoría es obligatoria")
    @Min(value = 1, message = "La categoría debe estar entre 1 y 10")
    @Max(value = 10, message = "La categoría debe estar entre 1 y 10")
    private Integer categoria;

    @NotNull(message = "Los años trabajados son obligatorios")
    @Min(value = 0, message = "Los años trabajados no pueden ser menores que 0")
    private Integer anyos;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Sueldo calculado automáticamente")
    private Integer sueldo;

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public Integer getCategoria() { return categoria; }
    public void setCategoria(Integer categoria) { this.categoria = categoria; }

    public Integer getAnyos() { return anyos; }
    public void setAnyos(Integer anyos) { this.anyos = anyos; }

    public Integer getSueldo() { return sueldo; }
    public void setSueldo(Integer sueldo) { this.sueldo = sueldo; }
}