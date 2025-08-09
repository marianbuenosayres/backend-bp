package com.devsu.backendbp.subscriber;

import java.util.Set; 
import java.util.concurrent.ConcurrentSkipListSet;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class ClienteCreationConsumer {

	private Set<Long> availableClienteIds = new ConcurrentSkipListSet<>();
	
	@KafkaListener(topics = "clientdata", autoStartup = "true", groupId = "backend-bp-2")
	public void listenWithHeaders(@Payload String message) {
		log.info("RECEIVING PAYLOAD " + message);
		if (message.startsWith("CREATED:")) {
			String sClienteId = message.replace("CREATED:", "");
			availableClienteIds.add(Long.valueOf(sClienteId));
		} else if (message.startsWith("DELETED:")) {
			String sClienteId = message.replace("DELETED:", "");
			availableClienteIds.remove(Long.valueOf(sClienteId));
		}
	}
	
	public boolean clienteIdExists(Long clienteId) {
		return availableClienteIds.contains(clienteId);
	}
}
