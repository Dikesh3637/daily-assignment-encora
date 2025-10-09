package com.example.book_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

/** Book */
@Entity
@Table(name = "books")
public class Book {
  @Id private UUID isbn;

  @Column(nullable = false)
  private String author;

  @Column(nullable = false)
  private String title;

  @Column(nullable = false)
  private Integer quantity;

  public Book() {}

  public Book(UUID isbn, String author, String title, Integer quantity) {
    this.isbn = isbn;
    this.author = author;
    this.title = title;
    this.quantity = quantity;
  }

  public UUID getIsbn() {
    return isbn;
  }

  public void setIsbn(UUID isbn) {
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
