package com.example.borrowing_service.controller;

import com.example.borrowing_service.dto.CheckAndBorrowRequestDto;
import com.example.borrowing_service.dto.CreateBorrowDto;
import com.example.borrowing_service.entity.Borrow;
import com.example.borrowing_service.service.BorrowService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** BorrowController */
@RestController
@RequestMapping("/borrow")
public class BorrowController {

  private BorrowService borrowService;

  public BorrowController(BorrowService borrowService) {
    this.borrowService = borrowService;
  }

  @PostMapping()
  public ResponseEntity<Borrow> createBorrow(@RequestBody CreateBorrowDto requestDto) {
    CheckAndBorrowRequestDto argDto = new CheckAndBorrowRequestDto();
    argDto.setIsbn(requestDto.getIsbn());
    argDto.setQuantity(requestDto.getQuantity());

    borrowService.borrowBook(argDto);

    Borrow savedBorrow = borrowService.saveBorrow(requestDto);

    return ResponseEntity.status(HttpStatus.CREATED).body(savedBorrow);
  }
}
