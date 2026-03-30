package com.vet.pet_manager;

import org.springframework.boot.SpringApplication;

public class TestPetManagerApplication {

	public static void main(String[] args) {
		SpringApplication.from(PetManagerApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
