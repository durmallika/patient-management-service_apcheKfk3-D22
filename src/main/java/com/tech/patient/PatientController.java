package com.tech.patient;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RefreshScope
public class PatientController {
	
	@Value("${health.app:health is not working!!!!!!!!!!!!!}")
	private String healthApp;
	
	@Value("${server.url:Unable to connect to config server}")
	private String url;
	
	@Value("${general.topic.name}")
	private String topicName;
	
	
	
	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;
	
	 @RequestMapping
	  public String helloWorld() {
	     return "Hello World"+url;
	  }
	  
	  @RequestMapping("/patient")
	  public Patient patient() throws JsonProcessingException {
		  Patient patient=new Patient();
		  patient.setEmail("technohunk100@gmail.com");
		  patient.setMobile("234234324");
		  patient.setName("Ashish");
		  patient.setPid(1232);
		  patient.setAppUrl(healthApp);
		  System.out.println("Publishing message on kafka topic - "+topicName);
		  kafkaTemplate.send(topicName,new ObjectMapper().writeValueAsString(patient));
		  		  
	      return patient;
	  }
	
}
