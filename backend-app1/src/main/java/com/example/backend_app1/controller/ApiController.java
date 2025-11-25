package com.example.backend_app1.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {
    @GetMapping("/hello")
    public String hello(@AuthenticationPrincipal Jwt jwt) {
        System.out.println("jwt"+ jwt);
        return "Hello " + jwt.getClaimAsString("preferred_username") + " from " + jwt.getIssuer();
    }
}