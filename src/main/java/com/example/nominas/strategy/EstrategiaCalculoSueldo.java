package com.example.nominas.strategy;

import com.example.nominas.model.Empleado;

/**
 * Patrón Strategy: define cómo se calcula el sueldo de un empleado.
 */
public interface EstrategiaCalculoSueldo {

    int calcular(Empleado empleado);
}