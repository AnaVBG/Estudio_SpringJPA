package com.dam2.app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ProyectoSedeId {
	
	@Column(name = "id_proy", nullable = false)
	private Integer idProy;
	
	@Column(name = "id_sede", nullable = false)
	private Integer idSede;

	public ProyectoSedeId() {
	}

	public Integer getIdProy() {
		return idProy;
	}

	public void setIdProy(Integer idProy) {
		this.idProy = idProy;
	}

	public Integer getIdSede() {
		return idSede;
	}

	public void setIdSede(Integer idSede) {
		this.idSede = idSede;
	}

}
