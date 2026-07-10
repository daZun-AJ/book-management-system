package com.example.book_api.repository;

import com.example.book_api.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    public List<Book> findByTitleContainingIgnoreCase(String title);

    public List<Book> findByAuthorContainingIgnoreCase(String author);

    public List<Book> findByAuthorContainingIgnoreCaseAndTitleContainingIgnoreCase(String author, String title);

}
