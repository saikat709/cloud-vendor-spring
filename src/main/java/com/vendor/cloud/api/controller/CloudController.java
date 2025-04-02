package com.vendor.cloud.api.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api")
public class CloudController {
    
    @GetMapping("/{id}")
    public String getUserName(@PathVariable Integer id){
        return "Hello, World! " + id;
    }
}
