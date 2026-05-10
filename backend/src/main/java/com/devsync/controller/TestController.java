package com.devsync.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class TestController {

    // 🔥 Public test endpoint (no login required if you want)
    @GetMapping("/public")
    public String publicApi() {
        return "👋 This is public API";
    }

    // 🔐 Secure endpoint (JWT required)
    @GetMapping("/secure")
    public String secureApi() {
        return "🔥 You are authenticated & access secure data!";
    }

    
}