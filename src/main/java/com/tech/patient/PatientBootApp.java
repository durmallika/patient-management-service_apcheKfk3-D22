package com.tech.patient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
//because of this annotation this rest api will be registered as a micro services
@EnableDiscoveryClient
public class PatientBootApp {
	
	
	
	public static void main(String[] args) {
	     SpringApplication.run(PatientBootApp.class, args);
	  }

	 

}
