package com.example.SpringBootException.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	
	@GetMapping("/divide")
	public String Divide()
	{
		
		int a=10;
		int b=0;
		int result=a/b;
		return "Result"+ result;
		
	}

}
