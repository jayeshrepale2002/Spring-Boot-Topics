package com.debug.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

	@GetMapping("/about")
	public String getAbout() {
		String str = "Let's learn spring boot.";

		str = str.toLowerCase();

		str = str.toUpperCase();

		return str;
	}
}
