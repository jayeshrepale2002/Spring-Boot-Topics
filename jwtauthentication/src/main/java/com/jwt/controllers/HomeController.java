package com.jwt.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")   // It is for angular part or else controller will not accept request from angular
public class HomeController {
	
	@RequestMapping("/welcome")
	public String welcome() {
		 String text="Hello";
		 return text;
	}
	
	
	@RequestMapping("/users")
	public String getUser() {
		 
		return "{\"name\":\"Jayesh\"}";     // {"name" : "Jayesh"}
	}
}
