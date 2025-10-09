package com.example.book_service.service;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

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
        .post("/books")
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
        .post("/books")
        .then()
        .statusCode(201);

    given()
        .port(port)
        .when()
        .get("/books/{isbn}", testIsbn)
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

    given().port(port).when().get("/books/{isbn}", nonExistentIsbn).then().statusCode(404);
  }
}
