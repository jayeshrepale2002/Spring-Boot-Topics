package com.data.rest;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


@RepositoryRestResource(path="mybooks", collectionResourceRel = "boo")   // here by using this annotation we can give custom path but by default it will be the plural of our class. For eg, book = books
public interface BookRespository extends JpaRepository<Book, Integer> {

}
