package com.example.demo.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class DataRestController {
	
	@GetMapping("/data")
	@CircuitBreaker( fallbackMethod = "getdatafromdb", name="com.example")
	public void getdataRadis()
	{
		
		System.out.println("this is redis()call");
		
		int a=10/0;
	}
	
	public void getdatafromdb(Throwable t)
	{
		
		System.out.println("db()call");
		
	}

}
