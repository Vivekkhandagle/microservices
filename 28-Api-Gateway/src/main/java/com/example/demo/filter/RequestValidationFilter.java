package com.example.demo.filter;

import java.util.List;
import java.util.Set;

import javax.management.RuntimeErrorException;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class RequestValidationFilter implements GlobalFilter {

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		
		System.out.println("filter called()");
		
		//logic to validate request
		
		ServerHttpRequest request = exchange.getRequest();
		
		HttpHeaders headers = request.getHeaders();
		
		Set<String> keySet = headers.keySet();
		if(!keySet.contains("SecretToken"))
		{
			throw new RuntimeException("invalid exception");
			
		}
		
		List<String> list = headers.get("SecretToken");
		if(!list.get(0).equals("vivekk"))
		{
			throw new  RuntimeException("invalid request");
		}
		return chain.filter(exchange);
	}

}
