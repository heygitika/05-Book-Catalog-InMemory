package com.babyprojects.bookcatalog.repository;

import com.babyprojects.bookcatalog.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory implementation of BookRepository.
 * Uses a Map so we can swap this for JpaRepository later without changing Controller/Service.
 */
@Repository
public class InMemoryBookRepository implements BookRepository {

    private final ConcurrentHashMap<String, Book> store = new ConcurrentHashMap<>();

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Book> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Book save(Book book) {
        if (book.getId() == null || book.getId().isBlank()) {
            book.setId(UUID.randomUUID().toString());
        }
        store.put(book.getId(), book);
        return book;
    }

    @Override
    public void deleteById(String id) {
        store.remove(id);
    }
}
