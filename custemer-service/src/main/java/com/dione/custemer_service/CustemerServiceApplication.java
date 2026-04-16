package com.dione.custemer_service;

import com.dione.custemer_service.entities.Customer;
import com.dione.custemer_service.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustemerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustemerServiceApplication.class, args);
	}
	@Bean
	CommandLineRunner start(CustomerRepository customerRepository) {
		return args -> {
			customerRepository.save(new Customer(null,"Diouma","diouma@gmail.com"));
			customerRepository.save(Customer.builder().name("awa").email("dabo@gmail.com").build());
			customerRepository.save(Customer.builder().name("seye").email("seye@gmail.com").build());
		};
	}
}
