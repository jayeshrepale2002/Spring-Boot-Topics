package com.jpa.test.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.jpa.test.entities.User;

public interface UserRepository extends CrudRepository<User, Integer>{     // Here, we have provided User because we want to handle user data and Integer because id of the user is of type integer. 

	
	public List<User> findByName(String name);
	
	public List<User> findByNameAndCity(String name, String city);
	
	
	@Query("select u from user u")          // it is JPQL Query
	public List<User> getAllUser();
	
	@Query("select u from user u where u.name=:n and u.city=:c")       // it is JPQL Query
	public List<User> getUserByName(@Param("n") String name, @Param("c") String city);
	
	
	@Query(value = "select * from user", nativeQuery = true)           // it is native query 
	public List<User> getUsers();
}
