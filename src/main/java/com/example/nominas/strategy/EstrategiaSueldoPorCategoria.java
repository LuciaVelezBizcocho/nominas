package com.example.nominas.strategy;

import com.example.nominas.model.Empleado;
import org.springframework.stereotype.Component;

/**
 * Estrategia concreta: sueldo base según la categoría más 5000 por año trabajado.
 * Al ser un bean de Spring, se inyecta donde se necesite.
 */
@Component
public class EstrategiaSueldoPorCategoria implements EstrategiaCalculoSueldo {

    private static final int[] SUELDO_BASE = {
            50000, 70000, 90000, 110000, 130000,
            150000, 170000, 190000, 210000, 230000
    };

    private static final int PLUS_POR_ANYO = 5000;

    @Override
    public int calcular(Empleado empleado) {
        return SUELDO_BASE[empleado.getCategoria() - 1] + empleado.getAnyos() * PLUS_POR_ANYO;
    }
}