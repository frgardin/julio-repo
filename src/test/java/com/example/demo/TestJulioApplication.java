package com.example.demo;

import org.springframework.boot.SpringApplication;

public class TestJulioApplication {

	public static void main(String[] args) {
		SpringApplication.from(JulioApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
