package com.dam2.app.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.dam2.app.dto.DepartamentoDTO;
import com.dam2.app.dto.SedeDTO;
import com.dam2.app.model.Proyecto;
import com.dam2.app.model.ProyectoSede;
import com.dam2.app.model.ProyectoSedeId;
import com.dam2.app.model.Sede;
import com.dam2.app.repo.ProyectoRepository;
import com.dam2.app.repo.ProyectoSedeRepository;
import com.dam2.app.repo.SedeRepository;

import jakarta.transaction.Transactional;

@Service
public class SedeService {
	
	SedeRepository sedeRepo;
	ProyectoRepository proyRepo;
	ProyectoSedeRepository proySedeRepo;
	
	public SedeService(SedeRepository sedeRepo, ProyectoRepository proyRepo, ProyectoSedeRepository proySedeRepo) {
		super();
		this.sedeRepo = sedeRepo;
		this.proyRepo = proyRepo;
		this.proySedeRepo = proySedeRepo;
	}
	
	@Transactional
	public SedeDTO obtenerSedeConDepartamentos(Integer id) {
		
		// 1. Buscar la sede (o lanzar 404)
        Sede sede = sedeRepo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sede no encontrada"));

        // 2. Mapear la lista de departamentos al Record DepartamentoDTO
        List<DepartamentoDTO> deptosDto = sede.getDepartamentos().stream()
            .map(d -> new DepartamentoDTO(d.getId(), d.getNombre()))
            .toList(); // .toList() crea una lista inmodificable, ideal para records
        
        // 3. Mapear Entidad -> Record SedeDTO y devolver
        return new SedeDTO(sede.getId(), sede.getNombre(), deptosDto);
		
	}
	

	@Transactional
	public void crearSedeYAsignarProyecto(String nombreSede, Integer proyectoExistente) {
		
		Proyecto p = proyRepo.findById(proyectoExistente)
				.orElseThrow(() -> new RuntimeException("Error: El proyecto no existe"));
		
		Sede s = new Sede();
		s.setNombre(nombreSede);
		
		s = sedeRepo.save(s);
		
		ProyectoSedeId idCompuesta = new ProyectoSedeId();
		idCompuesta.setIdProy(p.getId());
		idCompuesta.setIdSede(s.getId());
		
		ProyectoSede relacion = new ProyectoSede();
		relacion.setId(idCompuesta);
		relacion.setProyecto(p);
		relacion.setSede(s);
		relacion.setfInicio(LocalDate.now());
		relacion.setfFin(LocalDate.now().plusYears(1));
		
		proySedeRepo.save(relacion);
		
		System.out.println("SEND HELP");
		
	}

}
