package com.example.book_service.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.example.book_service.dto.CheckAndBorrowRequestDto;
import com.example.book_service.dto.CreateBookRequestDto;
import com.example.book_service.entity.Book;
import com.example.book_service.exception.BookDoesNotExistException;
import com.example.book_service.repository.BookRepository;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

  @Mock private BookRepository bookRepository;

  @InjectMocks private BookService bookService;

  private UUID testIsbn;
  private Book testBook;
  private CreateBookRequestDto createBookRequest;
  private CheckAndBorrowRequestDto borrowRequest;

  @BeforeEach
  void setUp() {
    testIsbn = UUID.randomUUID();

    testBook = new Book();
    testBook.setIsbn(testIsbn);
    testBook.setTitle("Test Book");
    testBook.setAuthor("Test Author");
    testBook.setQuantity(10);

    createBookRequest = new CreateBookRequestDto();
    createBookRequest.setIsbn(testIsbn.toString());
    createBookRequest.setTitle("Test Book");
    createBookRequest.setAuthor("Test Author");
    createBookRequest.setQuantity(10);

    borrowRequest = new CheckAndBorrowRequestDto();
    borrowRequest.setIsbn(testIsbn.toString());
    borrowRequest.setQuantity(5);
  }

  @Test
  void test_add_new_book_success() {
    when(bookRepository.findById(testIsbn)).thenReturn(Optional.empty());
    when(bookRepository.save(any(Book.class))).thenReturn(testBook);

    Book result = bookService.createBook(createBookRequest);

    assertNotNull(result);
    assertEquals(testIsbn, result.getIsbn());
    assertEquals("Test Book", result.getTitle());
    assertEquals("Test Author", result.getAuthor());
    assertEquals(10, result.getQuantity());
    verify(bookRepository, times(1)).findById(testIsbn);
    verify(bookRepository, times(1)).save(any(Book.class));
  }

  @Test
  void test_get_book_by_isbn_found() {
    when(bookRepository.findById(testIsbn)).thenReturn(Optional.of(testBook));

    Book result = bookService.getBookByIsbn(testIsbn.toString());

    assertNotNull(result);
    assertEquals(testIsbn, result.getIsbn());
    assertEquals("Test Book", result.getTitle());
    assertEquals("Test Author", result.getAuthor());
    assertEquals(10, result.getQuantity());
    verify(bookRepository, times(1)).findById(testIsbn);
  }

  @Test
  void test_get_book_by_isbn_not_found() {
    when(bookRepository.findById(testIsbn)).thenReturn(Optional.empty());

    BookDoesNotExistException exception =
        assertThrows(
            BookDoesNotExistException.class, () -> bookService.getBookByIsbn(testIsbn.toString()));

    assertTrue(exception.getMessage().contains(testIsbn.toString()));
    verify(bookRepository, times(1)).findById(testIsbn);
  }

  @Test
  void test_reduce_quantity_success() {
    when(bookRepository.findById(testIsbn)).thenReturn(Optional.of(testBook));
    when(bookRepository.save(any(Book.class))).thenReturn(testBook);

    bookService.borrowBook(borrowRequest);

    assertEquals(5, testBook.getQuantity()); // 10 - 5 = 5
    verify(bookRepository, times(1)).findById(testIsbn);
    verify(bookRepository, times(1)).save(testBook);
  }
}
