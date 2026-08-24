package com.library.controller;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.library.model.Book;
import com.library.service.BookService;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book addBook(@Valid @RequestBody Book book) {
        return service.addBook(book);   }
    @GetMapping
    public List<Book> getAll() {
        return service.getAllBooks();  }
   @GetMapping("/{id}")
    public Book getById(@PathVariable Long id) {
        return service.getById(id); }
    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @Valid @RequestBody Book book) {
        return service.updateBook(id, book); }
    @PatchMapping("/{id}/availability")
    public Book updateAvailability(@PathVariable Long id, @RequestParam boolean available) {
        return service.updateAvailability(id, available);    }
   @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.deleteBook(id); }
    @GetMapping("/search")
    public List<Book> search(@RequestParam String keyword) {
        return service.searchByName(keyword);
    }

    @GetMapping("/author/{author}")
    public List<Book> byAuthor(@PathVariable String author) {
        return service.findByAuthor(author);
    }
}
