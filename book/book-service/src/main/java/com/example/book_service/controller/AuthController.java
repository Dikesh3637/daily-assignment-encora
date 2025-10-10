package com.example.book_service.controller;

import com.example.book_service.dto.UserLoginRequestDto;
import com.example.book_service.dto.UserLoginResponseDto;
import com.example.book_service.dto.UserRegisterRequestDto;
import com.example.book_service.dto.UserRegisterResponseDto;
import com.example.book_service.entity.User;
import com.example.book_service.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** AuthController */
@RestController
@RequestMapping("/auth")
public class AuthController {

  private UserService userService;

  public AuthController(UserService userService) {
    this.userService = userService;
  }

  @PostMapping("/register")
  public ResponseEntity<UserRegisterResponseDto> registerUser(
      @RequestBody UserRegisterRequestDto requestDto) {
    User user = userService.registerUser(requestDto);

    UserRegisterResponseDto responseDto = new UserRegisterResponseDto();
    responseDto.setEmail(user.getEmail());
    responseDto.setUuid(user.getUserId().toString());

    return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
  }

  @PostMapping("/login")
  public ResponseEntity<UserLoginResponseDto> loginUser(
      @RequestBody UserLoginRequestDto requestDto) {
    String token = userService.loginUser(requestDto);
    UserLoginResponseDto responseDto = new UserLoginResponseDto();
    responseDto.setAccessToken(token);

    return ResponseEntity.ok(responseDto);
  }
}
