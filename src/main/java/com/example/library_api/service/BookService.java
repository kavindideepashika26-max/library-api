package com.example.library_api.service;

import java.util.List;
import com.example.library_api.entity.Book;
import org.springframework.stereotype.Service;

import com.example.library_api.repository.BookRepository;

@Service
/**
 * bookService
 */
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Book save(Book book) {
        return repository.save(book);
    }

    // READ ALL
    public List<Book> getAll() {
        return repository.findAll();
    }

    // READ BY ID
    public Book getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE
    public Book update(Long id, Book data) {
        Book book = repository.findById(id).orElse(null);

        if (book != null) {
            book.setAuthor(data.getAuthor());
            book.setTitle(data.getTitle());
            book.setIsbn(data.getIsbn());
            book.setAvailable(data.isAvailable());

            return repository.save(book);
        }

        return null;
    }

    // DELETE
    public void delete(Long id) {
        repository.deleteById(id);
    }

}
