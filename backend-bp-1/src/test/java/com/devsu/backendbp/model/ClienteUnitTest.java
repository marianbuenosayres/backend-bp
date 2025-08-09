package com.devsu.backendbp.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class ClienteUnitTest {

    @Test
    void testClienteCreation() {
        Cliente cliente = new Cliente();
        cliente.setClienteId(1L);
        cliente.setNombre("Alice");
        cliente.setDireccion("123 Fake Street");
        cliente.setGenero("Hombre");
        assertNotNull(cliente);
        assertEquals(1L, cliente.getClienteId());
        assertEquals("Alice", cliente.getNombre());
        assertEquals("123 Fake Street", cliente.getDireccion());
        assertEquals("Hombre", cliente.getGenero());
    }

    @Test
    void testSetNombre() {
        Cliente cliente = new Cliente();
        cliente.setNombre("Eve");
        assertEquals("Eve", cliente.getNombre());
    }

    @Test
    void testSetDireccion() {
        Cliente cliente = new Cliente();
        cliente.setDireccion("123 Fake Street");
        assertEquals("123 Fake Street", cliente.getDireccion());
    }
}
