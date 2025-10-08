package com.example.book_service.dto;

/** CreateBookRequest */
public class CreateBookRequestDto {
  String isbn;
  String author;
  String title;
  Integer quantity;

  public CreateBookRequestDto() {}

  public CreateBookRequestDto(String isbn, String author, String title, Integer quantity) {
    this.isbn = isbn;
    this.author = author;
    this.title = title;
    this.quantity = quantity;
  }

  public String getIsbn() {
    return isbn;
  }

  public void setIsbn(String isbn) {
    this.isbn = isbn;
  }

  public String getAuthor() {
    return author;
  }

  public void setAuthor(String author) {
    this.author = author;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public Integer getQuantity() {
    return quantity;
  }

  public void setQuantity(Integer quantity) {
    this.quantity = quantity;
  }
}
