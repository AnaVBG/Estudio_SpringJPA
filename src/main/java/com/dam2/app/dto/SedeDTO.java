package com.dam2.app.dto;

import java.util.List;

public record SedeDTO(
		Integer id,
		String nombre,
		List<DepartamentoDTO> departamentos
		) {

}
