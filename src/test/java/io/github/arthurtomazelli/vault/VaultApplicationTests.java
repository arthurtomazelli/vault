package io.github.arthurtomazelli.vault;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class VaultApplicationTests {

	@Test
	void contextLoads() {
	}

}
