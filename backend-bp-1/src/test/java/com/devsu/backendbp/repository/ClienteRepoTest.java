package com.devsu.backendbp.repository;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.devsu.backendbp.model.Cliente;

@SpringBootTest
@ActiveProfiles("test")
public class ClienteRepoTest {

	@Autowired
	private ClienteRepository clienteRepo;
	
    @Test
    public void testSaveCliente() {
    	Cliente cliente = new Cliente();
    	cliente.setNombre("Pedro Pascal");
    	cliente.setContrasena("1234");
    	cliente.setEdad(45);
    	cliente.setEstado(true);
    	cliente.setGenero("Hombre");
    	cliente.setTelefono("123-456-7890");
    	cliente.setDireccion("1234 Fake Av");
    	assertNull(cliente.getClienteId());
    	assertNull(cliente.getPersonaId());
    	Cliente savedCliente = clienteRepo.save(cliente);
    	assertNotNull(savedCliente.getClienteId());
    	assertNotNull(savedCliente.getPersonaId());
    }
}
