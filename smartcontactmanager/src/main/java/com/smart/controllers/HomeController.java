package com.smart.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.smart.dao.UserRepository;
import com.smart.entities.User;
import com.smart.helper.Message;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class HomeController {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@GetMapping("/")
	public String home(Model model) {

		model.addAttribute("title", "Home - Smart Contact Manager");

		return "home";
	}

	@GetMapping("/about")
	public String about(Model model) {

		model.addAttribute("title", "About - Smart Contact Manager");

		return "about";
	}

	@GetMapping("/signup")
	public String signup(Model model, HttpSession session) {

		model.addAttribute("title", "Register - Smart Contact Manager");
		model.addAttribute("user", new User());

		// Manually add session attribute to the model
		Object message = session.getAttribute("message");
		if (message != null) {
			model.addAttribute("sessionMessage", message);
			session.removeAttribute("message"); // remove it after showing once
		}

		return "signup";
	}

//	handler for registering user 
	@PostMapping("/do_register")
	public String registerUser(@Valid @ModelAttribute("user") User user, BindingResult result1,
			@RequestParam(value = "agreement", defaultValue = "false") boolean agreement, Model model,
			HttpSession session) {

		try {
			if (!agreement) {
				System.out.println("You have not agreed the terms and conditions");
				throw new Exception("You have not agreed the terms and conditions");
			}

			if (result1.hasErrors()) {
				System.out.println("Error: " + result1.toString());
				model.addAttribute("user", user);
				return "signup";
			}

			user.setRole("ROLE_USER");
			user.setEnabled(true);
			user.setImageUrl("add.png");
			user.setPassword(passwordEncoder.encode(user.getPassword()));

			System.out.println("Agreement: " + agreement);
			System.out.println("User: " + user);

			User result = userRepository.save(user);

			model.addAttribute("user", new User()); // Here it will put new user in the fields it means it will blank
													// all the fields.

			session.setAttribute("message", new Message("Successfully registered!!", "alert-success"));

			return "signup";

		} catch (Exception exception) {

			exception.printStackTrace();
			model.addAttribute("user", user);
			session.setAttribute("message",
					new Message("Something went wrong " + exception.getMessage(), "alert-danger"));

			return "signup";
		}

	}
	
//	handler for custom login 
	@GetMapping("/signin")
	public String customLogin(Model model) {
		
		model.addAttribute("title", "Login Page");
		
		return "login";
	}
}
