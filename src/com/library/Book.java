package com.library;

public class Book {
    int id;
    String title;
    String author;
    boolean issued;

    public Book(int id, String title, String author, boolean issued) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = issued;
    }
}
