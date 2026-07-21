package com.example.library_api.controller;




import com.example.library_api.entity.Book;
import com.example.library_api.service.BookService;

import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/books")
public class BookController {



    private final BookService service;



    public BookController(BookService service){

        this.service = service;
    }




    // CREATE

    @PostMapping
    public Book addBook(
            @RequestBody Book book){

        return service.save(book);
    }




    // READ ALL

    @GetMapping
    public List<Book> getBooks(){

        return service.getAll();
    }





    // READ BY ID

    @GetMapping("/{id}")
    public Book getBook(
            @PathVariable Long id){

        return service.getById(id);
    }






    // UPDATE

    @PutMapping("/{id}")
    public Book updateBook(
            @PathVariable Long id,
            @RequestBody Book book){

        return service.update(id,book);
    }






    // DELETE

    @DeleteMapping("/{id}")
    public String deleteBook(
            @PathVariable Long id){


        service.delete(id);

        return "Deleted successfully";
    }

}














