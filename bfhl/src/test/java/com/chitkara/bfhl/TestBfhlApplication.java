package com.chitkara.bfhl;

import org.springframework.boot.SpringApplication;

public class TestBfhlApplication {

	public static void main(String[] args) {
		SpringApplication.from(BfhlApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
