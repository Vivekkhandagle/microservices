package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.service.ProductService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(Application.class, args);
		
		ProductService bean = run.getBean(ProductService.class);
		//bean.getProductJson(3);
		//System.out.println("~~~~~~~~~~~~~~~~~~~~~~~");
		
		//bean.getProductJson1(4);
	//	bean.getProductAsync(1);
		
		
		bean.addProduct();
	}

}
