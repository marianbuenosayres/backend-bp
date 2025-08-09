package com.devsu.backendbp.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.devsu.backendbp.model.Movimiento;

@Repository
public interface MovimientoRepository extends CrudRepository<Movimiento, Long> {

}
