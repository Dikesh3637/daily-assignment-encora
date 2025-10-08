package com.example.borrowing_service.service;

import com.example.borrowing_service.dto.CheckAndBorrowRequestDto;
import com.example.borrowing_service.dto.CreateBorrowDto;
import com.example.borrowing_service.entity.Borrow;
import com.example.borrowing_service.exception.BorrowFailedException;
import com.example.borrowing_service.repository.BorrowRepository;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

/** BorrowService */
@Service
public class BorrowService {

  private RestTemplate restTemplate;

  private BorrowRepository borrowRepository;

  private final String BOOK_SERVICE_URL = "http://localhost:8080/book/borrow";

  public BorrowService(RestTemplate restTemplate, BorrowRepository borrowRepository) {
    this.restTemplate = restTemplate;
    this.borrowRepository = borrowRepository;
  }

  public void borrowBook(CheckAndBorrowRequestDto requestDto) {
    try {
      restTemplate.put(BOOK_SERVICE_URL, requestDto);
      System.out.println("Book borrowed successfully");
    } catch (HttpClientErrorException e) {
      throw new BorrowFailedException("Failed to borrow book: " + e.getResponseBodyAsString());
    }
  }

  public Borrow saveBorrow(CreateBorrowDto createBorrowDto) {
    Borrow newBorrow = new Borrow();

    newBorrow.setQuantity(createBorrowDto.getQuantity());
    newBorrow.setIsbn(UUID.fromString(createBorrowDto.getIsbn()));
    newBorrow.setBorrowerName(createBorrowDto.getBorrowerName());

    return borrowRepository.save(newBorrow);
  }
}
