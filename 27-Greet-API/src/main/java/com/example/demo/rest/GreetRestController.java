package com.example.demo.rest;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.clients.WelcomeApiClients;

@RestController
@RefreshScope
public class GreetRestController {

	
	 @Value("${msg}")
	private  String greetApimsg;
	 
	 @Autowired 
		private WelcomeApiClients welcomeClient;
		
	
	@GetMapping("/greet")
	public String getGreet()
	{
		
//		String url="http://localhost:8081/welcome";
//		
//		RestTemplate rt=new RestTemplate();
//		
//		ResponseEntity<String> forEntity = rt.getForEntity(url,String.class);
//		
//		String welcomeApimsg = forEntity.getBody();
		
		String welcomeApimsg = welcomeClient.welcomeInvokeApi();
		
		 
		
		return greetApimsg+", "+welcomeApimsg;
	}
}
