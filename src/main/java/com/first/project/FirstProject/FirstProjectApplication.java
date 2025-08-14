package com.first.project.FirstProject;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.SQLOutput;

@SpringBootApplication
public class FirstProjectApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(FirstProjectApplication.class, args);
	}

	private RazaPayPayment paymentService;
	public FirstProjectApplication(RazaPayPayment paymentService){
		this.paymentService = paymentService;
	}



	@Override
	public  void run(String... args) throws  Exception{
		String payment= paymentService.pay();
		System.out.println("Payment Done "+payment );
	}
}
