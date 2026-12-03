package com.example.demo.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.BookDAO;
import com.example.demo.Entity.Book;

@Service
public class BookService {

    private final BookDAO dao;

    public BookService(BookDAO dao) {
        this.dao = dao;
    }

    public Book addBook(Book book) {

        validateBook(book);

        if (book.getAvailableCopies() > book.getTotalCopies()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Available copies cannot exceed total copies"
            );
        }

        return dao.save(book);
    }

    public List<Book> getAllBooks() {
        return dao.getAll();
    }

    public Book getBookById(int id) {

        return dao.getById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Book not found"
                ));
    }

    public Book updateBook(int id, Book book) {

        Book oldBook = getBookById(id);

        validateBook(book);

        if (book.getAvailableCopies() > book.getTotalCopies()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Available copies cannot exceed total copies"
            );
        }

        oldBook.setBookTitle(book.getBookTitle());
        oldBook.setAuthorName(book.getAuthorName());
        oldBook.setCategory(book.getCategory());
        oldBook.setPublisher(book.getPublisher());
        oldBook.setPrice(book.getPrice());
        oldBook.setTotalCopies(book.getTotalCopies());
        oldBook.setAvailableCopies(book.getAvailableCopies());

        return dao.save(oldBook);
    }

    public String deleteBook(int id) {

        getBookById(id);

        dao.delete(id);

        return "Book deleted successfully";
    }

    public List<Book> searchByAuthor(String author) {
        return dao.getByAuthor(author);
    }

    public List<Book> searchByCategory(String category) {
        return dao.getByCategory(category);
    }

    public List<Book> getAvailableBooks() {
        return dao.getAvailableBooks();
    }

    public List<Book> getUnavailableBooks() {
        return dao.getUnavailableBooks();
    }

    private void validateBook(Book book) {

        if (book.getBookTitle() == null ||
            book.getBookTitle().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Book title is required"
            );
        }

        if (book.getPrice() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Price must be greater than zero"
            );
        }

        if (book.getTotalCopies() < 0 ||
            book.getAvailableCopies() < 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Copies cannot be negative"
            );
        }
    }
}