package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {

    List<Book> findByAuthorName(String authorName);

    List<Book> findByCategory(String category);

    List<Book> findByAvailableCopiesGreaterThan(int copies);

    List<Book> findByAvailableCopies(int copies);
}