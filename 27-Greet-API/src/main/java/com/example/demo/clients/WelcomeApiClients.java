package com.example.demo.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "Welcome")
public interface WelcomeApiClients {

	@GetMapping("/welcome")
	public String welcomeInvokeApi();
	
	
}
