package com.demo.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.demo.entities.Person;

@SpringBootTest
class PersonRepositoryTest {

	@Autowired
	private PersonRepository personRepository;

	@Test
	void testIsPersonExsitsById() {

		Person person = new Person(123, "Jayesh", "Repale");

		personRepository.save(person);

		Boolean actualResult = personRepository.isPersonExsitsById(person.getPersonId());

		assertThat(actualResult).isTrue();
	}

	@AfterEach
	void tearDown() {
		System.out.println("tearing down");

	}

	@BeforeEach
	void setUp() {
		System.out.println("setting up");
	}

}
