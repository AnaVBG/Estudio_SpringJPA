package com.dam2.app.model;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name="proyecto_sede")
public class ProyectoSede {
	
	@EmbeddedId
	private ProyectoSedeId id;
	
	@Column(name = "f_inicio", nullable = false)
	private LocalDate fInicio;
	
	@Column(name = "f_fin", nullable = false)
	private LocalDate fFin;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "id_proy", nullable = false)
	@MapsId("idProy")
	private Proyecto proyecto;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "id_sede", nullable = false)
	@MapsId("idSede")
	private Sede sede;

	public ProyectoSede() {
	}

	public ProyectoSedeId getId() {
		return id;
	}

	public void setId(ProyectoSedeId id) {
		this.id = id;
	}

	public LocalDate getfInicio() {
		return fInicio;
	}

	public void setfInicio(LocalDate fInicio) {
		this.fInicio = fInicio;
	}

	public LocalDate getfFin() {
		return fFin;
	}

	public void setfFin(LocalDate fFin) {
		this.fFin = fFin;
	}

	public Proyecto getProyecto() {
		return proyecto;
	}

	public void setProyecto(Proyecto proyecto) {
		this.proyecto = proyecto;
	}

	public Sede getSede() {
		return sede;
	}

	public void setSede(Sede sede) {
		this.sede = sede;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ProyectoSede other = (ProyectoSede) obj;
		return Objects.equals(id, other.id);
	}

	@Override
	public String toString() {
		return "ProyectoSede [id=" + id + ", fInicio=" + fInicio + ", fFin=" + fFin + ", proyecto=" + proyecto
				+ ", sede=" + sede + "]";
	}

}
