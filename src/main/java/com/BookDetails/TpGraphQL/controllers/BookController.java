package com.BookDetails.TpGraphQL.controllers;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import com.BookDetails.TpGraphQL.entities.Author;
import com.BookDetails.TpGraphQL.entities.Book;
import com.BookDetails.TpGraphQL.entities.Category;

@Controller
public class BookController {
	
	 @QueryMapping
	 public Book bookById(@Argument String id) {
	 return Book.getById(id);
	 }
	 @QueryMapping
	 public Author authorById(@Argument String id) {
	 return Author.getById(id);
	 }
	 @QueryMapping
	 public Category categoryById(@Argument String id) {
	 return Category.getById(id);
	 }
	 @SchemaMapping
	 public Author author(Book book) {
	 return Author.getById(book.authorId());
	 }
	 @SchemaMapping
	 public Category category(Book book){
	 return Category.getById(book.categoryId()); }
	 
	 @MutationMapping
	 public Book addBook(@Argument String id, @Argument String title, @Argument int pageCount,
	 @Argument String authorId, @Argument String categoryId) {
		 Book newBook = new Book(id, title, authorId, categoryId,pageCount);
		 Book.addBook(newBook);
		 return newBook;
	 }

}
