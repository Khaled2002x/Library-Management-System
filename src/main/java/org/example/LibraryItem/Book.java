package org.example.LibraryItem;

public class Book extends LibraryItem {
    private String author;

    public Book(int id, String title, String author) {
        super(id, title, "Book", 0,0.50);

        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Invalid author");
        }

        this.author = author;
    }
    @Override
    public String getExtraDetail() {
        return "Author: " + this.author;
    }

}
