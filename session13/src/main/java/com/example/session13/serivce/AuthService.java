package com.example.session13.serivce;

import com.example.session13.dto.request.LoginRequest;
import com.example.session13.dto.response.LoginResponse;
import com.example.session13.security.jwt.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;

    private final JwtProvider jwtProvider;

    public LoginResponse login(LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        String token = jwtProvider.generateToken(authentication);

        return LoginResponse.builder()
                .accessToken(token)
                .type("Bearer")
                .username(authentication.getName())
                .build();

    }

}
