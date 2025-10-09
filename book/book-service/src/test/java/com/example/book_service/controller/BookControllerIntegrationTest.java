package com.example.book_service.controller;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import com.example.book_service.dto.CheckAndBorrowRequestDto;
import com.example.book_service.dto.CreateBookRequestDto;
import io.restassured.http.ContentType;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
class BookControllerIntegrationTest {

  @Container @ServiceConnection
  static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine");

  @Value("${local.server.port}")
  private int port;

  private CreateBookRequestDto createBookRequest;
  private String testIsbn;

  @BeforeEach
  void setUp() {
    testIsbn = UUID.randomUUID().toString();

    createBookRequest = new CreateBookRequestDto();
    createBookRequest.setIsbn(testIsbn);
    createBookRequest.setTitle("Integration Test Book");
    createBookRequest.setAuthor("Test Author");
    createBookRequest.setQuantity(10);
  }

  @Test
  void test_controller_add_book() {
    given()
        .contentType(ContentType.JSON)
        .body(createBookRequest)
        .port(port)
        .when()
        .post("/book")
        .then()
        .statusCode(201)
        .body("isbn", equalTo(testIsbn))
        .body("title", equalTo("Integration Test Book"))
        .body("author", equalTo("Test Author"))
        .body("quantity", equalTo(10));
  }

  @Test
  void test_controller_get_book_ok() {
    given()
        .contentType(ContentType.JSON)
        .body(createBookRequest)
        .port(port)
        .when()
        .post("/book")
        .then()
        .statusCode(201);

    given()
        .port(port)
        .when()
        .get("/book/isbn/{isbn}", testIsbn)
        .then()
        .statusCode(200)
        .body("isbn", equalTo(testIsbn))
        .body("title", equalTo("Integration Test Book"))
        .body("author", equalTo("Test Author"))
        .body("quantity", equalTo(10));
  }

  @Test
  void test_controller_get_book_404() {
    String nonExistentIsbn = UUID.randomUUID().toString();

    given().port(port).when().get("/book/isbn/{isbn}", nonExistentIsbn).then().statusCode(500);
    // TODO: should change the status code to 404 this after adding controller advice
  }

  @Test
  void test_controller_borrow_book_success() {
    // First, create a book
    given()
        .contentType(ContentType.JSON)
        .body(createBookRequest)
        .port(port)
        .when()
        .post("/book")
        .then()
        .statusCode(201);

    // Borrow the book
    CheckAndBorrowRequestDto borrowRequest = new CheckAndBorrowRequestDto();
    borrowRequest.setIsbn(testIsbn);
    borrowRequest.setQuantity(5);

    given()
        .contentType(ContentType.JSON)
        .body(borrowRequest)
        .port(port)
        .when()
        .put("/book/borrow")
        .then()
        .statusCode(200);

    // Verify quantity was reduced
    given()
        .port(port)
        .when()
        .get("/book/isbn/{isbn}", testIsbn)
        .then()
        .statusCode(200)
        .body("quantity", equalTo(5)); // 10 - 5 = 5
  }

  @Test
  void test_controller_borrow_book_insufficient_quantity() {
    // Create a book with limited quantity
    createBookRequest.setQuantity(3);
    given()
        .contentType(ContentType.JSON)
        .body(createBookRequest)
        .port(port)
        .when()
        .post("/book")
        .then()
        .statusCode(201);

    // Try to borrow more than available
    CheckAndBorrowRequestDto borrowRequest = new CheckAndBorrowRequestDto();
    borrowRequest.setIsbn(testIsbn);
    borrowRequest.setQuantity(5);

    given()
        .contentType(ContentType.JSON)
        .body(borrowRequest)
        .port(port)
        .when()
        .put("/book/borrow")
        .then()
        .statusCode(500); // Will be 400 after adding ControllerAdvice
    // TODO: should change the return status code after adding the controller advice
  }
}
