package com.example.nominas.repository;

import com.example.nominas.model.Nomina;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Acceso a datos de la tabla Nominas.
 */
public interface NominaRepository extends JpaRepository<Nomina, String> {
}
