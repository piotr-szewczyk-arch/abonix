package com.abonix.abonix_platform;

import org.springframework.boot.SpringApplication;

public class TestAbonixPlatformApplication {

	public static void main(String[] args) {
		SpringApplication.from(AbonixPlatformApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
