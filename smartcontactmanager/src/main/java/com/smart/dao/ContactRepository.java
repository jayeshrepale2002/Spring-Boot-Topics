package com.smart.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.smart.entities.Contact;
import com.smart.entities.User;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Integer> {
	
//		pagination method we are declaring here 
	
	
//	Pageable object will have 2 things i.e. currentPage and contacts per page - 5 
	
	@Query("from Contact as c where c.user.id =:userId")
	public Page<Contact> findContactsByUser(@Param("userId") int userId, Pageable pePageable);
	
	
//	search method and it is predefined method we dont need to give body to it 
	public List<Contact> findByNameContainingAndUser(String keyword, User user);
}
