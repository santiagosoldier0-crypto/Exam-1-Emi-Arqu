package com.biblioteca.layered.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/api/info")
    public String info() {
        return "Gestor de préstamos de libros. Use la página principal para gestionar libros, usuarios y préstamos.";
    }
}