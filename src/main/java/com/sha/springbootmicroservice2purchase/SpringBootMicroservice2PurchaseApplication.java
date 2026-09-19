package com.sha.springbootmicroservice2purchase;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootMicroservice2PurchaseApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootMicroservice2PurchaseApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		
		 System.out.println("========================================");
		    System.out.println("Purchase Service started successfully!");
		    System.out.println("CI/CD pipeline test - Build deployment");
		    System.out.println("========================================");
		
	}
	//test

}
