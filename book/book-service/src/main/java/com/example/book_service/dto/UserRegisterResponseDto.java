package com.example.book_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/** UserRegisterResponseDto */
public class UserRegisterResponseDto {

  @NotBlank private String uuid;

  @NotBlank @Email private String email;

  public UserRegisterResponseDto() {}

  public UserRegisterResponseDto(String uuid, String email) {
    this.uuid = uuid;
    this.email = email;
  }

  public String getUuid() {
    return uuid;
  }

  public void setUuid(String uuid) {
    this.uuid = uuid;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }
}
