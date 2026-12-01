package com.vcube.mynameprinted.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyNamePrinted {
	
	
	@RequestMapping("/printName")
	String hello(){
		return "Hi Reema";
		
	}

}
