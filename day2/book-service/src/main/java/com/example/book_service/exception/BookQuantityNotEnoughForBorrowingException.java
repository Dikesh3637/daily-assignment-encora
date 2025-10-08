package com.example.book_service.exception;

/** BookQuantityNotEnoughForBorrowingException */
public class BookQuantityNotEnoughForBorrowingException extends RuntimeException {
  public BookQuantityNotEnoughForBorrowingException(String message) {
    super(message);
  }
}
