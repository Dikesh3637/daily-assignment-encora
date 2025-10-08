package com.example.book_service.controller;

import com.example.book_service.dto.CheckAndBorrowRequestDto;
import com.example.book_service.dto.CreateBookRequestDto;
import com.example.book_service.entity.Book;
import com.example.book_service.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** BookController */
@RestController
@RequestMapping("/book")
public class BookController {
  private BookService bookService;

  public BookController(BookService bookService) {
    this.bookService = bookService;
  }

  @GetMapping("/isbn/{isbn}")
  public ResponseEntity<Book> getBookById(@PathVariable("isbn") String isbn) {
    Book book = bookService.getBookByIsbn(isbn);
    return ResponseEntity.ok(book);
  }

  @PostMapping()
  public ResponseEntity<Book> createBook(@RequestBody CreateBookRequestDto requestDto) {
    Book createdBook = bookService.createBook(requestDto);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdBook);
  }

  @PutMapping("/borrow")
  public ResponseEntity<Void> borrowBook(@RequestBody CheckAndBorrowRequestDto requestDto) {

    bookService.borrowBook(requestDto);

    // TODO:should handle the exception in a ControllerAdvice

    return ResponseEntity.ok().build();
  }
}
