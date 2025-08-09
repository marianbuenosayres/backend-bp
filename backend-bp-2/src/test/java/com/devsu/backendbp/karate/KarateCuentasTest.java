package com.devsu.backendbp.karate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.devsu.backendbp.controller.CuentasController;
import com.intuit.karate.junit5.Karate;

@SpringBootTest(properties = "KAFKA_SERVER=localhost:9099")
@ActiveProfiles("test")
public class KarateCuentasTest {

	@Autowired
	private CuentasController controller;
	
	//@Karate.Test
	//Had to comment it out due to 'Could not deserialize ATN with version 3 (expected 4)' error. I think it would need to be created as tests in a separate module and not part of the microservice
    Karate testSample() {
        return Karate.run("Cuentas").relativeTo(getClass());
    }
}
