package com.devsu.backendbp.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.devsu.backendbp.model.Cuenta;
import com.devsu.backendbp.model.CuentaException;
import com.devsu.backendbp.service.CuentaService;

@RestController
public class CuentasController {

    @Autowired 
    private CuentaService cuentaService;
    
    @PostMapping("/cuentas")
    public ResponseEntity<String> saveCuenta(@Valid @RequestBody Cuenta cuenta) {
    	try {
    		cuentaService.saveCuenta(cuenta);
    		return new ResponseEntity<>("Cuenta guardad exitosamente", HttpStatus.CREATED);
    	} catch (CuentaException e) {
    		return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    	}
    }

    @GetMapping("/cuentas")
    public List<Cuenta> fetchCuentaList() {
        return cuentaService.fetchCuentaList();
    }

    @GetMapping("/cuentas/{id}")
    public Cuenta fetchCuenta(@PathVariable("id") Long cuentaId) {
        return cuentaService.fetchCuenta(cuentaId);
    }

    @PutMapping("/cuentas/{id}")
    @PatchMapping("/cuentas/{id}")
    public ResponseEntity<String> updateCuenta(@RequestBody Cuenta cuenta, @PathVariable("id") Long cuentaId) {
    	try {
    		cuentaService.updateCuenta(cuenta, cuentaId);
    		return new ResponseEntity<>("Cuenta actualizada exitosamente", HttpStatus.OK);
    	} catch (CuentaException e) {
    		return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    	}
    }

    @DeleteMapping("/cuentas/{id}")
    public ResponseEntity<String> deleteCuentaById(@PathVariable("id") Long cuentaId) {
        return new ResponseEntity<>("Delete not supported for entity /cuentas/", HttpStatus.METHOD_NOT_ALLOWED);
    }

}
