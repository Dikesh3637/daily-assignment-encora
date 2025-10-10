package com.example.book_service.dto;

import jakarta.validation.constraints.NotBlank;

/** UserLoginResponseDto */
public class UserLoginResponseDto {

  @NotBlank private String accessToken;

  public UserLoginResponseDto() {}

  public UserLoginResponseDto(String accessToken) {
    this.accessToken = accessToken;
  }

  public String getAccessToken() {
    return accessToken;
  }

  public void setAccessToken(String accessToken) {
    this.accessToken = accessToken;
  }
}
