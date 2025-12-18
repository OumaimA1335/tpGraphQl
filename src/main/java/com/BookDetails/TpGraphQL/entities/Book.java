package com.BookDetails.TpGraphQL.entities;

import java.util.ArrayList;
import java.util.List;

public record  Book (
	 String id,
     String title,
     String authorId,   
     String categoryId,
     int pageCount
){

    private static List<Book> books = new ArrayList<>(
    	    List.of(
    	            new Book("1", "Title1", "author-1", "cat-1", 100),
    	            new Book("2", "Title2", "author-2", "cat-2", 200)
    	        )
    	    );


	public static Book getById(String id) {
        return books.stream()
                    .filter(book -> book.id().equals(id))
                    .findFirst()
                    .orElse(null);
    }
	public static void addBook (Book book)
	{
		books.add(book);
	}
}
