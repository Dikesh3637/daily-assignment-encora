package com.example.borrowing_service.dto;

/** CreateBorrowDto */
public class CreateBorrowDto {
  private String isbn;
  private String borrowerName;
  private Integer quantity;

  public CreateBorrowDto() {}

  public CreateBorrowDto(String isbn, String borrowerName, Integer quantity) {
    this.isbn = isbn;
    this.borrowerName = borrowerName;
    this.quantity = quantity;
  }

  public String getIsbn() {
    return isbn;
  }

  public void setIsbn(String isbn) {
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
