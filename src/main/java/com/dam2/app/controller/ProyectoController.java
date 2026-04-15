package com.dam2.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dam2.app.dto.ProyectoDTO;
import com.dam2.app.dto.ProyectoInsertarDTO;
import com.dam2.app.model.Proyecto;
import com.dam2.app.service.ProyectoService;

@RestController
@RequestMapping("/api/proyectos")
public class ProyectoController {
	
	@Autowired
	private ProyectoService service;
	
	@PostMapping("/inserta")
	public Proyecto insert(@RequestBody ProyectoInsertarDTO dto) {
		return service.guardar(dto);
	}
	
	@GetMapping("/proyectos/sede/{id}")
	public List<ProyectoDTO> getProyectosPorSede(@PathVariable Integer id) {
	    List<Proyecto> proyectos = service.findBySedeId(id);
	    
	    // Mapeamos a Record DTO para evitar recursividad y datos innecesarios
	    List<ProyectoDTO> dtos = proyectos.stream()
	        .map(p -> new ProyectoDTO(p.getId(), p.getNombre(), p.getfInicio()))
	        .toList();
	        
	    return dtos;
	}

}
