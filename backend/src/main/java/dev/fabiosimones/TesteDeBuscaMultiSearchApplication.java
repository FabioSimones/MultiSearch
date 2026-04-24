package dev.fabiosimones;

import dev.fabiosimones.service.JsonDataReader;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TesteDeBuscaMultiSearchApplication {

	public static void main(String[] args) {
		SpringApplication.run(TesteDeBuscaMultiSearchApplication.class, args);
	}

	@Bean
	CommandLineRunner test(JsonDataReader reader) {
		return args -> {
			System.out.println(reader.getSalesOrders().size());
		};
	}
}
