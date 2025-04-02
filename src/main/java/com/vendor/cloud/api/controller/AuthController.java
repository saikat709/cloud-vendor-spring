package com.vendor.cloud.api.controller;

import com.vendor.cloud.api.dto.RegisterRequestDto;
import com.vendor.cloud.api.dto.TokenRequestDto;
import com.vendor.cloud.api.dto.TokenResponseDto;
import com.vendor.cloud.api.model.User;
import com.vendor.cloud.api.service.AuthService;
import com.vendor.cloud.api.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    public AuthController(UserService userService, AuthService authService){
        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("register/")
    public ResponseEntity<User> registerUser(
            @Valid @RequestBody RegisterRequestDto registerRequestDto
    ){
        User savedUser = userService.registerUser(registerRequestDto);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }


    @PostMapping("token/")
    public ResponseEntity<TokenResponseDto> getToken(
            @Valid @RequestBody TokenRequestDto tokenRequestDto
    ){
        return ResponseEntity.ok(authService.getToken(tokenRequestDto));
    }
}
