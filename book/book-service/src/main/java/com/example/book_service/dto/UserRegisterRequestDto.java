package com.example.book_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/** UserRegisterRequestDto */
public class UserRegisterRequestDto {

  @NotBlank @Email private String email;

  @NotBlank private String password;

  public UserRegisterRequestDto() {}

  public UserRegisterRequestDto(String email, String password) {
    this.email = email;
    this.password = password;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }
}
