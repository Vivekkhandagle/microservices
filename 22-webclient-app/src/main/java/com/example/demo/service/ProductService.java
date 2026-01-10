package com.example.demo.service;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserter;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import com.example.demo.Application;
import com.example.demo.binding.Product;
import com.example.demo.binding.Data;


import lombok.ToString;
import reactor.core.publisher.Mono;

@Service
public class ProductService {

    private final Application application;


    ProductService(Application application) {
        this.application = application;
    }

    String AddProductUrl="https://api.restful-api.dev/objects";
	

	public void getProductJson(int id)
	{
		String url="https://api.restful-api.dev/objects/{id}";
		
		WebClient webClient = WebClient.create();
		
		Mono<String> bodyToMono = webClient.get().
				                                   uri(url,id).
				                                   retrieve().
				                                   bodyToMono(String.class);
		
		@Nullable
		String block = bodyToMono.block();
		System.out.println(block);
		}
	
	public void getProductJson1(int id)
	{
		String url="https://api.restful-api.dev/objects/{id}";
		
		WebClient webClient = WebClient.create();
		
		Mono<Product> bodyToMono = webClient.get().
				                                   uri(url,id).
				                                   retrieve().
				                                   bodyToMono(Product.class);
		
		
		 Product block = bodyToMono.block();
		System.out.println(block);
	}
	
	
	
	public void getProductAsync(Integer id)
	{
		
		String url="https://api.restful-api.dev/objects/{id}";
		
		WebClient webClient = WebClient.create();
		 
		webClient.get().
		          uri(url,id).
		          retrieve().
		          bodyToMono(Product.class).
		          subscribe(response->{
		          
		        	  handleResponse(response);
		        	  
		          });
		
		System.out.println("handled response");
		}
	private void handleResponse(Product p)
	  {
		  System.out.println(p);
	  }
	
	public void addProduct()
	{
		
		Data d=new Data();
		d.setColor("black");
		d.setCapacity("128 GB");
		
		Product p=new Product();
		p.setName("Motorola 1+");
		p.setData(d);
		
		WebClient webClient = WebClient.create();
		
		Mono<String> bodyToMono = webClient.post().
				uri(AddProductUrl ).
		          body(BodyInserters.fromValue(p)).
		          retrieve().
		          bodyToMono(String.class);
		
		@Nullable
		String block = bodyToMono.block();
		System.out.println(block);
		
		
	}
	 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}





















