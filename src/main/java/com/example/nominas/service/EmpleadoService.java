package com.example.nominas.service;

import com.example.nominas.dto.EmpleadoDTO;
import com.example.nominas.exception.EmpleadoDuplicadoException;
import com.example.nominas.exception.EmpleadoNoEncontradoException;
import com.example.nominas.model.Empleado;
import com.example.nominas.model.Nomina;
import com.example.nominas.repository.EmpleadoRepository;
import com.example.nominas.repository.NominaRepository;
import com.example.nominas.strategy.EstrategiaCalculoSueldo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Lógica de negocio de empleados y nóminas. El sueldo es un campo calculado:
 * se recalcula con la estrategia cada vez que se crea o modifica un empleado.
 */
@Service
public class EmpleadoService {

    private final EmpleadoRepository empleados;
    private final NominaRepository nominas;
    private final EstrategiaCalculoSueldo estrategia;

    public EmpleadoService(EmpleadoRepository empleados,
                           NominaRepository nominas,
                           EstrategiaCalculoSueldo estrategia) {
        this.empleados = empleados;
        this.nominas = nominas;
        this.estrategia = estrategia;
    }

    @Transactional(readOnly = true)
    public List<EmpleadoDTO> listar() {
        Map<String, Integer> sueldos = sueldos();
        return empleados.findAllByOrderByNombreAsc().stream()
                .map(e -> aDTO(e, sueldos.get(e.getDni())))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<EmpleadoDTO> buscar(String nombre, String dni, String sexo,
                                    Integer categoria, Integer anyos) {
        Map<String, Integer> sueldos = sueldos();
        String sexoNormalizado = vacioANull(sexo) == null ? null : sexo.trim().toUpperCase();
        return empleados.buscar(vacioANull(nombre), vacioANull(dni), sexoNormalizado, categoria, anyos)
                .stream()
                .map(e -> aDTO(e, sueldos.get(e.getDni())))
                .toList();
    }

    @Transactional(readOnly = true)
    public EmpleadoDTO obtener(String dni) {
        Empleado e = empleados.findById(dni)
                .orElseThrow(() -> new EmpleadoNoEncontradoException(dni));
        return aDTO(e, obtenerSueldo(dni));
    }

    /** Devuelve el sueldo guardado o null si no existe. */
    @Transactional(readOnly = true)
    public Integer obtenerSueldo(String dni) {
        return nominas.findById(dni).map(Nomina::getSueldo).orElse(null);
    }

    @Transactional
    public EmpleadoDTO crear(EmpleadoDTO dto) {
        String dni = dto.getDni().trim();
        if (empleados.existsById(dni)) {
            throw new EmpleadoDuplicadoException(dni);
        }
        Empleado e = new Empleado(dni, dto.getNombre().trim(),
                dto.getSexo().trim().toUpperCase(), dto.getCategoria(), dto.getAnyos());
        empleados.save(e);
        return aDTO(e, guardarSueldo(e));
    }

    @Transactional
    public EmpleadoDTO actualizar(String dni, EmpleadoDTO dto) {
        Empleado e = empleados.findById(dni)
                .orElseThrow(() -> new EmpleadoNoEncontradoException(dni));
        e.setNombre(dto.getNombre().trim());
        e.setSexo(dto.getSexo().trim().toUpperCase());
        e.setCategoria(dto.getCategoria());
        e.setAnyos(dto.getAnyos());
        empleados.save(e);
        return aDTO(e, guardarSueldo(e));
    }

    @Transactional
    public void eliminar(String dni) {
        Empleado e = empleados.findById(dni)
                .orElseThrow(() -> new EmpleadoNoEncontradoException(dni));
        nominas.deleteById(dni);
        empleados.delete(e);
    }

    private int guardarSueldo(Empleado e) {
        int sueldo = estrategia.calcular(e);
        nominas.save(new Nomina(e.getDni(), sueldo));
        return sueldo;
    }

    private Map<String, Integer> sueldos() {
        return nominas.findAll().stream()
                .collect(Collectors.toMap(Nomina::getDni, Nomina::getSueldo));
    }

    private String vacioANull(String s) {
        return (s == null || s.isBlank()) ? null : s.trim();
    }

    private EmpleadoDTO aDTO(Empleado e, Integer sueldo) {
        EmpleadoDTO dto = new EmpleadoDTO();
        dto.setDni(e.getDni());
        dto.setNombre(e.getNombre());
        dto.setSexo(e.getSexo());
        dto.setCategoria(e.getCategoria());
        dto.setAnyos(e.getAnyos());
        dto.setSueldo(sueldo);
        return dto;
    }
}