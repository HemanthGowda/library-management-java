package com.library.management.book.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.library.management.book.model.BookDocument;

public interface BookRepository extends MongoRepository<BookDocument, String> {

    Optional<BookDocument> findByIsbn(String isbn);
    
   // Optional<BookDocument> findByAuthorNameIgnoreCase(String authorName);

    boolean existsByIsbnAndIdNot(String isbn, String id);

    boolean existsByAuthorNameIgnoreCase(String authorName);

    List<BookDocument> findByAuthorNameIgnoreCase(String authorName);
}
