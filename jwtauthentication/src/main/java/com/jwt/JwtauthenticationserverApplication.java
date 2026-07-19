package com.jwt;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.jwt.controllers.HomeController;
import com.jwt.model.User;
import com.jwt.repositories.UserRepository;

@SpringBootApplication
public class JwtauthenticationserverApplication implements CommandLineRunner {

	
//	below is the way to create a fake user 
	
	@Autowired
	private UserRepository userRepository;
	
	Random random = new Random(); 
	
	
	public void createUsers() {
		User user = new User();
		Long id = new Long(random.nextInt(100));
		user.setId(id);
		user.setEmail("user"+id+"@gmail.com");
		user.setPassword("user"+id);
		user.setEnabled(true);
		user.setRole("Admin");
		user.setUsername("user"+id);
		
		User save = userRepository.save(user);
	}
	
	public static void main(String[] args) {
		SpringApplication.run(JwtauthenticationserverApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		createUsers();
	}

}

