package com.dam2.app.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.dam2.app.model.Departamento;

public interface DepartamentoRepository extends JpaRepository<Departamento, Integer>{

	List<Departamento> findBySedeId(Integer id);
	
	@Query("""
			UPDATE EmpleadoDatosProf edp SET
			edp.categoria = :nuevaCat WHERE edp.dni IN (SELECT e.dni FROM
			Empleado e WHERE e.dpto.id = :idDept)
			""")
	boolean cambiarCategoriaDepto(@Param("nuevaCat") String categoria, 
			@Param("idDept") Integer id);
	
}
