package com.example.session13.controller;

import com.example.session13.dto.request.LoginRequest;
import com.example.session13.dto.response.LoginResponse;
import com.example.session13.serivce.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        return authService.login(request);

    }

}
