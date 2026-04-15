package com.dam2.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dam2.app.model.ProyectoSede;
import com.dam2.app.model.ProyectoSedeId;

public interface ProyectoSedeRepository extends JpaRepository<ProyectoSede, ProyectoSedeId>{

}
