package com.devsu.backendbp.service;

import java.util.List;

import com.devsu.backendbp.model.Cliente;

public interface ClienteService {

	Cliente saveCliente(Cliente cliente);
	
	List<Cliente> fetchClienteList();
	
	Cliente updateCliente(Cliente cliente, Long clienteId);

	void deleteClienteById(Long clienteId);

	Cliente fetchCliente(Long clienteId);
}
