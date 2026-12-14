package com.example.nominas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad que guarda el sueldo calculado de un empleado (tabla Nominas).
 */
@Entity
@Table(name = "Nominas")
public class Nomina {

    @Id
    @Column(name = "dni", length = 9)
    private String dni;

    @Column(name = "sueldo")
    private int sueldo;

    public Nomina() {
    }

    public Nomina(String dni, int sueldo) {
        this.dni = dni;
        this.sueldo = sueldo;
    }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public int getSueldo() { return sueldo; }
    public void setSueldo(int sueldo) { this.sueldo = sueldo; }
}