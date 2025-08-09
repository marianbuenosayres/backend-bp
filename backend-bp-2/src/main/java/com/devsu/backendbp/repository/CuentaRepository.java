package com.devsu.backendbp.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.devsu.backendbp.model.Cuenta;

@Repository
public interface CuentaRepository extends CrudRepository<Cuenta, Long> {

	@Query("select c from Cuenta c where c.numeroCuenta = ?1")
	Cuenta findByNumeroCuenta(String numeroCuenta);

	@Query("select c from Cuenta c where c.clienteId = ?1")
	List<Cuenta> findByClienteId(String clienteId);

	@Query("select c from Cuenta c join c.movimientos m where m.fecha >= ?1 and m.fecha <= ?2")
	List<Cuenta> findByFechas(Date key, Date value);

	@Query("select c from Cuenta c join c.movimientos m where c.clienteId = ?1 and m.fecha >= ?2 and m.fecha <= ?3")
	List<Cuenta> findByClienteIdAndFechas(String clienteId, Date from, Date to);

}
