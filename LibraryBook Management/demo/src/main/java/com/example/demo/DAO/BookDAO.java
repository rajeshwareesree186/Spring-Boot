package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.demo.Entity.Book;
import com.example.demo.Repository.BookRepository;

@Component
public class BookDAO {

    private final BookRepository repository;

    public BookDAO(BookRepository repository) {
        this.repository = repository;
    }

    public Book save(Book book) {
        return repository.save(book);
    }

    public List<Book> getAll() {
        return repository.findAll();
    }

    public Optional<Book> getById(int id) {
        return repository.findById(id);
    }

    public List<Book> getByAuthor(String author) {
        return repository.findByAuthorName(author);
    }

    public List<Book> getByCategory(String category) {
        return repository.findByCategory(category);
    }

    public List<Book> getAvailableBooks() {
        return repository.findByAvailableCopiesGreaterThan(0);
    }

    public List<Book> getUnavailableBooks() {
        return repository.findByAvailableCopies(0);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}