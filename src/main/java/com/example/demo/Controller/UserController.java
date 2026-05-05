package com.example.demo.Controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    // ✅ Test endpoint (should work for ROLE_USER)
    @GetMapping("/test")
    public String testUser() {
        return "User access works!";
    }

    // 🔥 DEBUG endpoint (VERY IMPORTANT)
    @GetMapping("/debug")
    public Authentication debugAuth() {
        return SecurityContextHolder
                .getContext()
                .getAuthentication();
    }
}