package com.devsu.backendbp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devsu.backendbp.model.Cuenta;
import com.devsu.backendbp.model.CuentaException;
import com.devsu.backendbp.service.CuentaService;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
public class ReportesController {

    @Autowired 
    private CuentaService cuentaService;

    @GetMapping("/reportes")
    public ResponseEntity<String> generarReporte(@RequestParam("fecha") String fechas, @RequestParam("cliente") String clienteId) {
    	try {
    		String json = null;
    		if (notEmpty(clienteId)&& notEmpty(fechas)) {
    			List<Cuenta> cuentas = cuentaService.fetchCuentasByClienteIdAndFechas(clienteId, fechas);
    			json = new ObjectMapper().writeValueAsString(cuentas);
    		} else if (notEmpty(clienteId)) {
    			List<Cuenta> cuentas = cuentaService.fetchCuentasByClienteId(clienteId);
    			json = new ObjectMapper().writeValueAsString(cuentas);
    		} else if (notEmpty(fechas)) {
    			List<Cuenta> cuentas = cuentaService.fetchCuentasByFechas(fechas);
    			json = new ObjectMapper().writeValueAsString(cuentas);
    		} else {
    			throw new CuentaException("Parametro cliente o fechas debe ser pr");
    		}
    		HttpHeaders headers = new HttpHeaders();
    		headers.add("Content-Type", "application/json");
    		return new ResponseEntity<>(json, headers, HttpStatus.OK);
    	} catch (CuentaException e) {
    		return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    	} catch (Exception e) {
    		return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    	}
    }

	private boolean notEmpty(String str) {
		return str != null && !"".equalsIgnoreCase(str);
	}

}
