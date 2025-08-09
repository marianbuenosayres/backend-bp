package com.devsu.backendbp.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devsu.backendbp.model.Cuenta;
import com.devsu.backendbp.model.CuentaException;
import com.devsu.backendbp.repository.CuentaRepository;
import com.devsu.backendbp.subscriber.ClienteCreationConsumer;

@Service
public class CuentaServiceImpl implements CuentaService {

	@Autowired
	private CuentaRepository cuentaRepository;
	
	@Autowired
	private ClienteCreationConsumer clienteConsumer;
	
	@Override
	public Cuenta saveCuenta(Cuenta cuenta) throws CuentaException {
		if (cuenta.getClienteId() == null) {
			throw new CuentaException("Debe especificar un cliente para la cuenta");
		} else if (!clienteConsumer.clienteIdExists(cuenta.getClienteId())) {
			throw new CuentaException("El cliente especificado no existe");
		}
		return cuentaRepository.save(cuenta);
	}

	@Override
	public List<Cuenta> fetchCuentaList() {
		return (List<Cuenta>) cuentaRepository.findAll();
	}
	
	@Override
	public Cuenta fetchCuenta(Long cuentaId) {
		return cuentaRepository.findById(cuentaId).orElse(null);
	}
	
	@Override
	public List<Cuenta> fetchCuentasByClienteId(String clienteId) throws CuentaException {
		return (List<Cuenta>) cuentaRepository.findByClienteId(clienteId);
	}

	@Override
	public List<Cuenta> fetchCuentasByFechas(String fechas) throws CuentaException {
		Map.Entry<Date, Date> fechasAsDt = parseFechas(fechas);
		return (List<Cuenta>) cuentaRepository.findByFechas(fechasAsDt.getKey(), fechasAsDt.getValue());
	}
	
	private Entry<Date, Date> parseFechas(String fechas) throws CuentaException {
		String[] parts = fechas.split(",");
		if (parts.length < 2) {
			throw new CuentaException("Debe proporcionar al menos dos fechas separadas por coma");
		}
		SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
		Date dt1 = null;
		Date dt2 = null;
		try {
			dt1 = sdf2.parse(parts[0]);
		} catch (ParseException e) {
			try {
				dt1 = sdf1.parse(parts[0]);
			} catch (ParseException e2) {
				throw new CuentaException("No se pudo parsear la fecha '" + parts[0] + "' porque debe obedecer el formato \"yyyy-MM-dd'T'HH:mm:ss\" o \"yyyy-MM-dd\"");
			}
		}
		try {
			dt2 = sdf2.parse(parts[1]);
		} catch (ParseException e) {
			try {
				dt2 = sdf1.parse(parts[1]);
			} catch (ParseException e2) {
				throw new CuentaException("No se pudo parsear la fecha '" + parts[0] + "' porque debe obedecer el formato \"yyyy-MM-dd'T'HH:mm:ss\" o \"yyyy-MM-dd\"");
			}
		}
		return Map.entry(dt1, dt2);
	}

	@Override
	public List<Cuenta> fetchCuentasByClienteIdAndFechas(String clienteId, String fechas) throws CuentaException {
		Map.Entry<Date, Date> fechasAsDt = parseFechas(fechas);
		return (List<Cuenta>) cuentaRepository.findByClienteIdAndFechas(clienteId, fechasAsDt.getKey(), fechasAsDt.getValue());
	}
	
	@Override
	public Cuenta updateCuenta(Cuenta cuenta, Long cuentaId) throws CuentaException {
		Optional<Cuenta> ocDB = cuentaRepository.findById(cuentaId);
		if (ocDB.isEmpty()) {
			return null;
		}
	    Cuenta cDB = ocDB.get();
        if (Objects.nonNull(cuenta.getEstado())) {
        	cDB.setEstado(cuenta.getEstado());
        }
        if (Objects.nonNull(cuenta.getClienteId())) {
        	if (!clienteConsumer.clienteIdExists(cuenta.getClienteId())) {
        		cDB.setClienteId(cuenta.getClienteId());
        	} else {
        		throw new CuentaException("El cliente especificado no existe");
        	}
        }
        if (Objects.nonNull(cuenta.getNumeroCuenta()) && !"".equalsIgnoreCase(cuenta.getNumeroCuenta())) {
    	    cDB.setNumeroCuenta(cuenta.getNumeroCuenta());
        }
        if (Objects.nonNull(cuenta.getTipoCuenta()) && !"".equalsIgnoreCase(cuenta.getTipoCuenta())) {
        	cDB.setTipoCuenta(cuenta.getTipoCuenta());
        }
        if (Objects.nonNull(cuenta.getSaldoInicial()) && cuenta.getSaldoInicial().doubleValue() > 0.0) {
        	cDB.setSaldoInicial(cuenta.getSaldoInicial());
        }
        return cuentaRepository.save(cDB);
	}

}
