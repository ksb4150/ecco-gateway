package com.ecco.gateway;

import org.springframework.boot.SpringApplication;

public class TestEccoGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.from(EccoGatewayApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
