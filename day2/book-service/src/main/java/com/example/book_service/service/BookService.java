package com.example.book_service.service;

import com.example.book_service.dto.CheckAndBorrowRequestDto;
import com.example.book_service.dto.CreateBookRequestDto;
import com.example.book_service.entity.Book;
import com.example.book_service.exception.BookAlreadyExistException;
import com.example.book_service.exception.BookDoesNotExistException;
import com.example.book_service.exception.BookQuantityNotEnoughForBorrowingException;
import com.example.book_service.repository.BookRepository;
import java.util.UUID;
import org.springframework.stereotype.Service;

/** BookService */
@Service
public class BookService {
  private BookRepository bookRepository;

  public BookService(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  public Book getBookByIsbn(String isbn) {
    Book book =
        bookRepository
            .findById(UUID.fromString(isbn))
            .orElseThrow(
                () -> {
                  return new BookDoesNotExistException(
                      "the book with ISBN :" + isbn + " does not exist");
                });

    return book;
  }

  public Book createBook(CreateBookRequestDto requestDto) {

    bookRepository
        .findById(UUID.fromString(requestDto.getIsbn()))
        .ifPresent(
            book -> {
              throw new BookAlreadyExistException(
                  "the book with isbn :" + book.getIsbn() + "already exits");
            });

    Book newBook = new Book();
    newBook.setIsbn(UUID.fromString(requestDto.getIsbn()));
    newBook.setTitle(requestDto.getTitle());
    newBook.setAuthor(requestDto.getAuthor());
    newBook.setQuantity(requestDto.getQuantity());

    return bookRepository.save(newBook);
  }

  public void borrowBook(CheckAndBorrowRequestDto dto) {
    Book book =
        bookRepository
            .findById(UUID.fromString(dto.getIsbn()))
            .orElseThrow(
                () -> {
                  return new BookDoesNotExistException(
                      "the book with isnb :" + dto.getIsbn() + " does not exist");
                });

    if (book.getQuantity() < dto.getQuantity()) {
      throw new BookQuantityNotEnoughForBorrowingException(
          "insufficient books in stock to borrow : book quantity left -> " + book.getQuantity());
    }

    book.setQuantity(book.getQuantity() - dto.getQuantity());
    bookRepository.save(book);
  }
}
