package com.babyprojects.bookcatalog.service;

import com.babyprojects.bookcatalog.model.Book;
import com.babyprojects.bookcatalog.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service layer: contains business logic and delegates persistence to the repository.
 * Controller calls Service; Service calls Repository.
 */
@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public Optional<Book> findById(String id) {
        return bookRepository.findById(id);
    }

    public Book create(Book book) {
        return bookRepository.save(book);
    }

    public Optional<Book> update(String id, Book book) {
        if (bookRepository.findById(id).isEmpty()) {
            return Optional.empty();
        }
        book.setId(id);
        return Optional.of(bookRepository.save(book));
    }

    public boolean delete(String id) {
        if (bookRepository.findById(id).isEmpty()) {
            return false;
        }
        bookRepository.deleteById(id);
        return true;
    }
}
