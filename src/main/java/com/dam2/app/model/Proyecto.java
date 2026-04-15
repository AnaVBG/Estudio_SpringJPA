package com.dam2.app.model;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="proyecto")
public class Proyecto {
	
	@Id
	@Column(name = "id_proy", nullable = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "f_inicio", nullable = false)
	private LocalDate fInicio;
	
	@Column(name = "f_fin", nullable = false)
	private LocalDate fFin;
	
	@Column(name = "nom_depto", nullable = false, length = 20)
	private String nombre;

	public Proyecto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Proyecto(Integer id, LocalDate fInicio, LocalDate fFin, String nombre) {
		super();
		this.id = id;
		this.fInicio = fInicio;
		this.fFin = fFin;
		this.nombre = nombre;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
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

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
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
		Proyecto other = (Proyecto) obj;
		return Objects.equals(id, other.id);
	}

	@Override
	public String toString() {
		return "Proyecto [id=" + id + ", fInicio=" + fInicio + ", fFin=" + fFin + ", nombre=" + nombre + "]";
	}

}
