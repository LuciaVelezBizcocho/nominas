package com.example.nominas.exception;

/**
 * Se lanza cuando no existe el empleado (o su sueldo) para un DNI.
 */
public class EmpleadoNoEncontradoException extends RuntimeException {

    public EmpleadoNoEncontradoException(String dni) {
        super("No se ha encontrado ningún empleado o sueldo con DNI " + dni);
    }
}