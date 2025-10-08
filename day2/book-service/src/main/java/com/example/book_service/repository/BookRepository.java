package com.example.book_service.repository;

import com.example.book_service.entity.Book;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/** BookRepository */
@Repository
public interface BookRepository extends JpaRepository<Book, UUID> {}
