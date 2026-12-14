package com.example.nominas.api;

import com.example.nominas.exception.EmpleadoDuplicadoException;
import com.example.nominas.exception.EmpleadoNoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Convierte los errores de la API en respuestas JSON (ProblemDetail).
 */
@RestControllerAdvice(basePackages = "com.example.nominas.api")
public class ApiExceptionHandler {

    @ExceptionHandler(EmpleadoNoEncontradoException.class)
    public ProblemDetail noEncontrado(EmpleadoNoEncontradoException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(EmpleadoDuplicadoException.class)
    public ProblemDetail duplicado(EmpleadoDuplicadoException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail validacion(MethodArgumentNotValidException ex) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "Los datos enviados no son válidos");
        Map<String, String> errores = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(f -> errores.put(f.getField(), f.getDefaultMessage()));
        problema.setProperty("errores", errores);
        return problema;
    }
}