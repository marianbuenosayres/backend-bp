package com.devsu.backendbp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import javax.validation.Valid;

import com.devsu.backendbp.model.Cliente;
import com.devsu.backendbp.service.ClienteService;

@RestController
public class ClientesController {

    @Autowired 
    private ClienteService clienteService;
    
    @PostMapping("/clientes")
    public Cliente saveCliente(@Valid @RequestBody Cliente cliente) {
        return clienteService.saveCliente(cliente);
    }

    @GetMapping("/clientes")
    public List<Cliente> fetchClienteList() {
        return clienteService.fetchClienteList();
    }
    
    @GetMapping("/clientes/{id}")
    public Cliente fetchClienteList(@PathVariable("id") Long clienteId) {
        return clienteService.fetchCliente(clienteId);
    }

    @PutMapping("/clientes/{id}")
    @PatchMapping("/clientes/{id}")
    public Cliente updateCliente(@RequestBody Cliente cliente, @PathVariable("id") Long clienteId) {
        return clienteService.updateCliente(cliente, clienteId);
    }

    @DeleteMapping("/clientes/{id}")
    public String deleteClienteById(@PathVariable("id") Long clienteId) {
        clienteService.deleteClienteById(clienteId);
        return "Deleted Successfully";
    }

}
