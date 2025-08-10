package com.example.demo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class UserController {

    @GetMapping("/")
    public String home() {
        return "Welcome to Okta SSO demo";
    }

    @GetMapping("/user")
    @PreAuthorize("hasAuthority('SCOPE_profile')")
    public Map<String, Object> user(@AuthenticationPrincipal OidcUser user) {
        return user.getClaims();
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String admin() {
        return "Welcome, Admin!";
    }
}
