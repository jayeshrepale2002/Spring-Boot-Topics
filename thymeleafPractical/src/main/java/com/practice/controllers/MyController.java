package com.practice.controllers;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;



@Controller
public class MyController {
	
	
	@RequestMapping(value="/about", method = RequestMethod.GET)
	public String about(Model model) {
		
		System.out.println("Inside about handler...");
		
		
		// putting data in model
		model.addAttribute("name", "Jayesh");
		
		model.addAttribute("currentDate", new Date().toLocaleString());
		
		
//		example 
//		String nameString = "abc";
//		nameString.toUpperCase();
		
		return "about";
//		about.html 
	}
	
	
//	handling iteration 
	
	@GetMapping("/example-loop")
	public String iterateHandler(Model model) {
//		send 
		
//		create a list, set collection
		
		List<String> names = List.of("Jayesh", "Aniket", "Gaurav", "Girish");
		
		
		model.addAttribute("names", names);
		
		
		return "iterate";
	}
	
//	handler for conditional statements 
	
	@GetMapping("/condition")
	public String conditionHandler(Model model) {
		
		System.out.println("conditional handler executed..");
		
		
		model.addAttribute("isActive", false);
		model.addAttribute("gender", "F");
		
		
		List<Integer> list = List.of();
		
		model.addAttribute("myList" ,list);
		
		return "condition";
		
	}
	
//	handler for including fragments 
	
	@GetMapping("/services")
	public String serviceHandler(Model model) {
		
		model.addAttribute("title", "I like to eat samosa");
		model.addAttribute("subtitle", LocalDateTime.now().toString());
		
//		processing logic 
		
		return "service";
	}
	
	
//	for new about 
	@GetMapping("/newabout")	
	public String newabout() {
		
		return "aboutnew";
	}
	
	@GetMapping("/contact")	
	public String contact() {
		
		return "contact";
	}
}
