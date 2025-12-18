package com.BookDetails.TpGraphQL.entities;

import java.util.List;

public record Author ( 
		 String id,
	     String firstName,
	     String lastName) {
	
	private static List<Author> authors = List.of(
	        new Author("1", "John", "Doe"),
	        new Author("2", "Jane", "Smith")
	    );

	    public static Author getById(String id) {
	        return authors.stream()
	                      .filter(a -> a.id().equals(id))
	                      .findFirst()
	                      .orElse(null);
	    }
}
