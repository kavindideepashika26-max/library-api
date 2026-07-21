package com.example.library_api.entity;

import jakarta.persistence.*;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long id;
    private String title;
    private String author;
    private boolean available;
    private Long isbn;


    public Book(Long isbn) {
        this.isbn = isbn;
    }

    public Book(Long id, String title, String author, boolean available,Long isbn) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = available;
        this.isbn = isbn;
    }

    public Book() {

    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public Long getIsbn() {
        return isbn;
    }

    public void setIsbn(Long isbn) {
        this.isbn = isbn;
    }


}
