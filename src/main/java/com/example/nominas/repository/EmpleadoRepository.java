package com.example.nominas.repository;

import com.example.nominas.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Acceso a datos de empleados (sustituye al antiguo EmpleadoDAO).
 */
public interface EmpleadoRepository extends JpaRepository<Empleado, String> {

    List<Empleado> findAllByOrderByNombreAsc();

    /**
     * Búsqueda con filtros opcionales: los parámetros nulos no se tienen en cuenta.
     */
    @Query("""
            SELECT e FROM Empleado e
            WHERE (:nombre IS NULL OR LOWER(e.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')))
              AND (:dni IS NULL OR e.dni LIKE CONCAT('%', :dni, '%'))
              AND (:sexo IS NULL OR e.sexo = :sexo)
              AND (:categoria IS NULL OR e.categoria = :categoria)
              AND (:anyos IS NULL OR e.anyos = :anyos)
            ORDER BY e.nombre
            """)
    List<Empleado> buscar(@Param("nombre") String nombre,
                          @Param("dni") String dni,
                          @Param("sexo") String sexo,
                          @Param("categoria") Integer categoria,
                          @Param("anyos") Integer anyos);
}
