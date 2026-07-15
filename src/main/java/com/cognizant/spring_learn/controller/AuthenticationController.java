package com.cognizant.spring_learn.controller;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cognizant.spring_learn.model.AuthenticationResponse;
import com.cognizant.spring_learn.util.JwtUtil;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class AuthenticationController {

    @GetMapping("/authenticate")
    public AuthenticationResponse authenticate(
            HttpServletRequest request) {

        String authHeader =
                request.getHeader("Authorization");

        String base64Credentials =
                authHeader.substring("Basic ".length());

        byte[] decoded =
                Base64.getDecoder()
                        .decode(base64Credentials);

        String credentials =
                new String(
                        decoded,
                        StandardCharsets.UTF_8);

        String username =
                credentials.split(":")[0];

        String token =
                JwtUtil.generateToken(username);

        return new AuthenticationResponse(token);
    }
}