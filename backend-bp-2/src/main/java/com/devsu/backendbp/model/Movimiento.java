package com.devsu.backendbp.model;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Movimiento {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long movimientoId;
	private String numeroCuenta;
	private Date fecha;
	private String tipoMovimiento;
	@Column(precision = 16, scale = 2)
	private BigDecimal valor;
	@Column(precision = 16, scale = 2)
	private BigDecimal saldo;

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Movimiento other = (Movimiento) obj;
		return Objects.equals(fecha, other.fecha) && Objects.equals(movimientoId, other.movimientoId)
				&& Objects.equals(saldo, other.saldo) && Objects.equals(tipoMovimiento, other.tipoMovimiento)
				&& Objects.equals(valor, other.valor);
	}

	@Override
	public int hashCode() {
		return Objects.hash(fecha, movimientoId, saldo, tipoMovimiento, valor);
	}

	@Override
	public String toString() {
		return "Movimiento [movimientoId=" + movimientoId + ", fecha=" + fecha + ", tipoMovimiento=" + tipoMovimiento
				+ ", valor=" + valor + ", saldo=" + saldo + "]";
	}
}
