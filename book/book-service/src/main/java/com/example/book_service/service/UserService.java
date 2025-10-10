package com.example.book_service.service;

import com.example.book_service.dto.UserLoginRequestDto;
import com.example.book_service.dto.UserRegisterRequestDto;
import com.example.book_service.entity.User;
import com.example.book_service.exception.EmailAlreadyExistsException;
import com.example.book_service.exception.InvalidCredentialsException;
import com.example.book_service.exception.UserNotFoundException;
import com.example.book_service.repository.UserRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/** UserService */
@Service
public class UserService {

  private UserRepository userRepository;

  private JwtUtilService jwtUtilService;

  private PasswordEncoder passwordEncoder;

  public UserService(
      UserRepository userRepository,
      JwtUtilService jwtUtilService,
      PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.jwtUtilService = jwtUtilService;
    this.passwordEncoder = passwordEncoder;
  }

  public User registerUser(UserRegisterRequestDto requestDto) {

    userRepository
        .findByEmail(requestDto.getEmail())
        .ifPresent(
            (user) -> {
              throw new EmailAlreadyExistsException(
                  "the user with the email :" + user.getEmail() + "exists , please login instead");
            });

    User newUser = new User();
    newUser.setEmail(requestDto.getEmail());
    newUser.setPassword(passwordEncoder.encode(requestDto.getPassword()));

    return userRepository.save(newUser);
  }

  public String loginUser(UserLoginRequestDto requestDto) {
    User user =
        userRepository
            .findByEmail(requestDto.getEmail())
            .orElseThrow(() -> new UserNotFoundException("User with email not found"));

    if (!passwordEncoder.matches(requestDto.getPassword(), user.getPassword())) {
      throw new InvalidCredentialsException("invalid credentials, password or email is incorrect");
    }

    List<String> roles = new ArrayList<>();
    roles.add("USER");
    if (user.getIsAdmin()) {
      roles.add("ADMIN");
    }

    String token = jwtUtilService.generateToken(user, roles);
    return token;
  }
}
