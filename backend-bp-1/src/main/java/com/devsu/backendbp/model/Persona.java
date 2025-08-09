package com.devsu.backendbp.model;

import java.util.Objects;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;

@Data
@MappedSuperclass
public class Persona {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long personaId;
	private String nombre;
	private String genero;
	private Integer edad;
	private String identificacion;
	private String direccion;
	private String telefono;
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return Objects.equals(direccion, other.direccion) && Objects.equals(edad, other.edad)
				&& Objects.equals(genero, other.genero) && Objects.equals(identificacion, other.identificacion)
				&& Objects.equals(nombre, other.nombre) && Objects.equals(personaId, other.personaId)
				&& Objects.equals(telefono, other.telefono);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(direccion, edad, genero, identificacion, nombre, personaId, telefono);
	}

	@Override
	public String toString() {
		return "Persona [personaId=" + personaId + ", nombre=" + nombre + ", genero=" + genero + ", edad=" + edad
				+ ", identificacion=" + identificacion + ", direccion=" + direccion + ", telefono=" + telefono + "]";
	}
}
