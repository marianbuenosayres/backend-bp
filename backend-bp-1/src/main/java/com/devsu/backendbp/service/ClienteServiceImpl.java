package com.devsu.backendbp.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devsu.backendbp.model.Cliente;
import com.devsu.backendbp.publisher.ClienteCreationPublisher;
import com.devsu.backendbp.repository.ClienteRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ClienteServiceImpl implements ClienteService {

	@Autowired
	private ClienteRepository clienteRepository;
	@Autowired
	private Optional<ClienteCreationPublisher> publisher;
	
	@Override
	public Cliente saveCliente(Cliente cliente) {
		Cliente savedCliente = clienteRepository.save(cliente);
		if (publisher.isPresent())
			publisher.get().onClienteCreation(savedCliente);
		return savedCliente;
	}
	
	@Override
	public List<Cliente> fetchClienteList() {
		return (List<Cliente>) clienteRepository.findAll();
	}
	
	@Override
	public Cliente fetchCliente(Long clienteId) {
		return clienteRepository.findById(clienteId).orElse(null);
	}

	@Override
	public Cliente updateCliente(Cliente cliente, Long clienteId) {
		Optional<Cliente> ocDB = clienteRepository.findById(clienteId);
		if (ocDB.isEmpty()) {
			return null;
		}
	    Cliente cDB = ocDB.get();
        if (Objects.nonNull(cliente.getContrasena()) && !"".equalsIgnoreCase(cliente.getContrasena())) {
    	    updateContrasenaHash(cliente);
    	    cDB.setContrasena(cliente.getContrasena());
        }
        if (Objects.nonNull(cliente.getDireccion()) && !"".equalsIgnoreCase(cliente.getDireccion())) {
        	cDB.setDireccion(cliente.getDireccion());
        }
        if (Objects.nonNull(cliente.getEdad()) && cliente.getEdad() > 0) {
        	cDB.setEdad(cliente.getEdad());
        }
        if (Objects.nonNull(cliente.getEstado())) {
        	cDB.setEstado(cliente.getEstado());
        }
        if (Objects.nonNull(cliente.getGenero()) && !"".equalsIgnoreCase(cliente.getGenero())) {
        	cDB.setGenero(cliente.getGenero());
        }
        if (Objects.nonNull(cliente.getIdentificacion()) && !"".equalsIgnoreCase(cliente.getIdentificacion())) {
        	cDB.setIdentificacion(cliente.getIdentificacion());
        }
        if (Objects.nonNull(cliente.getNombre()) && !"".equalsIgnoreCase(cliente.getNombre())) {
        	cDB.setNombre(cliente.getNombre());
        }
        if (Objects.nonNull(cliente.getTelefono()) && !"".equalsIgnoreCase(cliente.getTelefono())) {
        	cDB.setTelefono(cliente.getTelefono());
        }
        return clienteRepository.save(cDB);
	}

	private void updateContrasenaHash(Cliente cliente) {
		try {
		    MessageDigest md = MessageDigest.getInstance("MD5");
		    md.update(cliente.getContrasena().getBytes(StandardCharsets.UTF_8));
		    String md5Contrasena = new String(md.digest());
		    cliente.setContrasena(md5Contrasena);
		} catch (NoSuchAlgorithmException e) {
		    //MD5 algorithm should always be available in JDK. Leave a log just in case
			log.error("Algorithm for MD5 not found!", e);
		}
	}
	
	@Override
	public void deleteClienteById(Long clienteId) {
		Optional<Cliente> dbCliente = clienteRepository.findById(clienteId);
		if (dbCliente.isPresent()) {
			clienteRepository.deleteById(clienteId);
			if (publisher.isPresent()) {
				publisher.get().onClienteDeletion(dbCliente.get());
			}
		}
		
	}
}
