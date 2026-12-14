package com.example.nominas.exception;

/**
 * Se lanza al intentar crear un empleado con un DNI que ya existe.
 */
public class EmpleadoDuplicadoException extends RuntimeException {

    public EmpleadoDuplicadoException(String dni) {
        super("Ya existe un empleado con DNI " + dni);
    }
}