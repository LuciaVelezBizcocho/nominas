package com.example.nominas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad que representa un empleado (tabla Empleados).
 */
@Entity
@Table(name = "Empleados")
public class Empleado {

    @Id
    @Column(name = "dni", length = 9)
    private String dni;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "sexo")
    private String sexo;

    @Column(name = "categoria")
    private int categoria;

    @Column(name = "anyos")
    private int anyos;

    public Empleado() {
    }

    public Empleado(String dni, String nombre, String sexo, int categoria, int anyos) {
        this.dni = dni;
        this.nombre = nombre;
        this.sexo = sexo;
        this.categoria = categoria;
        this.anyos = anyos;
    }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public int getCategoria() { return categoria; }
    public void setCategoria(int categoria) { this.categoria = categoria; }

    public int getAnyos() { return anyos; }
    public void setAnyos(int anyos) { this.anyos = anyos; }
}