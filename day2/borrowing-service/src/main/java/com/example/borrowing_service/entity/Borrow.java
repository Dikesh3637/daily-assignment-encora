package com.example.borrowing_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

/** Borrow */
@Entity
@Table(name = "borrows")
public class Borrow {
  @Id private UUID isbn;

  @Column(nullable = false)
  private String borrowerName;

  @Column(nullable = false)
  private Integer quantity;

  public Borrow() {}

  public Borrow(UUID isbn, String borrowerName, Integer quantity) {
    this.isbn = isbn;
    this.borrowerName = borrowerName;
    this.quantity = quantity;
  }

  public UUID getIsbn() {
    return isbn;
  }

  public void setIsbn(UUID isbn) {
    this.isbn = isbn;
  }

  public String getBorrowerName() {
    return borrowerName;
  }

  public void setBorrowerName(String borrowerName) {
    this.borrowerName = borrowerName;
  }

  public Integer getQuantity() {
    return quantity;
  }

  public void setQuantity(Integer quantity) {
    this.quantity = quantity;
  }
}
