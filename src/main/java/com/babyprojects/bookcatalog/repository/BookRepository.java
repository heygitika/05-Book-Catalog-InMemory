package com.babyprojects.bookcatalog.repository;

import com.babyprojects.bookcatalog.model.Book;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface: defines how we store and retrieve books.
 * Implementation can be in-memory (this project) or JPA (next project).
 */
public interface BookRepository {

    List<Book> findAll();

    Optional<Book> findById(String id);

    Book save(Book book);

    void deleteById(String id);
}
