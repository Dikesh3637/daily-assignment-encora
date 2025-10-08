package com.example.borrowing_service.dto;

/** CheckAndBorrowRequestDto */
public class CheckAndBorrowRequestDto {

  String isbn;
  Integer quantity;

  public CheckAndBorrowRequestDto() {}

  public CheckAndBorrowRequestDto(String isnb, Integer quantity) {
    this.isbn = isnb;
    this.quantity = quantity;
  }

  public String getIsbn() {
    return isbn;
  }

  public void setIsbn(String isnb) {
    this.isbn = isnb;
  }

  public Integer getQuantity() {
    return quantity;
  }

  public void setQuantity(Integer quantity) {
    this.quantity = quantity;
  }
}
