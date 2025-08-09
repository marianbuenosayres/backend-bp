package com.devsu.backendbp.service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devsu.backendbp.model.Cuenta;
import com.devsu.backendbp.model.CuentaNotFoundException;
import com.devsu.backendbp.model.Movimiento;
import com.devsu.backendbp.model.MovimientoException;
import com.devsu.backendbp.repository.CuentaRepository;
import com.devsu.backendbp.repository.MovimientoRepository;

@Service
public class MovimientoServiceImpl implements MovimientoService {

	@Autowired
	private MovimientoRepository movRepository;
	@Autowired
	private CuentaRepository cuentaRepository;
	
	@Override
	public Movimiento saveMovimiento(Movimiento mov) throws MovimientoException, CuentaNotFoundException {
		if (mov.getNumeroCuenta() == null ) {
			throw new MovimientoException("Movimiento debe tener un numero de cuenta asociada");
		}
		mov.setFecha(new Date());
		if (mov.getValor() == null) {
			throw new MovimientoException("Movimiento debe tener un valor positivo o negativo");
		}
		if (mov.getValor().doubleValue() > -0.01 && mov.getValor().doubleValue() < 0.01) {
			throw new MovimientoException("Movimiento debe tener un valor positivo o negativo");
		}
		if ("Retiro".equalsIgnoreCase(mov.getTipoMovimiento())) {
			mov.setValor(mov.getValor().multiply(BigDecimal.valueOf(-1)));
		}
		Cuenta c = cuentaRepository.findByNumeroCuenta(mov.getNumeroCuenta());
		if (c == null) {
			throw new CuentaNotFoundException("Numero de cuenta no encontrado");
		}
		BigDecimal saldoAntes = c.getMovimientos().stream().map(Movimiento::getValor).reduce(c.getSaldoInicial(), (a,b) -> a.add(b));
		if (saldoAntes.add(mov.getValor()).doubleValue() < 0.00) {
			throw new MovimientoException("Saldo insuficiente");
		}
		mov.setSaldo(mov.getValor().add(saldoAntes));
		c.getMovimientos().add(mov);
		cuentaRepository.save(c);
		return c.getMovimientos().get(c.getMovimientos().size() - 1);
	}

	@Override
	public List<Movimiento> fetchMovimientoList() {
		return (List<Movimiento>) movRepository.findAll();
	}

	@Override
	public Movimiento fetchMovimiento(Long movId) {
		return movRepository.findById(movId).orElse(null);
	}
	
	@Override
	public Movimiento updateMovimiento(Movimiento movimiento, Long movId) {
		Optional<Movimiento> omDB = movRepository.findById(movId);
		if (omDB.isEmpty()) {
			return null;
		}
		Movimiento mDB = omDB.get();
        if (Objects.nonNull(movimiento.getTipoMovimiento()) && !"".equalsIgnoreCase(movimiento.getTipoMovimiento())) {
        	mDB.setTipoMovimiento(movimiento.getTipoMovimiento());
        }
        if (Objects.nonNull(movimiento.getFecha())) {
    	    mDB.setFecha(movimiento.getFecha());
        }
        if (Objects.nonNull(movimiento.getSaldo())) {
        	mDB.setSaldo(movimiento.getSaldo());
        }
        if (Objects.nonNull(movimiento.getValor())) {
        	mDB.setValor(movimiento.getValor());
        }
        return movRepository.save(mDB);
	}
}
