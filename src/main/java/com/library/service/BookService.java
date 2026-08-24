package com.library.service;

import com.library.exception.ResourceNotFoundException;
import com.library.model.Book;
import com.library.repository.BookRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    private final BookRepository repository;
    private final AtomicLong sequence = new AtomicLong(100);

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Book addBook(Book book) {
        book.setBookId(sequence.incrementAndGet());
        return repository.save(book);
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    public Book getById(Long id) {
        Book book = repository.findById(id);
        if (book == null) throw new ResourceNotFoundException("Book not found with id: " + id);
        return book;
    }

    public Book updateBook(Long id, Book updated) {
        Book existing = getById(id);
        existing.setBookName(updated.getBookName());
        existing.setAuthor(updated.getAuthor());
        existing.setPrice(updated.getPrice());
        existing.setAvailable(updated.isAvailable());
        return repository.save(existing);
    }

    public Book updateAvailability(Long id, boolean available) {
        Book existing = getById(id);
        existing.setAvailable(available);
        return repository.save(existing);
    }

    public void deleteBook(Long id) {
        getById(id);
        repository.deleteById(id);
    }

    public List<Book> searchByName(String keyword) {
        return repository.findByBookNameContaining(keyword);
    }

    public List<Book> findByAuthor(String author) {
        return repository.findByAuthor(author);
    }
}
