package com.BookDetails.TpGraphQL.entities;

import java.util.List;

public record Category (
		    
		    String id,
	        String type,
	        String description
	        ) {
	 private static List<Category> categories = List.of(
		        new Category("1", "Fiction", "Fiction books"),
		        new Category("2", "Science", "Science books")
		    );

		    public static Category getById(String id) {
		        return categories.stream()
		                         .filter(c -> c.id().equals(id))
		                         .findFirst()
		                         .orElse(null);
		    }
}
