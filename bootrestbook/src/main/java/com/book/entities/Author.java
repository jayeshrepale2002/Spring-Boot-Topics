package com.book.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity(name="authors")
public class Author {

	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int authorId;
	
	@Column(name="first_name")
	private String firstName;
	private String lastName;
	private String language;
	
	
	@OneToOne(mappedBy = "author")      // It is bidirectional mapping.
	@JsonBackReference           // It prevents loop. It means agar hum ye annotation nahi denge to fir ye book to author and author to book infinite loop ban jayega so to avoid this we use this annotation.
	private Book book;

	public Book getBook() {
		return book;
	}

	public void setBook(Book book) {
		this.book = book;
	}

	public int getAuthorId() {
		return authorId;
	}

	public void setAuthorId(int authorId) {
		this.authorId = authorId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

}
