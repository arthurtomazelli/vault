package io.github.arthurtomazelli.vault;

import org.springframework.boot.SpringApplication;

public class TestVaultApplication {

	public static void main(String[] args) {
		SpringApplication.from(VaultApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
