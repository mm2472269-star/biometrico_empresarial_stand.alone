package com.empresa.biometrico.controller;

import com.empresa.biometrico.model.Empleado;
import com.empresa.biometrico.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/empleados")
public class EmpleadoController {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    // Guardar empleado
    @PostMapping
    public Empleado guardarEmpleado(@RequestBody Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    // Listar empleados
    @GetMapping
    public List<Empleado> listarEmpleados() {
        return empleadoRepository.findAll();
    }
}