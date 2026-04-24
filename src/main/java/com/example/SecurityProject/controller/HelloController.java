package com.example.SecurityProject.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {
    @GetMapping("/Hello")
    public String hello(){
        return "Namste Security";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/HelloAdmin")
    public String hell2(){
        return "Hello Admin!";
    }
}
