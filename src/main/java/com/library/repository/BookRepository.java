package com.library.repository;

import org.springframework.stereotype.Repository;

import com.library.model.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class BookRepository {
    private final ConcurrentHashMap<Long, Book> store = new ConcurrentHashMap<>();

    public Book save(Book book) {
        store.put(book.getBookId(), book);
        return book;
    }

    public List<Book> findAll() {
        return new ArrayList<>(store.values());
    }

    public Book findById(Long id) {
        return store.get(id);
    }

    public void deleteById(Long id) {
        store.remove(id);
    }

  
    public List<Book> findByAuthor(String author) {
        return store.values().stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .toList();
    }

    public List<Book> findByBookNameContaining(String keyword) {
        return store.values().stream()
                .filter(b -> b.getBookName().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

    public List<Book> findByAvailability(boolean available) {
        return store.values().stream()
                .filter(b -> b.isAvailable() == available)
                .toList();
    }

    public List<Book> findByPriceLessThan(double price) {
        return store.values().stream()
                .filter(b -> b.getPrice() < price)
                .toList();
    }
}
