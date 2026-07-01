package pe.upn.spswagger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"controller", "pe.upn.spswagger", "repository", "model", "seeder", "config"})
@EnableJpaRepositories(basePackages = {"repository"})
@EntityScan(basePackages = {"model"})
public class SpswApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpswApplication.class, args);
	}

}
