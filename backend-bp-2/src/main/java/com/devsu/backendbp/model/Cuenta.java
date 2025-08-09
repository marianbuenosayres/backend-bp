package com.devsu.backendbp.model;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Data
@Entity
public class Cuenta {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long cuentaId;
	@Column(unique = true)
	private String numeroCuenta;
	private Long clienteId;
	private String tipoCuenta;
	@Column(precision = 16, scale = 2)
	private BigDecimal saldoInicial;
	private Boolean estado;
	@OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "cuenta_id", nullable = false)
    private List<Movimiento> movimientos = Collections.emptyList();

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Cuenta other = (Cuenta) obj;
		return Objects.equals(cuentaId, other.cuentaId) && Objects.equals(estado, other.estado)
				&& Objects.equals(movimientos, other.movimientos) && Objects.equals(numeroCuenta, other.numeroCuenta)
				&& Objects.equals(saldoInicial, other.saldoInicial) && Objects.equals(tipoCuenta, other.tipoCuenta);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(cuentaId, estado, movimientos, numeroCuenta, saldoInicial, tipoCuenta);
	}

	@Override
	public String toString() {
		return "Cuenta [cuentaId=" + cuentaId + ", numeroCuenta=" + numeroCuenta + ", tipoCuenta=" + tipoCuenta
				+ ", saldoInicial=" + saldoInicial + ", estado=" + estado + ", movimientos=" + movimientos + "]";
	}
}
