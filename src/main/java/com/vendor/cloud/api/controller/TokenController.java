package com.vendor.cloud.api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/token/")
public class TokenController {
    
    @GetMapping
    public String getToken( ) {
        return "Sailboat Islam Shahab";
    }
    
}
