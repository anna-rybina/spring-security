package com.github.annarybina.springsecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "Это открытый endpoint - доступен всем без авторизации";
    }

    @GetMapping("/secured")
    public String securedEndpoint() {
        return "Это защищённый endpoint - доступен только после авторизации";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Это endpoint для администратора";
    }
}