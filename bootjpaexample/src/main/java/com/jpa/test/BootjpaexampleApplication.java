package com.jpa.test;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.jpa.test.dao.UserRepository;
import com.jpa.test.entities.User;

@SpringBootApplication
public class BootjpaexampleApplication {

	private final UserRepository userRepository;

	BootjpaexampleApplication(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(BootjpaexampleApplication.class, args);

		UserRepository userRepository = context.getBean(UserRepository.class);
//		
//		User user = new User();
//		
//		user.setName("Jayesh Repale");
//		user.setCity("Navi Mumbai");
//		user.setStatus("I am Java Programmer");
//		
//		User user1 = userRepository.save(user);
//		
//		System.out.println(user1);

//		Create object of user
//		User user = new User();
//
//		user.setName("Gaurav Amarnani");
//		user.setCity("Ulhasnagar");
//		user.setStatus("Python Programmer");
//
//		User user1 = new User();
//
//		user1.setName("Chetan Bajaj");
//		user1.setCity("Ambernath");
//		user1.setStatus("Linux Programmer");

//		saving single user
		
		
//		User resultUser = userRepository.save(user1);

//		saving multiple users at one time
		
		
//		List<User> users = List.of(user, user1); // It is arraylist this method is introduced from java 9.
//		Iterable<User> result = userRepository.saveAll(users);
//	
//
//		result.forEach(fetchedUser -> {
//			System.out.println(fetchedUser);
//
//		});

//		System.out.println("Saved User: " + resultUser);
//		System.out.println("done..");

//		update the user of id 2
		
		
//		Optional<User> userWithId = userRepository.findById(2);
//		User user = userWithId.get();
//		user.setName("Gaurav");
//		User result = userRepository.save(user);
//		System.out.println(result);
		
		
//		how to get the data
		
		
//		findById(id) - return Optional containing your data
//		findAll() 
//		Iterable<User> itr = userRepository.findAll();
//		Iterator<User> iterator = itr.iterator();
//		
//		while(iterator.hasNext()) {
//			User user = iterator.next();
//			System.out.println(user);
//		}
		
//		itr.forEach(user -> {System.out.println(user);});
		
		
//		Deleting the user element
		
		
//		userRepository.deleteById(2);
//		System.out.println("deleted...");
		
//		Iterable<User> allUsers = userRepository.findAll();
//		
//		allUsers.forEach(user-> System.out.println(user));
//		
//		userRepository.deleteAll(allUsers);
		
		
//		Custom(user defined) methods for jpa
		
//		List<User> users = userRepository.findByName("Jayesh");
//		
//		users.forEach(System.out::println);         // 1st way to print list
//		users.forEach(e->System.out.println(e));    // 2nd way to print list
		
		
//		List<User> users = userRepository.findByNameAndCity("Jayesh", "Ghansoli");
//		
//		users.forEach(e->System.out.println(e));
		
		
		List<User> allUser = userRepository.getAllUser();
		
		allUser.forEach(e -> System.out.println(e));
		
		System.out.println("-------------------------------------------------");
		
		
		List<User> userByName = userRepository.getUserByName("Karan", "delhi");
		
		userByName.forEach(e -> {System.out.println(e);});
		
		System.out.println("-------------------------------------------------");
		userRepository.getUsers().forEach(e -> System.out.println(e));
		
	}

}
