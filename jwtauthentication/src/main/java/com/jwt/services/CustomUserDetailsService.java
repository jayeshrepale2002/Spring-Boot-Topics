package com.jwt.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.jwt.model.CustomUserDetails;
import com.jwt.model.User;
import com.jwt.repositories.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{
	
	@Autowired
	private UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
//		if(userName.equals("Jayesh")) {
//			
//			return new User("Jayesh", "Jayesh", new ArrayList<>());
//		}
//		else {
//			throw new UsernameNotFoundException("User not found!!");
//		}
		
		
//		user database
		User user = this.userRepository.findByUsername(userName);
		
		if(user == null) {
			throw new UsernameNotFoundException("User not found!!");
		}
		else {
			return new CustomUserDetails(user);
		}
		
	}

}
