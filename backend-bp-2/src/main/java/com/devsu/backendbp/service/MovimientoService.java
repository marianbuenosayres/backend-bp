package com.devsu.backendbp.service;

import java.util.List;

import com.devsu.backendbp.model.CuentaNotFoundException;
import com.devsu.backendbp.model.Movimiento;
import com.devsu.backendbp.model.MovimientoException;

public interface MovimientoService {

	Movimiento saveMovimiento(Movimiento mov) throws MovimientoException, CuentaNotFoundException;
	
	List<Movimiento> fetchMovimientoList();
	
	Movimiento updateMovimiento(Movimiento mov, Long movimientoId);

	Movimiento fetchMovimiento(Long movId);

}
