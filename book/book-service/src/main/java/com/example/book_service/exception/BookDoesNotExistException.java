package com.example.book_service.exception;

/** BookDoesNotExistException */
public class BookDoesNotExistException extends RuntimeException {

  public BookDoesNotExistException(String message) {
    super(message);
  }
}
