package com.lcwd.root.controllers;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lcwd.root.model.User;

@RestController
@RequestMapping("/users")
public class UserController {

	private Logger logger = org.slf4j.LoggerFactory.getLogger(UserController.class);
	
	
	@Autowired
	private ObjectMapper mapper;

	@PostMapping()
	public ResponseEntity addUserInformation(@RequestParam("file") MultipartFile file,
			@RequestParam("userData") String userData) { 

		logger.info("add user request");
		logger.info("File information {}", file.getOriginalFilename());
		logger.info("user : {}", userData);
		
		
//		converting string into json 
		
		User user = null;
		
		try {
			user = mapper.readValue(userData, User.class);
		} catch (JsonProcessingException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid Request");
		}
		
		
//		file save 
//		user save 
		logger.info("User data is : {}", user);
		
		
		return ResponseEntity.ok(user);
	}
}
