package com.dam2.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dam2.app.dto.SedeDTO;
import com.dam2.app.service.SedeService;

@RestController
@RequestMapping("/api/sede")
public class SedeController {

	// AUTOWIRED O CONSTRUCTOR CUALQUIERA DE LAS DOS
	@Autowired
	private SedeService service;

	@GetMapping("/{id}")
	public SedeDTO getSede(@PathVariable("id") Integer id) {

		SedeDTO resultado = service.obtenerSedeConDepartamentos(id);

		return resultado;
	}

}

//
//1. Insertar un Proyecto (POST)
//Objetivo: Probar tu ProyectoController -> @PostMapping("/inserta")
//
//Método: POST
//
//URL: http://localhost:8080/api/proyectos/inserta
//
//Configuración Postman: Pestaña Body -> Selecciona raw -> Selecciona JSON.
//
//JSON a enviar:
//
//JSON
//{
//  "nombre": "Proyecto Alpha",
//  "fInicio": "2024-05-15"
//}
//Nota de examen: Fíjate que el formato por defecto que espera Spring Boot para un LocalDate es YYYY-MM-DD.
//
//2. Actualizar un Departamento (PUT)
//Objetivo: Probar tu DepartamentoController -> @PutMapping("/{id}")
//
//Método: PUT
//
//URL: http://localhost:8080/api/departamentos/1 (Cambia el "1" por un ID que exista en tu BD)
//
//Configuración Postman: Pestaña Body -> Selecciona raw -> Selecciona JSON.
//
//JSON a enviar (Modificando todo):
//
//JSON
//{
//  "nombre": "Recursos Humanos",
//  "idSede": 2
//}
//JSON a enviar (Modificando solo el nombre):
//(Como en tu Service hiciste los if (dto.nombre() != null), puedes enviar solo un dato y no fallará)
//
//JSON
//{
//  "nombre": "Marketing Digital"
//}
//3. Las peticiones GET (Sin JSON)
//Para probar tus otros endpoints en Postman, solo elige el método GET, no pongas nada en el Body y usa estas URLs (asegúrate de que los IDs existan en tus tablas):
//
//Ver una Sede y sus Departamentos: GET http://localhost:8080/api/sede/1
//
//Ver empleados de un Departamento: GET http://localhost:8080/api/empleado/departamento/1
//
//Ver proyectos de una Sede: GET http://localhost:8080/api/proyectos/proyectos/sede/1 (Ojo: en tu controller la ruta base es /api/proyectos y luego le sumaste /proyectos/sede/{id}, por eso se repite la palabra).
