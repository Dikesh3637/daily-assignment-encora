package com.example.book_service.exception;

/** BookAlreadyExistException */
public class BookAlreadyExistException extends RuntimeException {
  public BookAlreadyExistException(String message) {
    super(message);
  }
}
