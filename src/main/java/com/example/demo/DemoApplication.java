package com.example.demo;

import com.example.demo.entities.Product;
import com.example.demo.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner start(ProductRepository productRepository){
		return args -> {

			// فقط affichage des produits existants
			System.out.println("------ ALL PRODUCTS ------");

			productRepository.findAll().forEach(p -> {
				System.out.println(
						p.getId() + " | " +
								p.getName() + " | " +
								p.getPrice() + " | " +
								p.getQuantity()
				);
			});
		};
	}
}