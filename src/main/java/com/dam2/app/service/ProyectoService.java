package com.dam2.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dam2.app.dto.ProyectoInsertarDTO;
import com.dam2.app.model.Proyecto;
import com.dam2.app.repo.ProyectoRepository;

@Service
public class ProyectoService {

	ProyectoRepository proyRepo;
	
	public ProyectoService(ProyectoRepository proyRepo) {
		super();
		this.proyRepo = proyRepo;
	}

	public Proyecto guardar(ProyectoInsertarDTO p) {
		Proyecto proy = new Proyecto();
		proy.setNombre(p.nombre());
		proy.setfInicio(p.fInicio());
		return proyRepo.save(proy);
	}
	
	public List<Proyecto> findBySedeId(Integer id){
		return proyRepo.findBySedeId(id);
	}
	
}
