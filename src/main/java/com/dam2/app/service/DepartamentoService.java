package com.dam2.app.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.dam2.app.dto.DepartamentoUpdateDTO;
import com.dam2.app.model.Departamento;
import com.dam2.app.model.Sede;
import com.dam2.app.repo.DepartamentoRepository;
import com.dam2.app.repo.SedeRepository;

@Service
public class DepartamentoService {

	DepartamentoRepository deptoRepo;
	SedeRepository sedeRepo;
	
	public DepartamentoService(DepartamentoRepository deptoRepo, SedeRepository sedeRepo) {
		super();
		this.deptoRepo = deptoRepo; 
		this.sedeRepo = sedeRepo;
	}

	public List<Departamento> dptoPorIdSede(Integer id){
		return deptoRepo.findBySedeId(id);
	}
	
	public boolean cambiarCategoriaEmpleadosDepartamento(String categoria, Integer id) {
		return deptoRepo.cambiarCategoriaDepto(categoria, id);
	}
	
	@Transactional
    public void actualizarDepartamento(Integer idDepto, DepartamentoUpdateDTO dto) {
        // 1. Buscamos el departamento que queremos modificar
        Departamento depto = deptoRepo.findById(idDepto)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Departamento no encontrado"));

        // 2. Modificamos el nombre si viene en el DTO
        if (dto.nombre() != null) {
            depto.setNombre(dto.nombre());
        }

        // 3. Cambiamos la sede si el ID es distinto
        if (dto.idSede() != null) {
            Sede nuevaSede = sedeRepo.findById(dto.idSede())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "La nueva sede no existe"));
            depto.setSede(nuevaSede);
        }
        
        // NO hace falta llamar a deptoRepo.save(depto). 
        // Gracias al Dirty Checking de @Transactional, al terminar el método 
        // Hibernate detecta los cambios en el objeto 'depto' y hace el UPDATE solo.
    }
	
}
