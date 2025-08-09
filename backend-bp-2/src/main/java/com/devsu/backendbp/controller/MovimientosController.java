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

import com.devsu.backendbp.model.CuentaNotFoundException;
import com.devsu.backendbp.model.Movimiento;
import com.devsu.backendbp.model.MovimientoException;
import com.devsu.backendbp.service.MovimientoService;

@RestController
public class MovimientosController {

    @Autowired 
    private MovimientoService movService;
    
    @PostMapping("/movimientos")
    public ResponseEntity<String> saveMovimiento(@Valid @RequestBody Movimiento movimiento) {
    	try {
    		movService.saveMovimiento(movimiento);
    		return new ResponseEntity<>("Movimiento guardado exitosamente", HttpStatus.CREATED);
    	} catch (CuentaNotFoundException e) {
    		return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    	} catch (MovimientoException e) {
    		return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    	}
    }

    @GetMapping("/movimientos")
    public List<Movimiento> fetchMovimientoList() {
        return movService.fetchMovimientoList();
    }

    @GetMapping("/movimientos/{id}")
    public Movimiento fetchMovimiento(@PathVariable("id") Long movId) {
        return movService.fetchMovimiento(movId);
    }
    
    @PutMapping("/movimientos/{id}")
    @PatchMapping("/movimientos/{id}")
    public Movimiento updateMovimiento(@RequestBody Movimiento movimiento, @PathVariable("id") Long movimientoId) {
        return movService.updateMovimiento(movimiento, movimientoId);
    }

    @DeleteMapping("/movimientos/{id}")
    public ResponseEntity<String> deleteMovimientoById(@PathVariable("id") Long movId) {
        return new ResponseEntity<>("Delete not supported for entity /movimientos/", HttpStatus.METHOD_NOT_ALLOWED);
    }

}
