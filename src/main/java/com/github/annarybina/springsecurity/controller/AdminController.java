package com.github.annarybina.springsecurity.controller;

import jakarta.annotation.security.RolesAllowed;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/read-info")
    @Secured("READ")
    public String readInfo() {
        return "Доступно только пользователям с ролью READ";
    }

    @GetMapping("/write-info")
    @RolesAllowed("WRITE")
    public String writeInfo() {
        return "Доступно только пользователям с ролью WRITE";
    }

    @GetMapping("/write-or-delete-info")
    @PreAuthorize("hasAnyRole('WRITE', 'DELETE')")
    public String writeOrDeleteInfo() {
        return "Доступно пользователям с ролью WRITE или DELETE";
    }

    @GetMapping("/check-username")
    @PreAuthorize("#username == authentication.principal.username")
    public String checkUsername(@RequestParam String username) {
        return "Доступ разрешён для пользователя: " + username;
    }
}