package com.demo.services;

import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.demo.repositories.PersonRepository;

@ExtendWith(MockitoExtension.class)
class PersonServiceTest {
	
	@Mock
	private PersonRepository personRepository;
	
	
	private PersonService personService;
	
	@BeforeEach
	void setUp() {
		personService = new PersonService(personRepository);
	}
	
	@Test
	void getAllPerson() {
		
		personService.getAllPerson();
		
		verify(personRepository).findAll();
	}

}
