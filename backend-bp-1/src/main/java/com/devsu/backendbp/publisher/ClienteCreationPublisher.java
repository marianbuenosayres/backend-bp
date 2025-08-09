package com.devsu.backendbp.publisher;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.devsu.backendbp.model.Cliente;
import com.devsu.backendbp.repository.ClienteRepository;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@Profile("!test")
public class ClienteCreationPublisher implements InitializingBean {

	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;
	@Autowired
	private ClienteRepository clienteRepo;

	@Override
	public void afterPropertiesSet() throws Exception {
		clienteRepo.findAll().forEach(c -> onClienteCreation(c));
	}
	
	public void sendMessage(String msg) {
		log.info("SENDING MESSAGE " + msg);
	    kafkaTemplate.send("clientdata", msg);
	}
	
	@Async
	public void onClienteCreation(Cliente cliente) {
		sendMessage("CREATED:"+cliente.getClienteId());
	}
	
	@Async
	public void onClienteDeletion(Cliente cliente) {
		sendMessage("DELETED:"+cliente.getClienteId());
	}
}
