package com.dam2.app.model;

import java.math.BigDecimal;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="empleado_datos_prof")
public class EmpleadoDatosProf {
	
	@Id
	@OneToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "dni", nullable = false)
	private String dni;
	
	@Column(name = "categoria", nullable = false, length = 2)
	private String categoria;
	
	@Column(name = "sueldo_bruto_anual", precision = 8, scale = 2)
	private BigDecimal sueldo;

	public EmpleadoDatosProf() {
		super();
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public BigDecimal getSueldo() {
		return sueldo;
	}

	public void setSueldo(BigDecimal sueldo) {
		this.sueldo = sueldo;
	}

	@Override
	public int hashCode() {
		return Objects.hash(dni);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EmpleadoDatosProf other = (EmpleadoDatosProf) obj;
		return Objects.equals(dni, other.dni);
	}

	@Override
	public String toString() {
		return "EmpleadoDatosProf [dni=" + dni + ", categoria=" + categoria + ", sueldo=" + sueldo + "]";
	}

}
