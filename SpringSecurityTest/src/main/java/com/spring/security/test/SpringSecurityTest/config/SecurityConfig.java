package com.spring.security.test.SpringSecurityTest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity()
public class SecurityConfig {

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public UserDetailsService userDetailsService() {

//		UserDetails normalUser = User.withUsername("Jayesh").password(passwordEncoder().encode("Jayesh"))
//				.roles("NORMAL").build();
//
//		UserDetails adminUser = User.withUsername("Jayesh1").password(passwordEncoder().encode("Jayesh1"))
//				.roles("ADMIN").build();

//		we can InMemoryUserDetailsManager class also instead of UserDetailsService class.

//		InMemoryUserDetailsManager inMemoryUserDetailsManager = new InMemoryUserDetailsManager(normalUser, adminUser);
//
//		return inMemoryUserDetailsManager;
		
		
		
		
		return new CustomUserDetailsService();
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {

		httpSecurity.csrf().disable()
		.authorizeHttpRequests()
		
		// we can use annotations at method levell for below job also see HomeController but to use them we should enable them using annotation @EnableMethodSecurity at configuration class.
		
		
//		.requestMatchers("/home/admin")
//		.hasRole("ADMIN")
//		.requestMatchers("/home/normal")
//		.hasRole("NORMAL")
//	    .requestMatchers("/home/public")
//	    .permitAll()
		
		
	    .anyRequest()
	    .authenticated()
	    .and()
	    .formLogin();

		return httpSecurity.build();

	}
}
