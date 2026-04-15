package com.dam2.app.repo;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.dam2.app.model.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, String>{

	// El guion bajo (_) es ideal aquí para que Spring sepa que separas
    // el objeto "dpto" de su atributo "id".
    List<Empleado> findByDpto_Id(Integer idDepartamento);
	
	// Spring lo traduce automáticamente a: WHERE nombre LIKE 'prefijo%'
	List<Empleado> findByNombreStartingWith(String prefijo);
	
	@Query("""
			SELECT e FROM Empleado e 
			WHERE e.datosProf.categoria = :cat 
			AND e.datosProf.sueldo > :sueldo
			""")
	List<Empleado> findByCategoriaAndSueldoMinimo(@Param("cat") String cat, 
			@Param("sueldo") BigDecimal sueldo);
	
}
