package com.dam2.app.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.dam2.app.model.Proyecto;
import com.dam2.app.model.Sede;

public interface ProyectoRepository extends JpaRepository<Proyecto, Integer>{

	@Query("""
			SELECT ps.proyecto FROM ProyectoSede ps
			WHERE ps.sede.id = :id
			""")
	List<Proyecto> findBySedeId(@Param("id") Integer id);
	
}
