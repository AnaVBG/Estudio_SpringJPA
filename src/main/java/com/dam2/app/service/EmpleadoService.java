package com.dam2.app.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dam2.app.dto.EmpleadoDTO;
import com.dam2.app.model.Empleado;
import com.dam2.app.repo.EmpleadoRepository;

@Service
public class EmpleadoService {

	EmpleadoRepository empleadoRepo;

	public EmpleadoService(EmpleadoRepository empleadoRepo) {
		super();
		this.empleadoRepo = empleadoRepo;
		//Pruebas
	}
	
	public List<Empleado> findEmpleadoPorNombre(String nombre){
		return empleadoRepo.findByNombreStartingWith(nombre);
	}
	
	public List<Empleado> findEmpleadoPorCategoriaYSueldo(String categoria, BigDecimal sueldo){
		return empleadoRepo.findByCategoriaAndSueldoMinimo(categoria, sueldo);
	}
	
	// El readOnly: Le dice a Spring y a Hibernate que en ese método SOLO vas a leer datos 
	// (SELECT) y que no vas a modificar, insertar ni borrar nada.
	@Transactional(readOnly = true)
    public List<EmpleadoDTO> obtenerEmpleadosPorDepartamento(Integer idDepartamento) {
        
        // 1. Buscamos los empleados
        List<Empleado> empleados = empleadoRepo.findByDpto_Id(idDepartamento);
        
        // 2. Mapeamos la lista de Entidades a una lista de Records (DTOs)
        return empleados.stream()
                .map(e -> new EmpleadoDTO(e.getDni(), e.getNombre()))
                .toList();
    }
	
}
