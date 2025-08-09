package com.devsu.backendbp.service;

import java.util.List;

import com.devsu.backendbp.model.Cuenta;
import com.devsu.backendbp.model.CuentaException;

public interface CuentaService {

	Cuenta saveCuenta(Cuenta cuenta) throws CuentaException;
	
	List<Cuenta> fetchCuentaList();
	
	Cuenta updateCuenta(Cuenta cuenta, Long cuentaId) throws CuentaException;

	List<Cuenta> fetchCuentasByClienteId(String clienteId) throws CuentaException;

	List<Cuenta> fetchCuentasByClienteIdAndFechas(String clienteId, String fechas) throws CuentaException;

	List<Cuenta> fetchCuentasByFechas(String fechas) throws CuentaException;

	Cuenta fetchCuenta(Long cuentaId);
}
