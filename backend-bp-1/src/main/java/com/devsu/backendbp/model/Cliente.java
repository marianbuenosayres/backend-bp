package com.devsu.backendbp.model;

import java.util.Objects;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class Cliente extends Persona {

	private String contrasena;
	private Boolean estado;
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		Cliente other = (Cliente) obj;
		return Objects.equals(getClienteId(), other.getClienteId()) && Objects.equals(contrasena, other.contrasena)
				&& Objects.equals(estado, other.estado);
	}
	
	public Long getClienteId() {
		return super.getPersonaId();
	}
	
	public void setClienteId(Long clienteId) {
		super.setPersonaId(clienteId);
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(getClienteId(), contrasena, estado);
		return result;
	}

	@Override
	public String toString() {
		return "Cliente [clienteId=" + getClienteId() + ", contrasena=" + contrasena + ", estado=" + estado + "]";
	}
}
