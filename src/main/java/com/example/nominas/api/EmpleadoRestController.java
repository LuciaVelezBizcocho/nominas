package com.example.nominas.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.example.nominas.dto.EmpleadoDTO;
import com.example.nominas.exception.EmpleadoNoEncontradoException;
import com.example.nominas.service.EmpleadoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * API REST de empleados: devuelve y recibe JSON.
 */
@RestController
@RequestMapping("/api/empleados")
@Tag(name = "Empleados", description = "Consulta y gestión de empleados y sus sueldos")
public class EmpleadoRestController {

    private final EmpleadoService service;

    public EmpleadoRestController(EmpleadoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lista todos los empleados ordenados por nombre")
    public List<EmpleadoDTO> listar() {
        return service.listar();
    }

    @GetMapping("/buscar")
    @Operation(summary = "Busca empleados por cualquier combinación de filtros")
    public List<EmpleadoDTO> buscar(@RequestParam(required = false) String nombre,
                                    @RequestParam(required = false) String dni,
                                    @RequestParam(required = false) String sexo,
                                    @RequestParam(required = false) Integer categoria,
                                    @RequestParam(required = false) Integer anyos) {
        return service.buscar(nombre, dni, sexo, categoria, anyos);
    }

    @GetMapping("/{dni}")
    @Operation(summary = "Obtiene un empleado por su DNI")
    public EmpleadoDTO obtener(@PathVariable String dni) {
        return service.obtener(dni);
    }

    @GetMapping("/{dni}/sueldo")
    @Operation(summary = "Obtiene el sueldo de un empleado")
    public SueldoRespuesta sueldo(@PathVariable String dni) {
        Integer sueldo = service.obtenerSueldo(dni);
        if (sueldo == null) {
            throw new EmpleadoNoEncontradoException(dni);
        }
        return new SueldoRespuesta(dni, sueldo);
    }

    @PostMapping
    @Operation(summary = "Crea un empleado; el sueldo se calcula automáticamente")
    public ResponseEntity<EmpleadoDTO> crear(@Valid @RequestBody EmpleadoDTO dto) {
        EmpleadoDTO creado = service.crear(dto);
        URI ubicacion = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{dni}").buildAndExpand(creado.getDni()).toUri();
        return ResponseEntity.created(ubicacion).body(creado);
    }

    @PutMapping("/{dni}")
    @Operation(summary = "Modifica un empleado y recalcula su sueldo")
    public EmpleadoDTO actualizar(@PathVariable String dni, @Valid @RequestBody EmpleadoDTO dto) {
        return service.actualizar(dni, dto);
    }

    @DeleteMapping("/{dni}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Elimina un empleado y su sueldo")
    public void eliminar(@PathVariable String dni) {
        service.eliminar(dni);
    }

    /** Respuesta JSON de la consulta de sueldo. */
    public record SueldoRespuesta(String dni, int sueldo) {
    }
}