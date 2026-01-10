package com.example.demo.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope
public class vivekRest {
	
	@Value("${msg}")
	private String msg;
	
	@GetMapping("/vivek")
	public String getmsg()
	{
		
		return msg;
	}
	
	
	

}
