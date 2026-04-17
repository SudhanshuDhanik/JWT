package com.jwt.demo.controller;

import com.jwt.demo.dto.LoginRequestDto;
import com.jwt.demo.dto.LoginResponseDto;
import com.jwt.demo.dto.SignupResponseDto;
import com.jwt.demo.security.serviceSecurity.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto>login(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto>signup(@RequestBody LoginRequestDto signupRequestDto){
        return ResponseEntity.ok(authService.signup(signupRequestDto));
    }
    @GetMapping("check")
    public String check(){
        return "JWT sikh raha hu";
    }



}
