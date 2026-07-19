package com.book.services;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.book.dao.BookRepository;
import com.book.entities.Book;
@Service
public class BookService {
	
	@Autowired
	private BookRepository bookRepository;

//	private static List<Book> list = new ArrayList<>();
//
//	static {
//		list.add(new Book(12, "Java Complete Reference", "XYZ"));
//		list.add(new Book(36, "Head first to Java", "ABC"));
//		list.add(new Book(12353, "Think in Java", "LMN"));
//	}

	// get all books
	public List<Book> getAllBooks() {
		   List<Book> books =  (List<Book>) bookRepository.findAll();
		   return books;
	}

//	get single book by id
	public Book getBookById(int id) {

		Book book = null;

		try {
			
//			book = list.stream().filter(e -> e.getId() == id).findFirst().get();
			
			book = bookRepository.findById(id);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return book;
	}

	// adding the book
	public Book addBook(Book book) {
//		list.add(book);
		
		Book result = bookRepository.save(book);
		return result;
	}

	// deleting the book
	public void deleteBook(int bookId) {

//		list = list.stream().filter(book -> book.getId() != bookId).collect(Collectors.toList());
		bookRepository.deleteById(bookId);
	}
	
	
	// update the book
	public void updateBook(Book book, int bookId) {
//		list = list.stream().map(b-> {
//			
//			if(book.getId()==bookId) {
//				book.setTitle(book.getTitle());
//				book.setAuthor(book.getAuthor());
//			}
//			return book;
//		}).collect(Collectors.toList());
		
		book.setId(bookId);
		
		bookRepository.save(book);
	}
}
