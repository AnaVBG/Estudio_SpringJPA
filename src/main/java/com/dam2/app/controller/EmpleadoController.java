package com.dam2.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dam2.app.dto.EmpleadoDTO;
import com.dam2.app.service.EmpleadoService;

@RestController
@RequestMapping("/api/empleado")
public class EmpleadoController {
	
	@Autowired
	EmpleadoService service;
	
	// Responde a GET /api/empleados/departamento/{id}
    @GetMapping("/departamento/{id}")
    public List<EmpleadoDTO> getEmpleadosByDepartamento(@PathVariable("id") Integer id) {
        
        List<EmpleadoDTO> empleados = service.obtenerEmpleadosPorDepartamento(id);
        
        return empleados;
    }

}
