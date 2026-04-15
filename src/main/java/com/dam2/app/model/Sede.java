package com.dam2.app.model;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "sede")
public class Sede {

	@Id
	@Column(name = "id_sede", nullable = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "nom_sede", nullable = false, length = 20)
	private String nombre;
	
	@OneToMany(mappedBy = "sede", cascade = CascadeType.ALL, orphanRemoval = true)
	private Set<Departamento> departamentos = new HashSet<>();
	
	@OneToMany(mappedBy = "sede", cascade = CascadeType.ALL, orphanRemoval = true)
	private Set<ProyectoSede> proyectosSede = new HashSet<>();

	public Sede() {
		super();
	}

	public Sede(Integer id, String nombre) {
		super();
		this.id = id;
		this.nombre = nombre;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	public Set<Departamento> getDepartamentos() {
		return departamentos;
	}

	public void setDepartamentos(Set<Departamento> departamentos) {
		this.departamentos = departamentos;
	}

	public Set<ProyectoSede> getProyectosSede() {
		return proyectosSede;
	}

	public void setProyectosSede(Set<ProyectoSede> proyectosSede) {
		this.proyectosSede = proyectosSede;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Sede other = (Sede) obj;
		return Objects.equals(id, other.id);
	}

	@Override
	public String toString() {
		return "Sede [id=" + id + ", nombre=" + nombre + "]";
	}
	
}
