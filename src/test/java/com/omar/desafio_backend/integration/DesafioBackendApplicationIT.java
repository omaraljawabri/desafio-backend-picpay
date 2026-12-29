package com.omar.desafio_backend.integration;

import com.omar.desafio_backend.testcontainer.TestcontainersConfig;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(TestcontainersConfig.class)
class DesafioBackendApplicationIT {

	@Test
	void contextLoads() {
	}

}
