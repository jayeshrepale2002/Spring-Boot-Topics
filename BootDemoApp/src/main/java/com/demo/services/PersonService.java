package com.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.entities.Person;
import com.demo.repositories.PersonRepository;

@Service
public class PersonService {

	@Autowired
	private PersonRepository repo;

	public List<Person> getAllPerson() {
		return repo.findAll();
	}

	public PersonService(PersonRepository repo) {
		super();
		this.repo = repo;
	}

}
