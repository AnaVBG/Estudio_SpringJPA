package com.dam2.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dam2.app.dto.DepartamentoUpdateDTO;
import com.dam2.app.service.DepartamentoService;

@RestController
@RequestMapping("/api/departamentos")
public class DepartamentoController {
	
	@Autowired
	private DepartamentoService service;
	
	@PutMapping("/{id}")
    public boolean update(@PathVariable Integer id, @RequestBody DepartamentoUpdateDTO dto) {
        service.actualizarDepartamento(id, dto);
        return true;
    }

}
