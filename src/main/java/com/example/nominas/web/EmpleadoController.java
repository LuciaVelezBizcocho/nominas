package com.example.nominas.web;

import jakarta.validation.Valid;
import com.example.nominas.dto.EmpleadoDTO;
import com.example.nominas.exception.EmpleadoDuplicadoException;
import com.example.nominas.service.EmpleadoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador MVC: recibe las peticiones de las vistas Thymeleaf, llama al
 * servicio y devuelve el nombre de la vista.
 */
@Controller
public class EmpleadoController {

    private final EmpleadoService service;

    public EmpleadoController(EmpleadoService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/empleados")
    public String listar(Model model) {
        model.addAttribute("empleados", service.listar());
        return "empleados";
    }

    @GetMapping("/empleados/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("empleado", new EmpleadoDTO());
        model.addAttribute("modoEdicion", false);
        return "formulario";
    }

    @PostMapping("/empleados")
    public String crear(@Valid @ModelAttribute("empleado") EmpleadoDTO empleado,
                        BindingResult result, Model model, RedirectAttributes redirect) {
        model.addAttribute("modoEdicion", false);
        if (result.hasErrors()) {
            return "formulario";
        }
        try {
            service.crear(empleado);
        } catch (EmpleadoDuplicadoException ex) {
            result.rejectValue("dni", "duplicado", ex.getMessage());
            return "formulario";
        }
        redirect.addFlashAttribute("info", "Empleado creado correctamente.");
        return "redirect:/empleados";
    }

    @GetMapping("/empleados/{dni}/editar")
    public String editar(@PathVariable String dni, Model model) {
        model.addAttribute("empleado", service.obtener(dni));
        model.addAttribute("modoEdicion", true);
        return "formulario";
    }

    @PostMapping("/empleados/{dni}")
    public String actualizar(@PathVariable String dni,
                             @Valid @ModelAttribute("empleado") EmpleadoDTO empleado,
                             BindingResult result, Model model, RedirectAttributes redirect) {
        empleado.setDni(dni);
        if (result.hasErrors()) {
            model.addAttribute("modoEdicion", true);
            return "formulario";
        }
        service.actualizar(dni, empleado);
        redirect.addFlashAttribute("info", "Empleado actualizado correctamente.");
        return "redirect:/empleados";
    }

    @GetMapping("/empleados/buscar")
    public String buscar(@RequestParam(required = false) String nombre,
                         @RequestParam(required = false) String dni,
                         @RequestParam(required = false) String sexo,
                         @RequestParam(required = false) Integer categoria,
                         @RequestParam(required = false) Integer anyos,
                         @RequestParam(defaultValue = "false") boolean buscado,
                         Model model) {
        model.addAttribute("nombre", nombre);
        model.addAttribute("dni", dni);
        model.addAttribute("sexo", sexo);
        model.addAttribute("categoria", categoria);
        model.addAttribute("anyos", anyos);
        model.addAttribute("buscado", buscado);
        if (buscado) {
            model.addAttribute("resultados", service.buscar(nombre, dni, sexo, categoria, anyos));
        }
        return "buscar";
    }

    @GetMapping("/salario")
    public String salario(@RequestParam(required = false) String dni, Model model) {
        if (dni != null && !dni.isBlank()) {
            String dniLimpio = dni.trim();
            model.addAttribute("dni", dniLimpio);
            model.addAttribute("sueldo", service.obtenerSueldo(dniLimpio));
        }
        return "salario";
    }
}